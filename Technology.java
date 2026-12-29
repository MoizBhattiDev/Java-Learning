class Device {
    private String brand;
    private double price;

    Device(String brand, double price){
        this.brand = brand;
        this.price = price;
    }
    public String getBrand(){
        return this.brand;
    }
    public double getPrice(){
        return this.price;
    }
    public void turnOn(){
        System.out.println("Device turned on");
    }
}

class Laptop extends Device {
    private int ram;
    Laptop(String brand, double price, int ram){
        this.ram = ram;
        super(brand, price);

    }
    public int getRam(){
        return this.ram;
    }
    public void displayInfo(){
        System.out.println(getBrand() + " " + getPrice() + " " + getRam());
    }
}

public class Technology {
    public static void main(String[] args) {
        Laptop l1 = new Laptop("Apple", 1500, 16);
        l1.displayInfo();
        l1.turnOn();
    }
}