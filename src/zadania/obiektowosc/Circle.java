package zadania.obiektowosc;

public class Circle {

    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public void calculateArea() {
        System.out.println("Area: " + (Math.PI * Math.pow(radius, 2)));
    }

    public void calculatePerimeter() {
        System.out.println("Perimeter: " + (2 * Math.PI * radius));
    }
}
