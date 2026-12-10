package OOP_Practice.Q7_Method_Overloading;
// Concepts: Method overloading, compile-time polymorphism, method signatures and return types.
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }
    //Experiment 1 — Change only the return type
    //Method overloading requires different method signatures, not just different return types.
    //The return type is not part of the method signature in Java.
    // public double add(int a, int b) {
    // return a + b;
    // }
}

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(10, 20));
        System.out.println(c.add(10, 20, 30));
        System.out.println(c.add(2.5, 3.5));
    }

    //Optional improvement — Static methods
//calculator does not maintain any instance variables. Therefore, you could also declare its methods as static.
}
