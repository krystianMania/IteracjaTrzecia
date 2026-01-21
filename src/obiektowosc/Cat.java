package obiektowosc;

public class Cat extends Animal {
    public double lengthOfClawsInCm;

    public void setLengthOfClawsInCm(double lengthOfClaws) {
        this.lengthOfClawsInCm = lengthOfClaws;
    }

    public double getLengthOfClawsInCm() {
        return lengthOfClawsInCm;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "lengthOfClawsInCm=" + lengthOfClawsInCm +
                '}';
    }
}
