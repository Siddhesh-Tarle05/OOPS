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
