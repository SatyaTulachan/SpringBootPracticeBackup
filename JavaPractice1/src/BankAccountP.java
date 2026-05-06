public class BankAccountP {
    String accountNumber;
    String name;
    String accountType;
    double amount;
    BankAccountP(double amount){
        this.accountNumber=accountNumber;
        this.name=name;
        this.accountType=accountType;
        this.amount = amount;
    }

    void withdraw() {
        System.out.println("Withdrawing");
    }
}
