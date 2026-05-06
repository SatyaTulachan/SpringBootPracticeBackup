package model;

public class Scheduler extends User {
    public Scheduler(String id, String name, String password) {
        super(id, name, password, "Scheduler");
    }

    @Override
    public String getDashboardTitle() {
        return "Scheduler Dashboard - " + getName();
    }
}