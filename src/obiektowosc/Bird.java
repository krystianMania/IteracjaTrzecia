package obiektowosc;

public class Bird extends Animal{
    public String color;
    public double numberOfFlownKilometers;
    public void setColor(String color) {
        this.color = color;
    }

    public void setNumberOfFlownKilometers(double numberOfFlownKilometers) {
        this.numberOfFlownKilometers = numberOfFlownKilometers;
    }

    @Override
    public String toString() {
        return "Bird{" +
                "color='" + color + '\'' +
                ", numberOfFlownKilometers=" + numberOfFlownKilometers +
                '}';
    }
}
