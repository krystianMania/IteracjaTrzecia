package zadania.obiektowosc;

import java.util.*;

public class SecondPerson {
    private String name;
    private int age;

    public SecondPerson(String name, int age) {
        this.name = name;
        this.age = age;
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

    @Override
    public String toString() {
        return "SecondPerson{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    //w skrocie aby nie bylo duplikatow
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SecondPerson person = (SecondPerson) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    //hashCode sluzy temu aby dwa identyczne obiekty zwracaly inna wartosc np czekolda 2.99, czekolda 2.99 pewnie zeby ogarnac jakies bazy potem
    // dokladnie oblicza wartosc adresu obiektu w pamieci
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

//todo

//    public List<SecondPerson> findPeopleWithSameAgeGroup(List<SecondPerson> people, int ageGroup){
//        Map<String, Integer> integerStringMap = new HashMap<>();
////        for (int i = 1; i <= 130; i++){
////            if (i < 13){
////                integerStringMap.put("dzieci", i);
////            }else if (i >= 13 && i<= 19){
////                integerStringMap.put("młodzież", i);
////            }else if (i > 19 && i<= 65){
////                integerStringMap.put("dorosli", i);
////            }else {
////                integerStringMap.put("emeryci", i);
////            }
////        }
//        for (SecondPerson person: people) {
//
//        }
//
//    }

}
