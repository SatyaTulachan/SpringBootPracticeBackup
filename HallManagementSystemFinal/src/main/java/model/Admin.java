package model;

public class Admin extends User {
    public Admin(String id, String name, String password) {
        super(id, name, password, "Administrator");
    }

    @Override
    public String getDashboardTitle() {
        return "Administrator Panel - " + getName();
    }
}