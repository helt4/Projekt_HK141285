package com.example.techcorp.domain;
public abstract class Employee implements Workable {
    private String name; private int skill; private double salary;
    public Employee(String name, int skill, double salary) {
        this.name = name; this.skill = skill; this.salary = salary;
    }
    @Override public double getCost() { return salary; }
    @Override public String getName() { return name; }
    public int getSkill() { return skill; }
}
