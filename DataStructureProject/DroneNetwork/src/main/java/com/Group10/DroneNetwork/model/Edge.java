package com.Group10.DroneNetwork.model;

public class Edge {
    private String from;
    private String to;
    private int energy;
    private int capacity;
    private boolean restricted;
    private Integer distance;

    public Edge(String from, String to, int energy, int capacity, boolean restricted, Integer distance) {
        this.from = from;
        this.to = to;
        this.energy = energy;
        this.capacity = capacity;
        this.restricted = restricted;
        this.distance = distance;
    }

    public String getFrom() { return from; }
    public String getTo() { return to; }
    public int getEnergy() { return energy; }
    public int getCapacity() { return capacity; }
    public boolean isRestricted() { return restricted; }

    @Override
    public String toString() {
        return "Edge{" + from + " -> " + to +
                ", energy=" + energy +
                ", capacity=" + capacity +
                ", restricted=" + restricted + "}";
    }

    public void setEnergy(int energy) { this.energy = energy; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setRestricted(boolean restricted) { this.restricted = restricted; }
}