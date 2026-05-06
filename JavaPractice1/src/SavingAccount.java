//public class SavingAccount extends BankAccountP{
//
//    private static double amount;
//
//    SavingAccount(double amount) {
//        super(amount);
//    }
//    @Override
//    void withdraw(){
//        if(amount>100){
//            amount =-2;
//        }
//        System.out.println("Your amount is "+amount);
//    }
//}
//public class SavingAccount  extends BankAccount{
//
//    double balance=2000;
//    SavingAccount(String name, double amount) {
//        super(amount,name,"Saving");
//    }
//
//    void withdraw() {
//        if (balance > 100) {
//            System.out.println("Withdrawn " + amount + " by " + name + " in " + accountType);
//        }
//    }
//}
public class SavingAccount implements Account{
    double balance;
    double interest;
    double interestRate=0.05;


    public SavingAccount(double balance){
        this.balance = balance;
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
        System.out.println("Interest is "+interest);
        balance+=interest;
        System.out.println("With interest your balance is "+ balance);

    }

    @Override
    public void viewBalance() {
        System.out.println("Saving account balance is "+balance);
    }
}