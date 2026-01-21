package serializacja;

import java.io.Serializable;

public class Person implements Serializable {
    private String name;
    private int age;
    private boolean isProgramist;

    public Person(String name, int age, boolean isProgramist) {
        this.name = name;
        this.age = age;
        this.isProgramist = isProgramist;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isProgramist() {
        return isProgramist;
    }

    public void setProgramist(boolean programist) {
        isProgramist = programist;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", isProgramist=" + isProgramist +
                '}';
    }
}