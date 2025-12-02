package com.Group10.DroneNetwork;

import com.Group10.DroneNetwork.algorithms.RoutePlanner;
import com.Group10.DroneNetwork.io.JsonLoader;
import com.Group10.DroneNetwork.model.Drone;
import com.Group10.DroneNetwork.model.Graph;

import java.io.FileWriter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Graph g;
        try {
            g = JsonLoader.loadGraph("src/main/resources/example1.json");
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }

        System.out.println("Graph loaded successfully!");

        while (true) {
            System.out.println("\n===== GRAPH EDITOR MENU =====");
            System.out.println("1. Add Node");
            System.out.println("2. Remove Node");
            System.out.println("3. Add Edge");
            System.out.println("4. Remove Edge");
            System.out.println("5. Restrict Edge");
            System.out.println("6. Unrestrict Edge");
            System.out.println("7. Update Edge");
            System.out.println("8. Print Graph");
            System.out.println("9. Save Graph to JSON");
            System.out.println("10. Start Drone Delivery");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Node ID: ");
                    String id = sc.nextLine();
                    System.out.print("Type (delivery/distributor/charging): ");
                    String type = sc.nextLine();
                    g.addNode(id, type, null, null);
                }

                case 2 -> {
                    System.out.print("Node ID to delete: ");
                    String id = sc.nextLine();
                    g.removeNode(id);
                }

                case 3 -> {
                    System.out.print("From: ");
                    String from = sc.nextLine();
                    System.out.print("To: ");
                    String to = sc.nextLine();
                    System.out.print("Energy: ");
                    int e = sc.nextInt();
                    System.out.print("Capacity: ");
                    int c = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Bidirectional (true/false): ");
                    boolean b = sc.nextBoolean();
                    sc.nextLine();

                    g.addEdge(from, to, e, c, false, null);
                    if (b) g.addEdge(to, from, e, c, false, null);
                }

                case 4 -> {
                    System.out.print("From: ");
                    String f = sc.nextLine();
                    System.out.print("To: ");
                    String t = sc.nextLine();
                    g.removeEdge(f, t);
                }

                case 5 -> {
                    System.out.print("From: ");
                    String f = sc.nextLine();
                    System.out.print("To: ");
                    String t = sc.nextLine();
                    g.restrictEdge(f, t);
                }

                case 6 -> {
                    System.out.print("From: ");
                    String f = sc.nextLine();
                    System.out.print("To: ");
                    String t = sc.nextLine();
                    g.unrestrictEdge(f, t);
                }

                case 7 -> {
                    System.out.print("From: ");
                    String f = sc.nextLine();
                    System.out.print("To: ");
                    String t = sc.nextLine();
                    System.out.print("New Energy: ");
                    int e = sc.nextInt();
                    System.out.print("New Capacity: ");
                    int c = sc.nextInt();
                    sc.nextLine();
                    g.updateEdge(f, t, e, c);
                }

                case 8 -> g.printGraph();

                case 9 -> {
                    try {
                        FileWriter writer = new FileWriter("src/main/resources/output_graph.json");
                        writer.write(g.convertToJSON());
                        writer.close();
                        System.out.println("Graph saved!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

                case 10 -> {
                    System.out.print("Start node: ");
                    String start = sc.nextLine();
                    System.out.print("Drone max energy: ");
                    int maxE = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Destination: ");
                    String destination = sc.nextLine();

                    Drone d = new Drone(start, maxE);
                    RoutePlanner rp = new RoutePlanner(g);
                    rp.executeDelivery(d, destination);
                }

                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}