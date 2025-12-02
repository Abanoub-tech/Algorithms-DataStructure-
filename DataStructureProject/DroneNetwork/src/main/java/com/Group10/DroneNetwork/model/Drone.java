package com.Group10.DroneNetwork.model;

public class Drone {
    private String currentNode;
    private int maxEnergy;
    private int energy;

    public Drone(String startNode, int maxEnergy) {
        this.currentNode = startNode;
        this.maxEnergy = maxEnergy;
        this.energy = maxEnergy;
    }

    public String getCurrentNode() { return currentNode; }
    public int getEnergy() { return energy; }
    public int getMaxEnergy() { return maxEnergy; }

    public void setCurrentNode(String node) { this.currentNode = node; }

    public void recharge() {
        this.energy = maxEnergy;
    }

    public void consumeEnergy(int amount) {
        this.energy -= amount;
    }
}
