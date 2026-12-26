class Student{
    private String name;
    private int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    
    String getName(){
        return this.name;
    }
    int getAge(){
        return this.age;
    }
    void setName(String name){
        this.name = name;
    }
    void setAge(int age){
        this.age = age;
    }
    public void introduce(){
        System.out.println("My name is " + getName() + " and I am " + getAge() + " years old.");
    }
}

public class Management {
    public static void main(String[] args) {
        Student s1 = new Student("Alex", 20);
        Student s2 = new Student("John", 19);
        s2.setAge(22);

        s1.introduce();
        s2.introduce();

    }
}