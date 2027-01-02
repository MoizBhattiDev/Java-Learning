class Payment {
    private double amount;
    Payment(double amount){
        this.amount = amount;
    }
    public double getAmount(){
        return this.amount;
    }
    public void processPayment(){
        System.out.println("Nothing");
    }
}

class PaymentProcessor {
    void checkout(Payment payment){
        payment.processPayment();
    }
}

class CreditCard extends Payment {
    CreditCard(double amount){
        super(amount);
    }
    @Override
    public void processPayment(){
        System.out.println(getAmount() * (1 + (3/100.0)));
    }
}

class PayPal extends Payment {
    PayPal(double amount){
        super(amount);
    }
    @Override
    public void processPayment(){
        System.out.println(getAmount() * (1 + (5/100.0)));
    }
}

class DebitCard extends Payment {
    DebitCard(double amount){
        super(amount);
    }
    @Override
    public void processPayment(){
        System.out.println(getAmount());
    }
}



public class Pprocess {
    public static void main(String[] args) {
        Payment p1 = new CreditCard(100);
        Payment p2 = new PayPal(200);
        Payment p3 = new DebitCard(300);

        PaymentProcessor processor = new PaymentProcessor();

        processor.checkout(p1);
        processor.checkout(p2);
        processor.checkout(p3);
    }
}
