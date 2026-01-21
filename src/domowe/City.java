package domowe;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class City {
    private LocalDate yearOfCreation;
    private int numberOfPeople;
    private double area;
    private String continent;

    public City(LocalDate yearOfCreation, int numberOfPeople, double area, String continent) {
        this.yearOfCreation = yearOfCreation;
        this.numberOfPeople = numberOfPeople;
        this.area = area;
        this.continent = continent;
    }

    public LocalDate getYearOfCreation() {
        return yearOfCreation;
    }

    public void setYearOfCreation(LocalDate yearOfCreation) {
        this.yearOfCreation = yearOfCreation;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(int numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return numberOfPeople == city.numberOfPeople && Double.compare(area, city.area) == 0 && Objects.equals(yearOfCreation, city.yearOfCreation) && Objects.equals(continent, city.continent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(yearOfCreation, numberOfPeople, area, continent);
    }

    @Override
    public String toString() {
        return "City{" +
                "yearOfCreation=" + yearOfCreation +
                ", numberOfPeople=" + numberOfPeople +
                ", area=" + area +
                ", continent='" + continent + '\'' +
                '}';
    }

}
