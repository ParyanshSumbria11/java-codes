import java.util.Arrays;
import java.util.Comparator;

abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public abstract double area();
    public abstract double perimeter();

    public int compareArea(Shape other) {
        return Double.compare(this.area(), other.area());
    }

    public int compareArea(double targetArea) {
        return Double.compare(this.area(), targetArea);
    }

    @Override
    public String toString() {
        return String.format("%s | Area: %.2f | Perimeter: %.2f", name, area(), perimeter());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle() {
        super("Circle");
        this.radius = 1.0;
    }

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double side) {
        super("Square/Rectangle");
        this.length = side;
        this.width = side;
    }

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }
}

class Triangle extends Shape {
    private double a, b, c;

    public Triangle(double equilateralSide) {
        super("Equilateral Triangle");
        this.a = equilateralSide;
        this.b = equilateralSide;
        this.c = equilateralSide;
    }

    public Triangle(double a, double b, double c) {
        super("Triangle");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }
}

public class CS3P8 {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Triangle(3.0, 4.0, 5.0),
            new Rectangle(5.0)
        };

        Arrays.sort(shapes, Comparator.comparingDouble(Shape::area).reversed());

        System.out.println("Shapes sorted by area (descending):");
        for (Shape s : shapes) {
            System.out.println(s);
        }

        System.out.println("\nComparing Circle vs Rectangle: " + shapes[0].compareArea(shapes[1]));
        System.out.println("Comparing Circle vs 50.0: " + shapes[0].compareArea(50.0));
    }
}
