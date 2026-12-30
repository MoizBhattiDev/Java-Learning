class AreaCalculator {
    public int area(int side){
        return side * side;
    }
    public int area(int length, int width){
        return length * width;
    }
    public double area(double radius){
        return Math.PI * Math.pow(radius, 2);
    }
}

public class CalculatorArea {
    public static void main(String[] args) {
        AreaCalculator a1 = new AreaCalculator();

        System.out.println(a1.area(5));
        System.out.println(a1.area(4, 6));
        System.out.println(a1.area(3.0));
    }
}
