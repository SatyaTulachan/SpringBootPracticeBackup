//public class Account {
//    private String accountNumber;
//    private double balance;
//    private String accountHolderName;
//
//    void  setAccountNumber(String accountNumber){
//        this.accountNumber = accountNumber;
//    }
//    void setBalance(double balance){
//        this.balance = balance;
//    }
//    void setAccountHolderName(String accountHolderName){
//        this.accountHolderName = accountHolderName;
//    }
//    String getAccountNumber(){
//        return accountNumber;
//    }
//    String getAccountHolderName(){
//        return accountHolderName;
//    }
//    double getBalance(){
//        return balance;
//    }
//    void deposit(double amount){
//        if(amount > 0){
//            this.balance += amount;
//        }
//    }
//    void withdraw(double amount){
//        if(amount > 0 && balance >= amount){
//            this.balance -= amount;
//        }
//    }
//}

public interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    void calculateInterest();
    void viewBalance();
}