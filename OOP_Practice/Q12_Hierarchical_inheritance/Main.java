package OOP_Practice.Q12_Hierarchical_inheritance;
class Employee{
    private String name;
    private double salary;
    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
    }
    public void work(){
        System.out.println("employee is doing work");
    }
}
class Developer extends Employee{
    private String language;
    Developer(String name,double salary,String lang){
        super(name, salary);
        language=lang;
    }
    @Override
    public void work(){
        System.out.println("Developer is working");
    }
    
}
class Tester extends Employee{
    private String testingTool;
    Tester(String name,double salary,String TT){
        super(name, salary);
        testingTool=TT;
    }
    @Override
    public void work(){
        System.out.println("Tester is working");
    }
}
public class Main {
    public static void main(String[] args) {
        Employee [] employees = {
            new Developer(null, 0, null),
            new Tester(null, 0, null)
        };
        for (Employee e: employees) {
            e.work();
        }
    }
}
