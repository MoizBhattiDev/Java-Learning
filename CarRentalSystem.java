class Vehicle{
    private String brand;
    private int rent;

    Vehicle(){
        this("Unknown", 50);
    }
    Vehicle(String brand){
        this(brand, 50);
    }
    Vehicle(String brand, int rent){
        this.brand = brand;
        this.rent = rent;
    }

    public String getBrand(){
        return this.brand;
    }

    public int getRent(){
        return this.rent;
    }

    public int calculateCost(int days){
        return getRent() * days;
    }
    public double calculateCost(int days, int discount){
        return calculateCost(days) * (1-(discount/100.0));
    }
}

class Luxury extends Vehicle {
    Luxury(){
        this("Unknown", 100);
    }
    Luxury(String brand){
        this(brand, 100);
    }
    Luxury(String brand, int rent){
        super(brand, rent);
    }
    
    @Override

    public int calculateCost(int days){
        return super.calculateCost(days) + (days * 100);
    }
}


public class CarRentalSystem {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Toyota", 50);
        Luxury l1 = new Luxury("BMW", 200);
        Vehicle v2 = new Vehicle();

        System.out.println(v1.calculateCost(3));
        System.out.println(v1.calculateCost(3, 10));
        System.out.println(l1.calculateCost(3));
        System.out.println(l1.calculateCost(3, 10));
        System.out.println(v2.calculateCost(2));
    }
}
