package model;

public class Project {

    private int id;
    private String title;
    private int totalDurationDays;
    private int remainingDays;
    private int deadlineDays;
    private int revenue;
    private String status;

    public Project(int id, String title, int totalDurationDays,
                   int remainingDays, int deadlineDays,
                   int revenue, String status) {
        this.id = id;
        this.title = title;
        this.totalDurationDays = totalDurationDays;
        this.remainingDays = remainingDays;
        this.deadlineDays = deadlineDays;
        this.revenue = revenue;
        this.status = status;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getTotalDurationDays() { return totalDurationDays; }
    public int getRemainingDays() { return remainingDays; }
    public int getDeadlineDays() { return deadlineDays; }
    public int getRevenue() { return revenue; }
    public String getStatus() { return status; }

    public void setRemainingDays(int remainingDays) {
        this.remainingDays = remainingDays;
    }

    public void setDeadlineDays(int deadlineDays) {
        this.deadlineDays = deadlineDays;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
