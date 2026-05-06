import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void main() {
//        BasicPractice basicPractice = new BasicPractice();
//        basicPractice.name();
//       ******************************************
//        Circle circle = new Circle(3);
//        Triangle triangle = new Triangle(5,5);
//        circle.show();
//        System.out.println(circle.area());
//        triangle.show();
//        System.out.println(triangle.area());

//    hawk hawk = new hawk();
//    rabbit rabbit = new rabbit();
//        hawk.hunt();
//        rabbit.flee();
//        rabbit.hunt();
//        Scanner scanner = new Scanner(System.in);
//        int[] result = new int[5];
//        int carry = 0;
//        System.out.println("Enter the first numbers:");
//        int n1 = scanner.nextInt();
//        scanner.nextLine();
//        String str1 = String.valueOf(n1);
//        System.out.println("Enter the second numbers:");
//        int n2 = scanner.nextInt();
//        scanner.nextLine();
//        String str2 = String.valueOf(n2);
//        int[] digits = new int[str1.length()];
//        int[] digits2 = new int[str2.length()];
//        for (int i = 0; i < str1.length(); i++) {
//            digits[i] = str1.charAt(i) - '0';
//        }
//        for (int j = 0; j < str2.length(); j++) {
//            digits2[j] = str2.charAt(j) - '0';
//        }
//        for (int k = 0; k < digits.length; k++) {
//            if (digits[k] == 1 && digits2[k] == 1) {
//                if (carry == 1) {
//                    result[k] = 1;
//                } else {
//                    result[k] = 0;
//                }
//                carry = 1;
//
//
//            } else if (digits[k] == 1 && digits2[k] == 0 || digits[k] == 0 && digits2[k] == 1) {
//                if (carry == 1) {
//                    result[k] = 0;
//                    carry = 1;
//                } else {
//                    result[k] = 1;
//                    carry = 0;
//                }
//
//            } else {
//                if (carry == 1) {
//                    result[k] = 1;
//                } else {
//                    result[k] = 0;
//                    carry = 0;
//                }
//            }
//
//        }
//        System.out.println();
//        System.out.println(result[0] + result[1] + result[2] + result[3] + result[4]);
//
//    Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter the first binary number:");
//        String binary1 = scanner.nextLine().trim();
//        System.out.println("Enter the second binary number:");
//        String binary2 = scanner.nextLine().trim();
//        int maxLength = Math.max(binary1.length(),binary2.length());
//        binary1 = String.format("%"+maxLength+"s",binary1).replace(' ','0');
//        binary2 = String.format("%"+maxLength+"s",binary2).replace(' ','0');
//        int[] result = new int[maxLength+1];
//        int carry =0;
//        System.out.println(binary1.charAt(2));
//        for(int i=maxLength-1;i>=0;i--){
//            int d1 = binary1.charAt(i)-'0';
//            int d2 = binary2.charAt(i)-'0';
//
//            int sum = d1+d2+carry;
//            result[i+1]=sum%2;
//            carry = sum/2;
//        }
//        result[0]=carry;
//
//        StringBuilder sb = new StringBuilder();
//        int start = (result[0]==0)?1:0;
//        for(int i=start;i<result.length;i++){
//            sb.append(result[i]);
//        }
//        System.out.println(sb.toString());
//    }
//}
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter the first number:");
//        String first = scanner.nextLine().trim();
//        System.out.println("Enter the second number:");
//        String second = scanner.nextLine().trim();
//        String result = "0";
//        for (int i = second.length() - 1; i >= 0; i--) {
//            if (second.charAt(i) == '1') {
//                int shift = second.length() - 1 - i;
//                result = addBinary(result, first + "0".repeat(shift));
//            }
//        }
//        System.out.println("Result:" + result);
//    }
//
//    static String addBinary(String binary1, String binary2) {
//        int maxLength = Math.max(binary1.length(), binary2.length());
//        binary1 = String.format("%" + maxLength + "s", binary1).replace(' ', '0');
//        binary2 = String.format("%" + maxLength + "s", binary2).replace(' ', '0');
//        int[] result = new int[maxLength + 1];
//        int carry = 0;
//        for (int i = binary1.length() - 1; i >= 0; i--) {
//            int d1 = binary1.charAt(i) - '0';
//            int d2 = binary2.charAt(i) - '0';
//            int sum = d1 + d2 + carry;
//            result[i + 1] = sum % 2;
//            carry = sum / 2;
//        }
//        result[0] = carry;
//        StringBuilder sb = new StringBuilder();
//        int start = (result[0]==0) ? 1 : 0;
//        for (int i=start; i< result.length; i++) {
//            sb.append(result[i]);
//        }
//        return sb.toString();
//    }
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter the number:");
//        int num = scanner.nextInt();
//        StringBuilder sb = new StringBuilder();
//
//
//        while (num != 0) {
//            int result = num%2;
//            sb.insert(0,result);
//            num = num/2;
//        }
//        System.out.println(sb.toString());

//CHECKING THE JAVA INSTALLATION
//        System.out.println("Java version: "+System.getProperty("java.version"));
//        System.out.println("Java home: " +System.getProperty("java home"));
//        System.out.println("Java Runtime version: "+ System.getProperty("java.runtime.version"));
//        System.out.println("Java Vendor: "+ System.getProperty("java.vendor"));
//        System.out.println("Java Vendor url: "+ System.getProperty("java.vendor.url"));
//        System.out.println("Java Class Path: "+ System.getProperty("java.class.path"));
//
//        SUM OF THE DIGITS
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the number(type X to stop): ");
//        int count=0;
//        int sum=0;
//        while(sc.hasNextInt()) {
//            int num = sc.nextInt();
//            sum+=num;
//            count++;
//        }
//        System.out.println("The sum is "+sum);
//        System.out.println("The count is "+count);
//        sc.close();
//
//        Area of hexagon
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the side of the hexagon: ");
//        int s=sc.nextInt();
//        System.out.println(6*Math.pow(s,2)/(4*Math.tan(Math.PI/6)));
//
//        Reversing the String
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter any sentence of the word:");
//        String sentence = sc.nextLine();
//        StringBuilder sentenceBuilder = new StringBuilder();
//        for(int i = sentence.length();i>0;i--) {
//            sentenceBuilder.append(sentence.charAt(i-1));
//        }
//        System.out.println(sentenceBuilder.toString());
//
//        Counting the letter , number and spaces
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the text: ");
//        String text = sc.nextLine();
//        char[] arr = text.toCharArray();
//        int letter=0;
//        int digit=0;
//        int spaces=0;
//        int other=0;
//        for (int i = 0; i < text.length(); i++) {
//            if (Character.isLetter(arr[i])) {
//                letter++;
//            }else if (Character.isDigit(arr[i])) {
//                digit++;
//            }else if (arr[i] == ' ') {
//                spaces++;
//            }else {
//                other++;
//            }
//        }
//        System.out.println("Letters: "+letter);
//        System.out.println("Digits: "+digit);
//        System.out.println("Spaces: "+spaces);
//        System.out.println("Others: "+other);
//
//        Encapsulation
//        Person person = new Person();
//        person.setName("Ram Pokhrel");
//        person.setAge(18);
//        person.setSalary(10000.8987);
//        String name =  person.getName();
//        int age = person.getAge();
//        double salary = person.getSalary();
//        System.out.println("Name: " + name);
//        System.out.println("Age: " + age);
//        System.out.println("Salary: " + salary);
//
//        BankAccount bankAccount = new BankAccount();
//        bankAccount.setAccountNumber("34243254532");
//        bankAccount.setBalance(salary);
//        bankAccount.setbankName("Nic Asia Bank Limited");
//        bankAccount.setEmployeeSalary(salary);
//        String accountNumber = bankAccount.getAccountNumber();
//        String bankName = bankAccount.getbankName();
//        double balance = bankAccount.getBalance();
//        String formattedSalary = bankAccount.getFormattedSalary();
//        System.out.println("Account Number: " + accountNumber);
//        System.out.println("Bank Name: " + bankName);
//        System.out.println("Balance: " + balance);
//        System.out.println("Formatted Salary: " + formattedSalary);
//        cicle
//              Circle circle = new Circle();
//              circle.setRadius(5.5);
//              double radius = circle.getRadius();
//              double area = circle.calculateArea();
//              double perimeter = circle.calculatePerimeter();
//            System.out.println("Radius is " + radius);
//            System.out.println("Area is "+ area );
//            System.out.println("Perimeter is "+ perimeter);
//
//        Withdraw & Deposit
//    Account account = new Account();
//    account.setAccountNumber("3829712973");
//    account.setBalance(500.89);
//    account.setAccountHolderName("John Doe");
//
//    String accountNumber = account.getAccountNumber();
//    String accountHolderName = account.getAccountHolderName();
//    double accountBalance = account.getBalance();
//    account.withdraw(20);
//    account.deposit(20);
//        System.out.println("Account Number: " + accountNumber);
//        System.out.println("Account Holder Name: " + accountHolderName);
//        System.out.println("Balance: " + accountBalance);
//
//        Polymorphism
//        Animal animal = new Animal("animal");
//        Bird bird = new Bird("bird");
//        Cat cat = new Cat("cat");
//        System.out.println(animal.name);
//        animal.sound();
//        animal.move();
//        System.out.println(bird.name);
//        bird.sound();
//        bird.move();
//        System.out.println(cat.name );
//        cat.sound();
//        cat.move();
//        BankAccountP bankaccount = new BankAccountP(300);
//        SavingAccount savingaccount = new SavingAccount(500);
//        savingaccount.withdraw();
//        Inheritage
//        Vehicle vehicle = new Vehicle("car");
//        Car car = new Car("Suzuki");
//        vehicle.drive();
//        car.drive();
//        SavingAccount savingAccount = new SavingAccount("Ram",233);
//
//        savingAccount.withdraw();
//        savingAccount.deposit();
//        System.out.println("Name "+savingAccount.name);
//        Employee employee = new Employee("Ram","C.E.O.",101);
//        System.out.println(employee);
//        employee.getEmployeeID();
//        Manager manager = new Manager("Ram","Sundhara",10000, 31);
//        Developer developer = new Developer("Ram","Sundhara",10000, 55);
//        developer.bonusCalculation();
//        manager.bonusCalculation();
//        Dog d = new Dog();
//        d.bark();
//
//        Interface
//        Flyable[] flyables = {new Spacecraft(),new Airplane(),new Helicopter()};
//        for (Flyable flyable : flyables) {
//            flyable.fly_obj();
//        }
//        Bank bank = new Bank();
//        SavingAccount sa = new SavingAccount(1000);
//        CurrentAcoount ca = new CurrentAcoount(1000);
//        bank.addAccount(sa);
//        bank.addAccount(ca);
//        bank.viewAccounts();
//
//        sa.deposit(200);
//        sa.withdraw(300);
//        sa.calculateInterest();
//        sa.viewBalance();
//        ca.deposit(100);
//        ca.withdraw(400);
//        ca.calculateInterest();
//        ca.viewBalance();
//
//        Resizing a rectangel
//        Rectangle rectangle = new Rectangle(15,10);
//        rectangle.beforeCallingResize();
//        rectangle.resizeHeight(15);
//        rectangle.resizeWidth(30);
//        rectangle.afterCallingResize();
//
//        sorting through selectionsorting and bubblesorting
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the size of the array:");
//        int n = sc.nextInt();
//        int[] arr1 = new int[n];
//        int[] arr2 = new int[n];
//        System.out.println("Enter the elements of the array for Selection sorting:");
//        for (int i = 0; i < n; i++) {
//            arr1[i] = sc.nextInt();
//        }
//        System.out.println("Enter the elements of the array for Bubble sorting:");
//        for (int i = 0; i < n; i++) {
//            arr2[i] = sc.nextInt();
//        }
//        SelectionSort selectionSort = new SelectionSort();
//        selectionSort.sort(arr1);
//        System.out.println("Selection sorted numbers are: ");
//        for (int sortedNumber : arr1){
//            System.out.println(sortedNumber);
//        }
//        Bubblesorting bubblesorting = new Bubblesorting();
//        bubblesorting.sort(arr2);
//        System.out.println("Bubble sorted numbers are:");
//        for (int sortedNumber : arr2){
//            System.out.println(sortedNumber);
//        }
        Scanner sc = new Scanner(System.in);
        String choice;
        do {
            System.out.println("Enter the name of the student:");
            String name = sc.nextLine();
            System.out.println("Enter the quiz marks of the student:");
            int score = sc.nextInt();
            sc.nextLine();
            if (score < 0 || score > 100) {
                System.out.println("Invalid score");
            }
            if (name.isEmpty()){
                displayPerformance(score);
            }else {
                displayPerformance("name",score);
            }
            System.out.println("Do you wan to continue(Yes/No): ");
            choice = sc.nextLine();


        }while (choice.equalsIgnoreCase("Yes"));


    }
    public static void displayPerformance(int score){
        if( score >=0 && score <=39){
            System.out.println("Remarks: Needs Improvement");
        } else if (score>39 && score<=54) {
            System.out.println("Remarks: Below Average");
        } else if (score>54 && score<=64) {
            System.out.println("Remarks: Satifactory");
        }else if (score>64 && score<=74) {
            System.out.println("Remarks: Commendable");
        } else if (score>74 && score<=84) {
            System.out.println("Remarks: Excellent");
        }else {
            System.out.println("Remarks: Exceptional");
        }
    }
    public static void displayPerformance(String name, int score){
        System.out.println("Name: " + name);
        displayPerformance(score);
    }


}