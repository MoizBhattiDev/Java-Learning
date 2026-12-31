class Employee {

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

    public double calculateSalary(){
        return getSalary();
    }


}

class Manager extends Employee {

    private double bonus;

    Manager(String name, double salary, double bonus){
        super(name, salary);
        this.bonus = bonus;
    }

    public double getBonus(){
        return this.bonus;
    }

    @Override

    public double calculateSalary(){
        return super.calculateSalary() + getBonus();
    }
    
}

class Developer extends Employee {

    private double overtimeHours;

    Developer(String name, double salary, double overtimeHours){
        this.overtimeHours = overtimeHours;
        super(name, salary);
    }

    public double getOvertimeHours(){
        return this.overtimeHours;
    }

    @Override


    public double calculateSalary(){
        return super.calculateSalary() + (getOvertimeHours() * 50);
    }
}




public class EmployeeSalarySystem {
    public static void main(String[] args) {
        Employee e1 = new Employee("John", 5000);
        Manager m1 = new Manager("Alex", 6000, 1500);
        Developer d1 = new Developer("David", 7000, 10);

        System.out.println(e1.calculateSalary());
        System.out.println(m1.calculateSalary());
        System.out.println(d1.calculateSalary());
    }
}
