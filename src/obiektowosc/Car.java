package obiektowosc;

public class Car {
    static int quantity = 0;
    Car(){
        quantity++;
    }
    String brand;
    String model;
    int yearOfProduction;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYearOfProduction(int yearOfProduction) {
        this.yearOfProduction = yearOfProduction;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYearOfProduction() {
        return yearOfProduction;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", yearOfProduction=" + yearOfProduction +
                '}';
    }

    public void showInformationAboutCar(){
        System.out.println("marka: " + brand + " model: " + model + " rok produkcji: " + yearOfProduction);
    }
}
