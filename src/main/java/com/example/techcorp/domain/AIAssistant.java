package com.example.techcorp.domain;
public class AIAssistant implements Workable {
    private String name; private double cost;
    public AIAssistant(String name, double cost) { this.name = name; this.cost = cost; }
    @Override public int work() { return 15; }
    @Override public double getCost() { return cost; }
    @Override public String getName() { return name + " (AI)"; }
}
