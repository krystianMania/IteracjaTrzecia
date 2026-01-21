package obiektowosc;

public class Dog extends Animal {
    String breed;
    int numberOfOwners;

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setNumberOfOwners(int numberOfOwners) {
        this.numberOfOwners = numberOfOwners;
    }

    public String getBreed() {
        return breed;
    }

    public int getNumberOfOwners() {
        return numberOfOwners;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "breed='" + breed + '\'' +
                ", numberOfOwners=" + numberOfOwners +
                '}';
    }
}
