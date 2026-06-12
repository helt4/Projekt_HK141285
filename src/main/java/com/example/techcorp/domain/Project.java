package com.example.techcorp.domain;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private String name;
    private int requiredWork;
    private int requiredPMs;
    private double reward;
    private boolean rewardClaimed = false;
    private int progress = 0;
    private List<Workable> team = new ArrayList<>();
    private ProjectStatus status = ProjectStatus.PLANNED;

    public Project(String name, int requiredWork, int requiredPMs, double reward) {
        this.name = name; this.requiredWork = requiredWork;
        this.requiredPMs = requiredPMs; this.reward = reward;
    }

    public void addWorker(Workable w) { if (w != null) team.add(w); }
    public void removeWorker(Workable w) { team.remove(w); } // NOWOSC: Usuwanie pracownika z projektu

    public boolean canStart() {
        long pmCount = team.stream().filter(w -> w instanceof ProjectManager).count();
        return pmCount >= requiredPMs;
    }

    public void start() { if (status == ProjectStatus.PLANNED) status = ProjectStatus.IN_PROGRESS; }

    public void workOneTurn() {
        if (status != ProjectStatus.IN_PROGRESS) return;
        for (Workable w : team) progress += w.work();
        if (progress >= requiredWork) {
            progress = requiredWork;
            status = ProjectStatus.FINISHED;
        }
    }

    public boolean isFinished() { return status == ProjectStatus.FINISHED; }
    public boolean isRewardClaimed() { return rewardClaimed; }
    public void claimReward() { this.rewardClaimed = true; }
    public double getReward() { return reward; }
    public String getName() { return name; }
    public int getRequiredWork() { return requiredWork; }
    public int getRequiredPMs() { return requiredPMs; }
    public int getProgress() { return progress; }
    public ProjectStatus getStatus() { return status; }
}
