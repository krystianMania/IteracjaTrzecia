package zadania.obiektowosc;

public class Person {

    private final String firstName;

    private final String lastName;

    private final String profession;

    private final int age;

    public Person(String firstName, String lastName, String profession, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.profession = profession;
        this.age = age;
    }

    public void printDetails() {
        System.out.println("First Name: " + firstName + " Last Name: " + lastName + " Profession: " + profession + " Age: " + age);
    }
}
