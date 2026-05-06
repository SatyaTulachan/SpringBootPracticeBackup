public class CurrentAcoount implements Account{
    double balance;
    double interest;
    double interestRate=0.3;
    double amount;

    public CurrentAcoount(double balance){
        this.balance=balance;
    }
    @Override
    public void deposit(double amount) {
        balance+=amount;
        System.out.println("Deposited "+ amount+" your new balance is "+balance);

    }

    @Override
    public void withdraw(double amount) {
        balance-=amount;
        System.out.println("After withdrawing "+ amount+" your new balance is "+balance);
    }

    @Override
    public void calculateInterest() {
        interest=balance*interestRate;
        System.out.println("Your interest is "+interest);
        balance+=interest;
        System.out.println("With interest your balance is "+ balance);
    }

    @Override
    public void viewBalance() {
        System.out.println("Current account balance is "+balance);
    }
}
