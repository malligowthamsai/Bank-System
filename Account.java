public class Account {

    private int accountNumber;
    private String holderName;
    private double balance;

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {

        if(amount > balance){
            System.out.println("Insufficient balance");
            return;
        }

        balance -= amount;
    }

    public double getBalance(){
        return balance;
    }

}
