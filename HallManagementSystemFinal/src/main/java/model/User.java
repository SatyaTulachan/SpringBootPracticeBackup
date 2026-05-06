package model;

public abstract class User {
    private String id;
    private String name;
    private String password;
    private String role;

    public User(String id, String name, String password, String role) {
        this.id       = id;
        this.name     = name;
        this.password = password;
        this.role     = role;
    }

    public abstract String getDashboardTitle();

    public String getId()       { return id; }
    public String getName()     { return name; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    public void setName(String name)         { this.name = name; }
    public void setPassword(String password) { this.password = password; }

    public String toFileString() {
        return id + "," + name + "," + password + "," + role;
    }
}