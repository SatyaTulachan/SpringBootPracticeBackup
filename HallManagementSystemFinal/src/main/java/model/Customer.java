package model;

public class Customer extends User {
    public Customer(String id, String name, String password) {
        super(id, name, password, "Customer");
    }

    @Override
    public String getDashboardTitle() {
        return "Customer Dashboard - " + getName();
    }
}