class Employee{
    private String name;
    private double salary;

    Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    public String getName(){
        return this.name;
    }
    public double getSalary(){
        return this.salary;
    }
    public void giveRaise(double amount){
        if(amount <= 0){
            System.out.println("Amount too low");
        }else{
            this.salary += amount;
        }
    }
}

class Manager extends Employee{
    private double bonus;

    Manager(String name, double salary, double bonus){
        super(name, salary);
        this.bonus = bonus;
    }
    public double getTotalCompensation(){
        return this.bonus + getSalary();
    }

    public void displayInfo(){
        System.out.println(getName() + " " + getSalary() + " " + getTotalCompensation() + " " + this.bonus);
    }

}

public class Payrollsystem {
    public static void main(String[] args) {
        Manager m1 = new Manager("Alex", 80000, 10000);
        m1.giveRaise(5000);
        m1.giveRaise(-2000);
        m1.displayInfo();
    }
}
