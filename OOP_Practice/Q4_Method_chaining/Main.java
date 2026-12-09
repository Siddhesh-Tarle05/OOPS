package OOP_Practice.Q4_Method_chaining;
class Person{
    String name;
    int age;
    String city;

    public Person setName(String name){
        this.name=name;
        return this;
    }
    public Person setAge(int age){
        this.age=age;
        return this;
    }
    public Person setCity(String city){
        this.city=city;
        return this;
    }
    public void display(){
        System.out.println("name: "+ name+ "  age: "+age+"  city: "+city);
    }

}
public class Main {
    public static void main(String args []){
        Person p =  new Person();
        p.setName("sid").setAge(20).setCity("pune").display();
    }
    
}
