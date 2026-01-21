package zadania.obiektowosc;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        //      1.	Stwórz klasę Calculator, która będzie miała metody do wykonania podstawowych działań matematycznych (dodawanie, odejmowanie, mnożenie, dzielenie).
//      Napisz program, który wykorzystuje te metody do obliczenia wyników różnych działań.

        System.out.println("zad1");
        Calculator calculator = new Calculator();
        calculator.addition(2.5, 3);
        calculator.subtraction(4, 5);
        calculator.multiplication(4, 5.5);
        calculator.division(45, 9);
        calculator.division(542, 0);

//      2.	Stwórz klasę Circle reprezentującą okrąg z polem radius. Dodaj metodę calculateArea(),
//      która oblicza pole powierzchni okręgu, oraz metodę calculateCircumference(), która oblicza obwód okręgu.
//      Napisz program, który tworzy okręgi i wykorzystuje te metody do obliczeń.

        System.out.println("\n" + "zad2");
        Circle circle1 = new Circle(5);
        circle1.calculateArea();
        circle1.calculatePerimeter();
        Circle circle2 = new Circle(4.5);
        circle2.calculateArea();
        circle2.calculatePerimeter();

//      3.	Stwórz klasę Person z polami name, age i city. Dodaj metodę printDetails(), która wyświetli szczegóły osoby w formie tekstu.
//      Napisz program, który tworzy obiekty klasy Person i używa tej metody do wyświetlenia ich danych.

        System.out.println("\n" + "zad3");
        Person person1 = new Person("Krystian", "Mania", "student", 20);
//        System.out.println(person1.toString());
        person1.printDetails();

//      4.	Stwórz klasę Rectangle reprezentującą prostokąt z polami width i height.
//      Dodaj metodę calculateArea(), która oblicza pole powierzchni prostokąta, oraz metodę calculatePerimeter(),
//      która oblicza obwód prostokąta. Napisz program, który tworzy prostokąty i wykorzystuje te metody do obliczeń.

        System.out.println("\n" + "zad4");
        Rectangle rectangle = new Rectangle(4.5, 5);
        rectangle.calculateArea();
//        todo przerob voidy na double
        rectangle.calculatePerimeter();

//      5.	Stwórz klasę Student z polami name, age i grade. Dodaj metodę passExam(), która zmienia ocenę studenta na zdany,
//      jeśli jest wyższa lub równa 50, lub na niezdany w przeciwnym przypadku.
//      Napisz program, który tworzy studentów i wykorzystuje tę metodę do zmiany ich ocen.

        System.out.println("\n" + "zad5");
        Student student1 = new Student("krystian", 20, "55");
        Student student2 = new Student("fabrizo", 54, "43");
        student1.passExam();
        student2.passExam();
        System.out.println(student1);
        System.out.println(student2);

//      6.	Stwórz klasę Employee z polami name, salary i department.
//      Dodaj metodę giveRaise(double percent), która zwiększa wynagrodzenie pracownika o określony procent.
//      Napisz program, który tworzy pracowników i wykorzystuje tę metodę do podwyższania ich wynagrodzenia.

        System.out.println("\n" + "zad6");
        Employee employee1 = new Employee("krystian", 2000, "nic nie robienie");
        employee1.giveRaise(20);
        System.out.println(employee1);

//      7.	Stwórz klasę Book reprezentującą książkę z polami title, author i year. Dodaj metodę printInfo(),
//      która wyświetli informacje o książce w formie tekstu. Napisz program, który tworzy książki i używa tej metody do wyświetlenia ich danych.

        System.out.println("\n" + "zad7");
        Book book1 = new Book("Krzyzacy", "Sienkiewicz", 1899);
        book1.showInfo();

//      8.	Stwórz klasę Person z polami name i age.

        System.out.println("\n" + "zad8");
        SecondPerson person = new SecondPerson("Romek", 99);
        SecondPerson person2 = new SecondPerson("Anna", 25);
        SecondPerson person3 = new SecondPerson("Marek", 30);
        SecondPerson person4 = new SecondPerson("Kasia", 22);
        SecondPerson person5 = new SecondPerson("Piotr", 28);
        SecondPerson person6 = new SecondPerson("Zofia", 35);
        SecondPerson person7 = new SecondPerson("Jan", 19);
        SecondPerson person8 = new SecondPerson("Ewa", 27);
        SecondPerson person9 = new SecondPerson("Michal", 32);
        SecondPerson person10 = new SecondPerson("Natalia", 23);
        SecondPerson person11 = new SecondPerson("Tomasz", 26);
        SecondPerson person12 = new SecondPerson("Iwona", 29);
        SecondPerson person13 = new SecondPerson("Adam", 21);
        SecondPerson person14 = new SecondPerson("Magda", 31);
        SecondPerson person15 = new SecondPerson("Kamil", 24);

//	    9.	Napisz metodę filterByNameEndingWithA(List<Person> people), która przyjmuje listę obiektów Person i zwraca nową listę,
//	    zawierającą tylko te osoby, których imiona kończą się na literę “a”.

        System.out.println("\n" + "zad9");
        List<SecondPerson> listWithSecondPersons =
                new ArrayList<>(Arrays.asList(person, person2, person3, person4, person5, person6, person7, person8, person9, person10, person11, person12, person13, person14, person15));
        System.out.println(listWithSecondPersons);


//	    10.	Napisz program, który tworzy listę obiektów Person, a następnie wywołuje metodę filterByNameEndingWithA
//	    i wyświetla wynikową listę osób, których imiona spełniają kryterium kończenia się na literę “a”.

        System.out.println("\n" + "zad10");
        List<SecondPerson> filteredList = getListWithPersonsWhichNamesEndsWithA(listWithSecondPersons);
        System.out.println(filteredList);

//---------------------------------LISTY Z OBIEKTAMI-------------------------------------------------

//        Zadanie 1: Oblicz średnią wieku osób w liście
//
//        Napisz metodę calculateAverageAge(List<Person> people), która oblicza średnią wieku osób z danej listy i ją zwraca.

        System.out.println("\n" + "zad1");
        System.out.println(calculateAverageAge(listWithSecondPersons));

//        Zadanie 2: Znajdź najstarszą osobę w liście
//        Napisz metodę findOldestPerson(List<Person> people), która znajduje i zwraca najstarszą osobę z danej listy.

        System.out.println("\n" + "zad2");
        System.out.println("Oldest person: " + getOldestPerson(listWithSecondPersons).toString());

//        Zadanie 3: Znajdź osoby w określonym przedziale wiekowym
//        Napisz metodę findPeopleInAgeRange(List<Person> people, int minAge, int maxAge), która znajduje i zwraca osoby z danej listy, których wiek mieści się w określonym przedziale.

        System.out.println("\n" + "zad3");
        System.out.println("people in age range: " + findPeopleInAgeRange(listWithSecondPersons, 20, 25).toString());

//        Zadanie 4: Znajdź osobę o określonym imieniu
//        Napisz metodę findPersonByName(List<Person> people, String name), która znajduje i zwraca osobę z danej listy na podstawie podanego imienia.

        System.out.println("\n" + "zad4");
        System.out.println(findPersonByName(listWithSecondPersons, "Iwona").toString());

//        Zadanie 5: Sortuj listę osób według wieku
//        Napisz metodę sortByAge(List<Person> people), która sortuje daną listę osób według wieku.

        System.out.println("\n" + "zad5");
        sortByAge(listWithSecondPersons);

//        Zadanie 6: Wyświetl osoby o wieku powyżej określonego poziomu
//        Napisz metodę displayPeopleAboveAge(List<Person> people, int age), która wyświetli osoby z danej listy, których wiek jest większy lub równy określonemu poziomowi.

        System.out.println("\n" + "zad6");
        System.out.println(displayPeopleAboveAge(listWithSecondPersons, 33).toString());

//        Zadanie 7: Usuń osobę z listy
//        Napisz metodę removePerson(List<Person> people, Person personToRemove), która usunie określoną osobę z danej listy.

        System.out.println("\n" + "zad7");
        removePerson(listWithSecondPersons, person10);

//        Zadanie 8: Znajdź najmłodsza osobę
//        Napisz metodę findYoungestPerson(List<Person> people), która znajduje i zwraca najmłodsza osobę z danej listy.

        System.out.println("\n" + "zad8");
        System.out.println("youngest person: " + findYoungestPerson(listWithSecondPersons));

//        Zadanie 9: Zaktualizuj wiek osoby
//        Napisz metodę updatePersonAge(List<Person> people, String name, int newAge), która zaktualizuje wiek osoby o podanym imieniu w danej liście.

        System.out.println("\n" + "zad9");
        updatePersonAge(listWithSecondPersons, "Adam", 62);
        System.out.println(findPersonByName(listWithSecondPersons, "Adam"));

//        Zadanie 10: Zlicz osoby o określonym wieku
//        Napisz metodę countPeopleWithAge(List<Person> people, int age), która zliczy ilość osób o określonym wieku w danej liście.

        System.out.println("\n" + "zad10");
        System.out.println(countPeopleWithAge(listWithSecondPersons, 62));

//        Zadanie 11: Znajdź osoby z tą samą grupą wiekową
//        Napisz metodę findPeopleWithSameAgeGroup(List<Person> people, int ageGroup), która znajduje osoby w danej liście, które należą
//        do określonej grupy wiekowej (np. dzieci, młodzież, dorośli itp.).

        System.out.println("\n" + "zad11");
        //todo zrobione w 16

//        Zadanie 12: Wyświetl osoby o imionach zaczynających się od określonej litery
//        Napisz metodę displayPeopleWithNamesStartingWithLetter(List<Person> people, char letter), która wyświetli osoby z danej listy, których imiona zaczynają się od określonej litery.

        System.out.println("\n" + "zad12");
        System.out.println(displayPeopleWithNamesStartingWithLetter(listWithSecondPersons, 'j').toString());


//        Zadanie 13: Znajdź osoby o określonym wieku i imieniu
//        Napisz metodę findPeopleByAgeAndName(List<Person> people, int age, String name), która znajduje osoby z danej listy, które mają określony wiek i imię.

        System.out.println("\n" + "zad13");
        System.out.println(findPeopleByAgeAndName(listWithSecondPersons, 62, "Adam").toString());

//        Zadanie 14: Zaktualizuj imię osoby
//        Napisz metodę updatePersonName(List<Person> people, String currentName, String newName), która zaktualizuje imię osoby o określonym obecnym imieniu w danej liście.

        System.out.println("\n" + "zad14");
        updatePersonName(listWithSecondPersons, "Kamil", "Monika");
        System.out.println(findPersonByName(listWithSecondPersons, "Monika").toString());

//        Zadanie 15: Znajdź najmłodsza i najstarsza osobę
//        Napisz metodę findYoungestAndOldestPerson(List<Person> people), która znajduje i zwraca zarówno najmłodsza, jak i najstarsza osobę z danej listy.

        System.out.println("\n" + "zad15");
        System.out.println(findYoungestAndOldestPerson(listWithSecondPersons).toString());

//        Zadanie 16: Zlicz osoby w określonym przedziale wiekowym
//        Napisz metodę countPeopleInAgeRange(List<Person> people, int minAge, int maxAge), która zlicza ilość osób w danej liście, których wiek mieści się w określonym przedziale.

        System.out.println("\n" + "zad16");
        System.out.println(countPeopleInAgeRange(listWithSecondPersons, 25, 35));

//        Zadanie 17: Posortuj listę osób alfabetycznie
//        Napisz metodę sortPeopleAlphabetically(List<Person> people), która sortuje daną listę osób alfabetycznie według ich imion.

        System.out.println("\n" + "zad17");
        sortPeopleAlphabetically(listWithSecondPersons);
        System.out.println(listWithSecondPersons.toString());

//        Zadanie 18: Usuń osoby o określonym wieku
//        Napisz metodę removePeopleByAge(List<Person> people, int age), która usuwa osoby o określonym wieku z danej listy.

        System.out.println("\n" + "zad18");
        removePeopleByAge(listWithSecondPersons, 24);

//        Zadanie 19: Wyświetl osoby w określonym wieku
//        Napisz metodę displayPeopleByAge(List<Person> people, int age), która wyświetla osoby o określonym wieku z danej listy.

        System.out.println("\n" + "zad19");
        System.out.println(displayPeopleByAge(listWithSecondPersons, 25).toString());

//        Zadanie 20: Znajdź osoby, których imiona zawierają określoną frazę
//        Napisz metodę findPeopleByNameContaining(List<Person> people, String searchPhrase), która znajduje osoby z danej listy, których imiona zawierają określoną frazę.

        System.out.println("\n" + "zad20");
        System.out.println(findPeopleByNameContaining(listWithSecondPersons, "an").toString());
    }

    public static List<SecondPerson> getListWithPersonsWhichNamesEndsWithA(List<SecondPerson> secondPersonList) {
        //                new ArrayList<>();
//        for (SecondPerson person : secondPersonList) {
//            if (person.getName().toLowerCase().endsWith("a")) {
//                listWithWoman.add(person);
//            }
//        }
        return Optional.ofNullable(secondPersonList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getName().endsWith("a"))
                .collect(Collectors.toList());
    }

    public static double calculateAverageAge(List<SecondPerson> secondPersonList) {
//        List<Integer> listWithPeopleAges = new ArrayList<>();
//        for (SecondPerson person : secondPersonList) {
//            listWithPeopleAges.add(person.getAge());
//        }
//        double sumOfAges = 0;
//        int numberOfPeople = listWithPeopleAges.size();
//        for (int element : listWithPeopleAges) {
//            sumOfAges += element;
//        }
        return Optional.ofNullable(secondPersonList)
                .orElse(Collections.emptyList())
                .stream()
                .mapToInt(SecondPerson::getAge)
                .filter(Objects::nonNull)
                .average()
                .orElseThrow(IllegalArgumentException::new);
    }

    public static SecondPerson getOldestPerson(List<SecondPerson> secondPersonList) {
//        SecondPerson oldestPerson = secondPersonList.get(0);
//        for (SecondPerson person : secondPersonList) {
//            if (oldestPerson.getAge() < person.getAge()) {
//                oldestPerson = person;
//            }
//        }
        return Optional.ofNullable(secondPersonList)
                .orElse(Collections.emptyList())
                .stream()
                .max(Comparator.comparingInt(SecondPerson::getAge))
                .orElseThrow(IllegalArgumentException::new);

    }

    public static List<SecondPerson> findPeopleInAgeRange(List<SecondPerson> people, int minAge, int maxAge) {
        //                new ArrayList<>();
//        for (SecondPerson person : people) {
//            if (person.getAge() >= minAge && person.getAge() <= maxAge) {
//                peopleInAgeRange.add(person);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getAge() >= minAge && n.getAge() <= maxAge)
                .collect(Collectors.toList());
    }

    public static List<SecondPerson> findPersonByName(List<SecondPerson> people, String name) {
        //                new ArrayList<>();
//        for (SecondPerson person : people) {
//            if (person.getName().equalsIgnoreCase(name)) {
//                personsByName.add(person);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public static void sortByAge(List<SecondPerson> people) {
        people.sort(Comparator.comparingInt(SecondPerson::getAge)); // wyrazenie lambda dla kazdego obiektu klasy SecondPerson z listy people porownuje wiek
        System.out.println(people);
    }

    public static List<SecondPerson> displayPeopleAboveAge(List<SecondPerson> people, int age) {
        //                new ArrayList<>();
//        for (SecondPerson person : people) {
//            if (person.getAge() > age) {
//                peopleAboveAge.add(person);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getAge() > age)
                .collect(Collectors.toList());
    }

    public static void removePerson(List<SecondPerson> people, SecondPerson personToRemove) {
        people.remove(personToRemove);
    }

    public static SecondPerson findYoungestPerson(List<SecondPerson> people) {
//        SecondPerson youngestPerson = people.get(0);
//        for (SecondPerson person : people) {
//            if (youngestPerson.getAge() > person.getAge()) {
//                youngestPerson = person;
//            }
//        }
//        return youngestPerson;
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .min(Comparator.comparing(SecondPerson::getAge))
                .orElseThrow(IllegalArgumentException::new);
    }

    public static void updatePersonAge(List<SecondPerson> people, String name, int newAge) { // spoko gdy iomiona sa unikatowe gorzej jesli sie powtarzaja
        boolean found = people.stream()
                .filter(n -> n.getName().equalsIgnoreCase(name))
                .peek(person -> person.setAge(newAge))
                .findAny()// konczy operacje i sprawdza czy sa nastepne
                .isPresent(); // sprawdza czy osoba zostala znaleziona
//        for (SecondPerson person : people) {
//            if (person.getName().equalsIgnoreCase(name)) {
//                person.setAge(newAge);
//                found = true;
//            }
//        }
        if (!found) {
//            throw new IllegalArgumentException("Nie ma takiej osoby");
            System.out.println("nie ma takiej osoby");
        }
    }

    public static int countPeopleWithAge(List<SecondPerson> people, int age) {
//        int counter = 0;
//        for (SecondPerson person : people) {
//            if (person.getAge() == age) {
//                counter++;
//            }
//        }
        return (int) Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(p -> p.getAge() == age)
                .count();
    }

    public static List<SecondPerson> displayPeopleWithNamesStartingWithLetter(List<SecondPerson> people, char letter) {
//        List<SecondPerson> peopleWithNames = new ArrayList<>();
//        for (SecondPerson person : people) {
//            if (person.getName().toLowerCase().charAt(0) == letter) {
//                peopleWithNames.add(person);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getName().startsWith(String.valueOf(letter)))
                .collect(Collectors.toList());
    }

    public static List<SecondPerson> findPeopleByAgeAndName(List<SecondPerson> people, int age, String name) {
//        List<SecondPerson> personList = new ArrayList<>();
//        for (SecondPerson person : people) {
//            if (person.getName().equalsIgnoreCase(name) && person.getAge() == age) {
//                personList.add(person);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getName().equalsIgnoreCase(name) && n.getAge() == age)
                .collect(Collectors.toList());
    }

    public static List<SecondPerson> updatePersonName(List<SecondPerson> people, String currentName, String newName) {
//        for (SecondPerson person : people) {
//            if (person.getName().equalsIgnoreCase(currentName)) {
//                person.setName(newName);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getName().equalsIgnoreCase(currentName))
                .peek(p -> p.setName(newName))
                .collect(Collectors.toList());
    }

    public static List<SecondPerson> findYoungestAndOldestPerson(List<SecondPerson> people) {
        SecondPerson youngestPerson = Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .min(Comparator.comparingInt(SecondPerson::getAge))
                .orElseThrow(IllegalArgumentException::new);
        SecondPerson oldestPerson = Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .max(Comparator.comparingInt(SecondPerson::getAge))
                .orElseThrow(IllegalArgumentException::new);

//        for (SecondPerson person : people) {
//            if (person.getAge() > oldestPerson.getAge()) {
//                oldestPerson = person;
//            }
//            if (person.getAge() < youngestPerson.getAge()) {
//                youngestPerson = person;
//            }
//        }
        return Arrays.asList(youngestPerson, oldestPerson);
    }

    public static long countPeopleInAgeRange(List<SecondPerson> people, int minAge, int maxAge) {
//        int counter = 0;
//        for (SecondPerson person : people) {
//            if (person.getAge() >= minAge && person.getAge() <= maxAge) {
//                counter++;
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(p -> p.getAge() >= minAge && p.getAge() <= maxAge)
                .count();
    }

    public static void sortPeopleAlphabetically(List<SecondPerson> people) {
        people.sort(Comparator.comparing(SecondPerson::getName));
    }

    public static List<SecondPerson> removePeopleByAge(List<SecondPerson> people, int age) {
//        for (int i = 0; i < people.size(); i++) {
//            if (people.get(i).getAge() == age) {
//                people.remove(people.get(i));
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(p -> p.getAge() != age)
                .collect(Collectors.toList());
    }

    public static List<SecondPerson> displayPeopleByAge(List<SecondPerson> people, int age) {
//        List<SecondPerson> listWithPeopleAtAge = new ArrayList<>();
//        for (SecondPerson person : people) {
//            if (person.getAge() == age) {
//                listWithPeopleAtAge.add(person);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(p -> p.getAge() == age)
                .collect(Collectors.toList());
    }

    public static List<SecondPerson> findPeopleByNameContaining(List<SecondPerson> people, String searchPhrase) {
//        List<SecondPerson> listWithPeopleContainingSearchPhrase = new ArrayList<>();
//        for (SecondPerson person : people) {
//            if (person.getName().contains(searchPhrase)) {
//                listWithPeopleContainingSearchPhrase.add(person);
//            }
//        }
        return Optional.ofNullable(people)
                .orElse(Collections.emptyList())
                .stream()
                .filter(p -> p.getName().contains(searchPhrase))
                .collect(Collectors.toList());
    }
}
