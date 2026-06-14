package com.example.techcorp.domain;
import java.util.ArrayList; import java.util.List;
public class Company implements java.io.Serializable {
    private String name; private double cash;
    private List<Workable> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();
    public Company(String name, double cash) { this.name = name; this.cash = cash; }
    public void hire(Workable w) { employees.add(w); }
    public void addProject(Project p) { projects.add(p); }
    public void reduceCash(double amount) { this.cash -= amount; }
    public void addCash(double amount) { this.cash += amount; }
    public String getName() { return name; }
    public double getCash() { return cash; }
    public List<Workable> getEmployees() { return employees; }
    public List<Project> getProjects() { return projects; }
}
