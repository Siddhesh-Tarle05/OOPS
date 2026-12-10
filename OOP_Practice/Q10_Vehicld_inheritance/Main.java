package OOP_Practice.Q10_Vehicld_inheritance;
class Vehicle{
    String brand;
    double speed;
    Vehicle(String brand, double speed){
        this.brand= brand;
        this.speed=speed;
        System.out.println("brand "+brand+" speed"+speed);
    }
}
class Car extends Vehicle{
    int numberOfDoors;
    Car(int value,String brand, double speed){
     this.numberOfDoors=value;
     super(brand,speed);
     System.out.println("numberOfDoors "+ numberOfDoors);
    }
}
public class Main {
    public static void main(String[] args) {
         Car c = new Car(4, "bmw", 50);
    }
   
}
