package zadania.obiektowosc;

public class Student {
    private final String name;
    private final int age;
    private String grade;

    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void passExam() {
        if (Integer.parseInt(grade) >= 50) {
            setGrade("zdane");
        } else {
            setGrade("niezdane");
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", grade='" + grade + '\'' +
                '}';
    }
}
