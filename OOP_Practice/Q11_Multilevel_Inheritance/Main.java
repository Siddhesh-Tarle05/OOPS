package OOP_Practice.Q11_Multilevel_Inheritance;
class Person{
    private String name;
    Person(String name){
        this.name  = name;
    }
    public void display(){
        System.out.println("person name "+name);
    }
}
class Employee extends Person{
    private double salary;
    Employee(double salary,String name){
        super(name);
        this.salary=salary;
    }
    @Override
    public void display(){
        super.display();
        System.out.println("employee sal "+ salary);
    }
}
class Manager extends Employee{
    private String department;
    Manager(String department,double salary,String name){
        super(salary, name);
        this.department=department;
    }
    @Override
    public void display(){
        super.display();
        System.out.println("man depart "+ department);
    }
}
public class Main {
    public static void main(String[] args) {
        Manager m =  new Manager("IT", 200000, "Sid");
        m.display();
    }
}
