//public class Employee extends Person {
//    String Position;
//    int id;
//    Employee(String firstName, String position, int id) {
//        super(firstName);
//        this.Position = position;
//        this.id = id;
//    }
//
//
//    @Override
//    void getLastName() {
//        System.out.println("Position: "+ Position);
//    }
//    void getEmployeeID() {
//        System.out.println("Id:"+id);
//    }
//    @Override
//    public String toString() {
//        return "First Name: " + firstName + ", Position: " + Position + ", Id: " + id;
//    }
//}
public class Employee {
    String name;
    String address;
    double salary;
    String jobTitle;
    int credit;
    double bonus;
    public Employee(String name, String address, double salary, String jobTitle, int credit) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
        this.credit = credit;
    }

    void bonusCalculation() {
        if(credit >= 30 && credit <=50) {
            bonus = (double)10/100*salary;
        }else if(credit >50) {
            bonus = (double) 20/100*salary;
        }else {
            System.out.println(bonus=0);
        }
        System.out.println(bonus);
    }
}
