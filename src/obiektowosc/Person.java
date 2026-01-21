package obiektowosc;

public class Person {
    static int quantity = 0;
    Person(){
        quantity++;
    }
    String firstName;
    String lastName;
    int age;

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static int getQuantity() {
        return quantity;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public void introduceYourself(){
        System.out.println(" imie: " + firstName + " nazwisko: " + lastName + " wiek: " + age);
    }
}
