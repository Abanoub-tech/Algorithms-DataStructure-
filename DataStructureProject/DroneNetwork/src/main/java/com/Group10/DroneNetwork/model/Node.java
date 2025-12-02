package com.Group10.DroneNetwork.model;

public class Node {
    private String id;
    private String type;
    private Integer x;
    private Integer y;

    public Node(String id, String type, Integer x, Integer y) {
        this.id = id;
        this.type = type;
        this.x = x;
        this.y = y;
    }

    public String getId() { return id; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return "Node{id='" + id + "', type='" + type + "'}";
    }
}