package model;

public class Manager extends User {
    public Manager(String id, String name, String password) {
        super(id, name, password, "Manager");
    }

    @Override
    public String getDashboardTitle() {
        return "Manager Dashboard - " + getName();
    }
}