//class BankAccount {
//    private  String accountNumber;
//    private String bankName;
//    private double balance;
//    private double employee_salary;
//    String  getAccountNumber() {
//        return accountNumber;
//    }
//    void setAccountNumber(String accountNumber) {
//        this.accountNumber = accountNumber;
//    }
//    String getbankName() {
//        return bankName;
//    }
//    void setbankName(String bankName) {
//        this.bankName = bankName;
//    }
//    double getBalance() {
//        return balance;
//    }
//    void setBalance(double balance) {
//        this.balance = balance;
//    }
//    void setEmployeeSalary(double employeeSalary){
//        this.employee_salary = employeeSalary;
//    }
//    String getFormattedSalary(){
//        return String.format("$%.2f",employee_salary);
//    }
//}
class BankAccount {
    double amount;
    String name;
    String accountType;
    BankAccount(double amount, String name, String accountType) {
        this.amount = amount;
        this.name = name;
        this.accountType = accountType;
    }

    void deposit() {
        System.out.println("Depsoited " + amount + " by " + name + " in " + accountType);
    }
    void withdraw() {
        if (amount > 0) {
            System.out.println("Withdrawn " + amount + " by " + name + " in " + accountType);
        }
    }
}