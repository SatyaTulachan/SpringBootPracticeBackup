public class Car extends Vehicle{

    Car(String name) {
        super(name);
    }

    @Override
    void drive(){
        System.out.println("Reparing "+name);
    }
}
