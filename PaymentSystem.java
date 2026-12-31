class Payment {
    private double amount;
    Payment(double amount){
        this.amount = amount;
    }
    public double getAmount(){
        return this.amount;
    }
    public void processPayment(){
        System.out.println("Processing Payment");
    }
}

class CreditCardPayment extends Payment {

    CreditCardPayment(double amount){
        super(amount);
    }

    @Override
    public void processPayment(){
        System.out.println(getAmount());
    }
}

class PayPalPayment extends Payment {
    PayPalPayment(double amount){
        super(amount);
    }
    @Override
    public void processPayment(){
        System.out.println(getAmount());
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Payment p1 = new Payment(100);
        CreditCardPayment p2 = new CreditCardPayment(250);
        PayPalPayment p3 = new PayPalPayment(75);

        p1.processPayment();
        p2.processPayment();
        p3.processPayment();
    }
}
