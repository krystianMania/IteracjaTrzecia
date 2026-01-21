package obiektowosc;

public class Shape {
    String name;


    public void setName(String name) {
        this.name = name;
    }

    public double calculateArea(double radius) {
        return Math.PI * Math.pow(radius, 2);
    }

    public double calculateArea(double length, double width) {
        return length * width;
    }
}
