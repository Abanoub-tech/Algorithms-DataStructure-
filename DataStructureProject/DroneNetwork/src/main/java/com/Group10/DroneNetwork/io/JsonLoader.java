package com.Group10.DroneNetwork.io;

import com.Group10.DroneNetwork.model.Graph;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JsonLoader {

    public static Graph loadGraph(String filePath) throws IOException {
        String json = Files.readString(Paths.get(filePath));
        Graph graph = new Graph();

        // ------------ Parse nodes ------------
        Pattern nodePattern = Pattern.compile("\\{\\s*\"id\":\\s*\"(.*?)\",\\s*\"type\":\\s*\"(.*?)\"");
        Matcher nodeMatcher = nodePattern.matcher(json);

        while (nodeMatcher.find()) {
            String id = nodeMatcher.group(1);
            String type = nodeMatcher.group(2);
            graph.addNode(id, type, null, null);
        }

        // ------------ Parse edges ------------
        Pattern edgePattern = Pattern.compile(
                "\\{\\s*\"from\":\\s*\"(.*?)\",\\s*\"to\":\\s*\"(.*?)\",\\s*\"energy\":\\s*(\\d+),\\s*\"capacity\":\\s*(\\d+),\\s*\"bidirectional\":\\s*(true|false)"
        );
        Matcher edgeMatcher = edgePattern.matcher(json);

        while (edgeMatcher.find()) {
            String from = edgeMatcher.group(1);
            String to = edgeMatcher.group(2);
            int energy = Integer.parseInt(edgeMatcher.group(3));
            int capacity = Integer.parseInt(edgeMatcher.group(4));
            boolean bidirectional = Boolean.parseBoolean(edgeMatcher.group(5));

            graph.addEdge(from, to, energy, capacity, false, null);

            if (bidirectional) {
                graph.addEdge(to, from, energy, capacity, false, null);
            }
        }

        return graph;
    }
}