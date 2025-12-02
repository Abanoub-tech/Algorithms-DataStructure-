package com.Group10.DroneNetwork.model;

import java.util.*;

public class Graph {

    private Map<String, Node> nodes = new HashMap<>();
    private Map<String, List<Edge>> adjList = new HashMap<>();

    // ------------------------------
    // BASIC STRUCTURE
    // ------------------------------

    public void addNode(String id, String type, Integer x, Integer y) {
        if (nodes.containsKey(id)) {
            System.out.println("Node already exists!");
            return;
        }

        nodes.put(id, new Node(id, type, x, y));
        adjList.put(id, new ArrayList<>());
        System.out.println("Node added: " + id);
    }

    public void removeNode(String id) {
        if (!nodes.containsKey(id)) {
            System.out.println("Node does not exist!");
            return;
        }

        nodes.remove(id);
        adjList.remove(id);

        // Remove incoming edges
        for (String key : adjList.keySet()) {
            adjList.get(key).removeIf(e -> e.getTo().equals(id));
        }

        System.out.println("Node removed: " + id);
    }

    // ------------------------------
    // EDGE MANIPULATION
    // ------------------------------

    public void addEdge(String from, String to, int energy, int capacity, boolean restricted, Integer distance) {
        if (!nodes.containsKey(from) || !nodes.containsKey(to)) {
            System.out.println("One of the nodes does not exist!");
            return;
        }

        adjList.get(from).add(new Edge(from, to, energy, capacity, restricted, distance));
        System.out.println("Edge added: " + from + " -> " + to);
    }

    public void removeEdge(String from, String to) {
        if (!adjList.containsKey(from)) {
            System.out.println("Node not found!");
            return;
        }

        adjList.get(from).removeIf(e -> e.getTo().equals(to));
        System.out.println("Edge removed: " + from + " -> " + to);
    }

    public void restrictEdge(String from, String to) {
        for (Edge e : adjList.get(from)) {
            if (e.getTo().equals(to)) {
                e.setRestricted(true);
                System.out.println("Edge restricted: " + from + " -> " + to);
                return;
            }
        }
        System.out.println("Edge not found.");
    }

    public void unrestrictEdge(String from, String to) {
        for (Edge e : adjList.get(from)) {
            if (e.getTo().equals(to)) {
                e.setRestricted(false);
                System.out.println("Edge unrestricted: " + from + " -> " + to);
                return;
            }
        }
        System.out.println("Edge not found.");
    }

    public void updateEdge(String from, String to, int energy, int capacity) {
        for (Edge e : adjList.get(from)) {
            if (e.getTo().equals(to)) {
                e.setEnergy(energy);
                e.setCapacity(capacity);
                System.out.println("Edge updated: " + from + " -> " + to);
                return;
            }
        }
        System.out.println("Edge not found.");
    }

    // ------------------------------
    // PRINTING
    // ------------------------------

    public void printGraph() {
        System.out.println("Nodes:");
        for (Node n : nodes.values()) {
            System.out.println("  " + n);
        }

        System.out.println("\nEdges:");
        for (String from : adjList.keySet()) {
            for (Edge e : adjList.get(from)) {
                System.out.println("  " + e);
            }
        }
    }

    // ------------------------------
    // SAVE GRAPH TO JSON
    // ------------------------------

    public String convertToJSON() {
        StringBuilder sb = new StringBuilder();

        sb.append("{\n  \"nodes\": [\n");

        int i = 0;
        for (Node n : nodes.values()) {
            sb.append("    { \"id\": \"").append(n.getId())
                    .append("\", \"type\": \"").append(n.getType()).append("\" }");
            if (++i < nodes.size()) sb.append(",");
            sb.append("\n");
        }

        sb.append("  ],\n  \"edges\": [\n");

        List<Edge> allEdges = new ArrayList<>();
        for (String f : adjList.keySet()) allEdges.addAll(adjList.get(f));

        for (int j = 0; j < allEdges.size(); j++) {
            Edge e = allEdges.get(j);
            sb.append("    { \"from\": \"").append(e.getFrom())
                    .append("\", \"to\": \"").append(e.getTo())
                    .append("\", \"energy\": ").append(e.getEnergy())
                    .append(", \"capacity\": ").append(e.getCapacity())
                    .append(", \"restricted\": ").append(e.isRestricted())
                    .append(" }");
            if (j < allEdges.size() - 1) sb.append(",");
            sb.append("\n");
        }

        sb.append("  ]\n}");
        return sb.toString();
    }

    public Map<String, Node> getNodes() { return nodes; }
    public Map<String, List<Edge>> getAdjList() { return adjList; }
}