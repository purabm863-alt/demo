abstract class Shape {
    abstract double area();
    abstract double perimeter();

    void display() {
        System.out.println("This is a geometric shape.");
    }
}

class Circle extends Shape {
    double radius;
    Circle(double r) { radius = r; }

    double area() { return Math.PI * radius * radius; }
    double perimeter() { return 2 * Math.PI * radius; }
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w) { length = l; width = w; }

    double area() { return length * width; }
    double perimeter() { return 2 * (length + width); }
}

public class Main {
    public static void main(String[] args) {
        Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);

        c.display();
        System.out.println("Circle area: " + c.area());
        System.out.println("Circle perimeter: " + c.perimeter());

        r.display();
        System.out.println("Rectangle area: " + r.area());
        System.out.println("Rectangle perimeter: " + r.perimeter());
    }
}

