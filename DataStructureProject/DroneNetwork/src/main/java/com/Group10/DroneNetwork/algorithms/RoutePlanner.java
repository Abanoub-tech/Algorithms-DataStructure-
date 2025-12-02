package com.Group10.DroneNetwork.algorithms;

import com.Group10.DroneNetwork.model.Drone;
import com.Group10.DroneNetwork.model.Edge;
import com.Group10.DroneNetwork.model.Graph;

import java.util.List;

public class RoutePlanner {

    private Graph graph;

    public RoutePlanner(Graph graph) {
        this.graph = graph;
    }

    public void executeDelivery(Drone drone, String destination) {
        System.out.println("\n--- Starting Delivery ---");
        System.out.println("Drone at: " + drone.getCurrentNode());
        System.out.println("Destination: " + destination);

        List<String> path = Pathfinder.dijkstra(graph, drone.getCurrentNode(), destination);

        if (path == null) {
            System.out.println("ERROR: No available path!");
            return;
        }

        System.out.println("Computed path: " + path);

        for (int i = 0; i < path.size() - 1; i++) {
            String from = path.get(i);
            String to = path.get(i + 1);

            int cost = getEnergyCost(from, to);
            if (cost < 0) {
                System.out.println("Restricted edge encountered!");
                return;
            }

            // Check if drone has enough energy
            if (drone.getEnergy() < cost) {
                System.out.println("Low energy, searching for charging station...");
                redirectToCharger(drone);
                return;
            }

            drone.consumeEnergy(cost);
            drone.setCurrentNode(to);

            System.out.println("Moved: " + from + " -> " + to +
                    " | Energy used: " + cost +
                    " | Remaining: " + drone.getEnergy());
        }

        System.out.println("Delivery complete!");
    }

    private int getEnergyCost(String from, String to) {
        for (Edge e : graph.getAdjList().get(from)) {
            if (e.getTo().equals(to))
                return e.getEnergy();
        }
        return -1;
    }

    private void redirectToCharger(Drone drone) {
        System.out.println("Finding nearest charging node...");

        // simplified: pick ANY charging node
        for (String node : graph.getNodes().keySet()) {
            if (graph.getNodes().get(node).getType().equals("charging")) {
                System.out.println("Redirecting to: " + node);
                drone.recharge();
                drone.setCurrentNode(node);
                return;
            }
        }

        System.out.println("No charging stations available!");
    }
}