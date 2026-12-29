class Shipment{
    private String trackingNumber;
    protected double weight;

    Shipment(String trackingNumber, double weight){
        this.trackingNumber = trackingNumber;
        this.weight = weight;
    }
    public String getTrackingNumber(){
        return this.trackingNumber;
    }
    protected double calculateBaseCost(){
        return weight * 5;
    }
}

class ExpressShipment extends Shipment {
    private double expressFee;

    ExpressShipment(String trackingNumber, double weight, double expressFee){
        super(trackingNumber,weight);
        this.expressFee = expressFee;
    }
    public double getTotalCost(){
        return calculateBaseCost() + expressFee;
    }

    public void increaseWeight(double amount){
        if(amount <= 0){
            System.out.println("Not positive");
        } else {
            weight = weight + amount;
        }
    }
    
    public void displayInfo(){
        System.out.println(getTrackingNumber() + " " + weight + " " + getTotalCost());
    }
}

public class Shipping {
    public static void main(String[] args) {
        ExpressShipment s1 = new ExpressShipment("ABC123", 10, 20);
        s1.displayInfo();
        s1.increaseWeight(5);
        s1.displayInfo();
    }
}
