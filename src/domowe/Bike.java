package domowe;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Bike {
    private String brand;
    private String color;
    private LocalDate yearOfProduction;
    private String country;
    private double price;

    public Bike(String mark, String color, LocalDate yearOfProduction, String country, double price) {
        this.brand = mark;
        this.color = color;
        this.yearOfProduction = yearOfProduction;
        this.country = country;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public LocalDate getYearOfProduction() {
        return yearOfProduction;
    }

    public void setYearOfProduction(LocalDate yearOfProduction) {
        this.yearOfProduction = yearOfProduction;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bike bike = (Bike) o;
        return Double.compare(price, bike.price) == 0 && Objects.equals(brand, bike.brand) && Objects.equals(color, bike.color) && Objects.equals(yearOfProduction, bike.yearOfProduction) && Objects.equals(country, bike.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, color, yearOfProduction, country, price);
    }

    @Override
    public String toString() {
        return "Bike{" +
                "brand='" + brand + '\'' +
                ", color='" + color + '\'' +
                ", yearOfProduction=" + yearOfProduction +
                ", country='" + country + '\'' +
                ", price=" + price +
                '}';
    }

}
