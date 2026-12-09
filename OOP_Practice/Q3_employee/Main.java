package OOP_Practice.Q3_employee;
//Concepts: Constructor overloading.
class Employee{
    private String name;
    private float salary;

    Employee(String name,float salary){
        this.name=name;
        this.salary=salary;
    }
    Employee(String name){
        this(name,0);
    }
    Employee(){
        this("unnamed");
    }
    public void display(){
        System.out.println("Employee name: "+ name+ "  salary: "+salary);
    }
}
public class Main {
    public static void main(String [] args){
    Employee e1 = new Employee();
    Employee e2 = new Employee("sid");
    Employee e3 = new Employee("siddhu",20000);
    e1.display();
    e2.display();
    e3.display();
    }

}
