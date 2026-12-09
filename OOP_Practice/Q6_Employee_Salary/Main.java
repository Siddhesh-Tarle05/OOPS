package OOP_Practice.Q6_Employee_Salary;
//Concepts: Getters, setters, access modifiers, controlled access.
class Employee {
    private int id;
    private double salary;
    private String name;

    Employee(int id, double salary, String name) {
        if (salary <= 0) {
            System.out.println("salary cannot be negative or 0");
            return;
        }
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public void setSalary(int value) {
        if (value <= 0) {
            System.out.println("salary cannot be negative or 0");
            return;
        }
        salary = value;
    }

    public void setName(String value) {
        if (value.length() == 0) {
            System.out.println("name cannot be empty");
            return;
        }
        name = value;
    }

    public void display() {
        System.out.println("name: " + name + "  salary: " + salary + "  id: " + id);
    }
}

public class Main {
    public static void main(String args[]) {
        Employee e1 = new Employee(101, 20000, "Sid");

        e1.setSalary(30000);
        e1.setSalary(-5000);

        e1.setName("Siddhu");
        e1.display();
    }
}
