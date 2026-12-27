class BankAccount{
    private String owner;
    private double balance;
    BankAccount(String owner, double balance){
        this.owner = owner;
        this.balance = balance;
    }
    public String getOwner(){
        return this.owner;
    }
    public double getBalance(){
        return this.balance;
    }
    void setOwner(String owner){
        this.owner = owner;
    }
    void setBalance(double balance){
        this.balance = balance;
    }
    public void deposit(double amount){
        setBalance(getBalance() + amount);
    }
    public void withdraw(double amount){
        if(getBalance() <= amount){
            System.out.println("Insufficient funds.");
        } else {
            setBalance(getBalance() - amount);
        }
    }
}

public class Bank {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("Alex", 500);
        b1.deposit(200);
        b1.withdraw(100);

        b1.withdraw(1000);

        System.out.println("Final Balance: " + "$" + b1.getBalance());
    }
}
