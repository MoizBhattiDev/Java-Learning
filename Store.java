class Product{
    private String name;
    private double price;
    private static int totalProducts = 0;

    Product(String name, double price){
        this.name = name;
        this.price = price;
        totalProducts++;
    }
    public String getName(){
        return this.name;
    }
    public double getPrice(){
        return this.price;
    }
    public static int getTotalProducts(){
        return totalProducts;
    }
}

public class Store{
    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 1000);
        Product p2 = new Product("Monitor", 300);
        Product p3 = new Product("Keyboard", 100);

        System.out.println(p1.getName());
        System.out.println(p1.getPrice());

        System.out.println(p2.getName());
        System.out.println(p2.getPrice());

        System.out.println(p3.getName());
        System.out.println(p3.getPrice());

        System.out.println(Product.getTotalProducts());
        
    }
}