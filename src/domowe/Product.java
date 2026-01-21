package domowe;

import java.time.LocalDate;
import java.util.*;

public class Product {
    public String name;
    public LocalDate expiryData;
    public String country;
    public double price;

    public Product(String name, LocalDate expiryData, String country, double price) {
        this.name = name;
        this.expiryData = expiryData;
        this.country = country;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getExpiryData() {
        return expiryData;
    }

    public void setExpiryData(LocalDate expiryData) {
        this.expiryData = expiryData;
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
        Product product = (Product) o;
        return Double.compare(price, product.price) == 0 && Objects.equals(name, product.name) && Objects.equals(expiryData, product.expiryData) && Objects.equals(country, product.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, expiryData, country, price);
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", expiryData=" + expiryData +
                ", country='" + country + '\'' +
                ", price=" + price +
                '}';
    }

}
