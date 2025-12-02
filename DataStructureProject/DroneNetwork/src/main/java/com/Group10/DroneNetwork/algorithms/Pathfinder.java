package com.Group10.DroneNetwork.algorithms;

import com.Group10.DroneNetwork.model.Edge;
import com.Group10.DroneNetwork.model.Graph;

import java.util.*;

public class Pathfinder {
    // -------------------------------
    // BFS (ignores energy)
    // -------------------------------
    public static List<String> bfs(Graph g, String start, String target) {
        Queue<String> q = new LinkedList<>();
        Map<String, String> parent = new HashMap<>();

        q.add(start);
        parent.put(start, null);

        while (!q.isEmpty()) {
            String node = q.remove();

            if (node.equals(target))
                return buildPath(parent, target);

            for (Edge e : g.getAdjList().get(node)) {
                if (e.isRestricted()) continue; // skip no-fly corridors

                if (!parent.containsKey(e.getTo())) {
                    parent.put(e.getTo(), node);
                    q.add(e.getTo());
                }
            }
        }
        return null; // no path
    }

    // -------------------------------
    // DFS (ignores energy)
    // -------------------------------
    public static List<String> dfs(Graph g, String start, String target) {
        Stack<String> stack = new Stack<>();
        Map<String, String> parent = new HashMap<>();

        stack.push(start);
        parent.put(start, null);

        while (!stack.isEmpty()) {
            String node = stack.pop();

            if (node.equals(target))
                return buildPath(parent, target);

            for (Edge e : g.getAdjList().get(node)) {
                if (e.isRestricted()) continue;

                if (!parent.containsKey(e.getTo())) {
                    parent.put(e.getTo(), node);
                    stack.push(e.getTo());
                }
            }
        }
        return null;
    }

    // -------------------------------
    // Dijkstra (uses energy weights)
    // -------------------------------
    public static List<String> dijkstra(Graph g, String start, String target) {
        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

        for (String n : g.getNodes().keySet())
            dist.put(n, Integer.MAX_VALUE);

        dist.put(start, 0);
        pq.add(start);
        parent.put(start, null);

        while (!pq.isEmpty()) {
            String node = pq.remove();

            if (node.equals(target))
                return buildPath(parent, target);

            for (Edge e : g.getAdjList().get(node)) {
                if (e.isRestricted()) continue;

                int newDist = dist.get(node) + e.getEnergy();

                if (newDist < dist.get(e.getTo())) {
                    dist.put(e.getTo(), newDist);
                    parent.put(e.getTo(), node);
                    pq.add(e.getTo());
                }
            }
        }
        return null;
    }

    // Helper to reconstruct path
    private static List<String> buildPath(Map<String, String> parent, String target) {
        List<String> path = new ArrayList<>();
        for (String at = target; at != null; at = parent.get(at))
            path.add(at);

        Collections.reverse(path);
        return path;
    }
}
