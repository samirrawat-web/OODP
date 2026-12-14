package Week2;

abstract class Q7Shape {
    abstract double area();
}

class Q7Circle extends Q7Shape {
    double radius = 5;

    double area() {
        return 3.14 * radius * radius;
    }
}

class Q7Rectangle extends Q7Shape {
    double length = 10;
    double width = 5;

    double area() {
        return length * width;
    }
}

public class Qn7 {
    public static void main(String[] args) {
        Q7Circle circle1 = new Q7Circle();
        Q7Rectangle rectangle1 = new Q7Rectangle();

        System.out.println("Circle Area: " + circle1.area());
        System.out.println("Rectangle Area: " + rectangle1.area());
    }
}