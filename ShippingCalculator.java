class ShoppingCalculator {
    public double calculateCost(double weight){
        return weight * 5;
    }
    public double calculateCost(double weight, double expressFee){
        return weight * 5 + expressFee;
    }
    public double calculateCost(double weight, double expressFee, double discount){
        return calculateCost(weight, expressFee) * (1 - (discount / 100));
    }
    
}


public class ShippingCalculator {
    public static void main(String[] args) {
        ShoppingCalculator c1 = new ShoppingCalculator();

        System.out.println(c1.calculateCost(10));
        System.out.println(c1.calculateCost(10, 20));
        System.out.println(c1.calculateCost(10, 20, 10));

        
    }
}
