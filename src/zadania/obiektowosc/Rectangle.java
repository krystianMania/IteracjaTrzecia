package zadania.obiektowosc;

public class Rectangle {
    private final double width;
    private final double length;

    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    public void calculateArea() {
        System.out.println("Area: " + (width * length));
    }

    public void calculatePerimeter() {
        System.out.println("Perimeter: " + (2 * width + 2 * length));
    }

}
