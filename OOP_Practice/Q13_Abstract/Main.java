package OOP_Practice.Q13_Abstract;

abstract class Shape {
    private String color;

    Shape(String color) {
        this.color = color;
    }

    public abstract double calculateArea();

    public void displayColor() {
        System.out.println("color " + color);
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius, String color) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return  3.14 * radius*radius;
    }
}

class Rectangle extends Shape {
    private double lenght;
    private double width;

    Rectangle(double lenght, double width, String color) {
        super(color);
        this.lenght = lenght;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return lenght * width;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5,"Red"),
                new Rectangle(10, 5,"Blue")
        };

        for (Shape s : shapes) {
            s.displayColor();
            System.out.println(s.calculateArea());
        }
    }
}
