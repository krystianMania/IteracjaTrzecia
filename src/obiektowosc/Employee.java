package obiektowosc;

public class Employee {
    public String firstName;
    public String lastName;
    public String position;
    public double salary;

    Employee(String firstName, String lastName, String position, double salary){
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                '}';
    }
}
