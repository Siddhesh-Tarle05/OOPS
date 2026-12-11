package OOP_Practice.Q8_Method_Overriding;
//Concepts: Method overriding, runtime polymorphism, dynamic method dispatch.
class Animal {
    public void sound() {
        System.out.println("sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("barking");
    }
    // public void run() {
    // System.out.println("Dog is running");
    // }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Meowing");
    }
}

class Cow extends Animal {
    @Override
    public void sound() {
        System.out.println("Mooing");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        Animal a3 = new Cow();

        a1.sound();
        // a1.run();
        a2.sound();
        a3.sound();
    }

//     Case 1: Calling sound()
// Animal a1 = new Dog();
// a1.sound();


// Compile time: The compiler checks whether sound() exists in Animal. Yes, so compilation succeeds.

// Runtime: Java checks the actual object, which is Dog, and executes Dog's overridden method.

// Output:
// Barking


// Case 2: Calling run()
// Animal a1 = new Dog();
// a1.run();


// Compile time: The compiler checks whether run() exists in Animal. It does not.

// Therefore, a compilation error occurs. The program never reaches runtime.
}

// Parent Class Reference vs Child Class Reference
// In Java, a parent class reference can refer to a child class object. This is called upcasting.

// Example:
// Employee e = new Developer();
// Developer d = new Developer();


// In both cases, the actual object is of type Developer, but the reference types are different.
// 1. Parent Class Reference
// Employee e = new Developer();


// Use a parent class reference when:
// - Only common functionality of the parent class is required.
// - We want to achieve runtime polymorphism.
// - We want to store different child class objects in a single array or collection.
// - We want to achieve loose coupling and flexibility.
// - We want to easily replace one implementation with another.
// Example:
// Employee[] employees = {
//     new Developer(),
//     new Tester()
// };

// for (Employee e : employees) {
//     e.work();
// }


// The actual object determines which overridden work() method is executed.

// Limitation: Child-specific methods cannot be accessed directly through a parent reference.
// 2. Child Class Reference
// Developer d = new Developer();


// Use a child class reference when we need to work with a specific child class or access its specialized methods, along with accessible inherited methods.

// Example:
// Developer d = new Developer();

// d.work();       // Overridden method
// d.writeCode();  // Child-specific method


// 3. Difference
// Parent Class Reference	Child Class Reference
// Accesses accessible parent-defined methods.	Accesses accessible parent and child methods.
// Can refer to different subclasses.	Can refer to its own type or its subclasses.
// Promotes loose coupling.	Depends on a more specific type.
// Suitable for common functionality.	Suitable for specialized functionality.

// 4. Important Rules
// The reference type determines which methods can be accessed at compile time.

// The actual object type determines which overridden instance method is executed at runtime.
// 5. Best Practice
// Use the most general reference type that provides the required functionality.

// Use a parent class or interface reference when common functionality is sufficient, and use a child class reference when child-specific functionality is required.