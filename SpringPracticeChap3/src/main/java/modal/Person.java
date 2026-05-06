package modal;

public class Person {
    private String name;
    private Parrot parrot;

    public void setName(String name) {
        this.name = name;
    }
    public void setParrot(Parrot parrotName) {
        this.parrot = parrotName;
    }
    public String getName(){
        return this.name;
    }
    public Parrot getParrot(){
        return parrot;
    }
}
