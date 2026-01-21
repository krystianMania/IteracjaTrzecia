package listy;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {


        System.out.println("dupa\n");
        System.out.println("dupa\n");
        System.out.println("\tdupa");
        //LISTY

//      RODZAJE
        // ArrayList -> implementacja tablicowa
        //szysba przy get oraz przy podmianie elementow, czyli lepsza do gdy chcemy analizowac co jest na liscie
        List<String> lista1 = new ArrayList<>(); // lista ogolna zapsiuje elemnty jako obiekty
        List<String> strings = new ArrayList<>();
        int x = 1;
        Integer y = 2;
        Map<String, Integer> map = new HashMap<>();
        //List randomList = new ArrayList<>(); !!! pomiedzy <> mozemy dodac typ danych jakie lista ma przechowywac tzw. operator diamentowy
        //List<String> secondRandomList = new ArrayList<>(); !!! 2 krotszy sposob

        // LinkedList -> implementacja wiazana
        //lepsza gdy wiemy ze bedzie ona czesto przez nas edytowana
        List<String> lista2 = new LinkedList<>();

//      DZIALANIE NA LISTACH

        // dodawanie elemntow
        lista1.add("romek");
        lista1.add("kasjo");
        lista1.add("hipcio");
        lista1.add("pietruszka");
        lista1.add("majonez");

        // usuwanie lementow
        lista1.remove("romek"); // usuwa pierwszy taki sam element
        lista1.remove(1); // usuwa drugi element naszej listy (indeksujemy od 0)

        // romziar listy
        //lista1.size(); lepiej od razu w sout
        System.out.println("romziar listy1 to " + lista1.size());
        System.out.println();

        // odczytywanie wybranegoi elementu listy
        System.out.println(lista1.get(0));

        //sprawdzanie czy element wystepuje na liscie
        System.out.println(lista2.contains("hipcio"));

//      RZUTOWANIE OBIEKTU
        //uzywamy gdy chcemy przypisac elemnt z listy ogolnej //polega na podaniu w okraglym nawiasie typu dancyh

        String name = lista1.get(1);
        System.out.println();
        System.out.println(name);
        System.out.println();

//      PRZEGLADNIE ZAWARTOSCI LISTY
        System.out.println();
//        Ten sposob dziala dla list z typami podstawowymi czyli np string, Integer, etc.
        System.out.println(lista1);
//        Jesli mamy liste obiektow (swoich, np Animal) List<Animal> animals = new Arraylist<>(); to nie zadziala wypisywanie w podstawowy sposob i trzeba zrob to np w ten:
        System.out.println(Arrays.toString(lista1.toArray()));
        System.out.println();
        System.out.println();
        Iterator<String> wordsFromList1Iterator = lista1.iterator();


        while (wordsFromList1Iterator.hasNext()) {
            System.out.println(wordsFromList1Iterator.next());
        }

        //List<String> bucketList = new ArrayList<>();

//--------------------------------------------------------------------------------------------------------------------

        //ZADANIA

        //	1) Zadeklaruj ArrayListe intow, dodaj do niej 5 roznych liczb metoda add, wyswietl cala liste petla for each.

        System.out.println("zad1");
        ArrayList<Integer> intList = new ArrayList<>();

        intList.add(23);
        intList.add(-21);
        intList.add(86);
        intList.add(2);
        intList.add(5);

        for (int element : intList) {
            System.out.println(element);
        }

        //	2) Stworz metode ktora zwroci sume liczb z ArrayListy z 1 zadania

        System.out.println("zad2");
        System.out.println("suma elementow listy wynosi: " + getSumOfList(intList));


        //	3) Stworz metode ktora zwroci liste elementow wiekszych od 3

        System.out.println("zad3");
        System.out.println("elemnty listy wieksze niz 3 to: " + getElementFromListWhichAreLargerThan3(intList));


        //	4) Zadeklaruj Liste Stringow, dodaj do niej kolekcje imion Tomek Ania Tomek Krzys Grzes Tomek metoda addAll, nastepnie usun wszystkich Tomkow z tej listy

        System.out.println("zad4");
        List<String> imiona = new ArrayList<>(Arrays.asList("Tomek", "Ania", "krzysiu", "Grzes", "Tomek", "Marta", "Ania"));
        imiona.addAll(List.of("Anna", "kurwa"));

        imiona.removeAll(List.of("Tomek"));

        System.out.println(imiona);
        System.out.println();

        //	5) Napisz metode do zadania 4, ktora zwroci najdluzsze imie

        System.out.println("zad5");
        System.out.println("najdluzsze imie z listy to: " + getLongestName(imiona));
        System.out.println();

        //	6) Napisz metode do zadani 4 ktora sprawdza czy podane imie znajduje sie w kolekcji

        System.out.println("zad6");
        System.out.println(checkIfExists(imiona, "Ania"));
        System.out.println();


        //	7) Zadeklaruj Liste zmiennych typu double, dodaj do listy 5 liczb rzeczywiste i wypisz je w kolejnosci rosnacej

        System.out.println("zad7");
        ArrayList<Double> listWithActualNumbers = new ArrayList<>();

        listWithActualNumbers.add(9.76);
        listWithActualNumbers.add(-18.76);
        listWithActualNumbers.add(2.78);
        listWithActualNumbers.add(94.069);
        listWithActualNumbers.add(4.26);

        Collections.sort(listWithActualNumbers);
//        Collections.sort(listWithActualNumbers, Collections.reverseOrder()); sortowanie malejaco
        System.out.println("lista posortowana rosnaco" + listWithActualNumbers);


        // 😎 Napisz metode ktora uzupelnia losowa iloscia (od 2-8) liczb losowych z przedziaku 1-10,
        // wrzucmy te liczby do nowej listy posortujmy ja odwrotnie i zwracamy ta liste

        System.out.println("zad8");
        System.out.println(getListWithRandomNumbers());
        System.out.println();


        // 9) Napisz metode ktora jako parametr przyjmuje liste intow i zwraca wszystkie liczby parzyste z tej listy

        System.out.println("zad9");
        System.out.println(getListWithEvenNumbers(intList));
        System.out.println();


        // 10) Wyswietl wszystkie imiona męskie które znajduja sie w liscie

        System.out.println("zad10");
        for (String element : imiona) {
            if (!element.endsWith("a")) {
                System.out.println(element);
            }
        }
        System.out.println();

        // 11) Wyswietl ile razy było podane imie podane jako parametr
        System.out.println("zad 11");
        System.out.println(getNumberOfHowManyTimesWordWasUsed(imiona, "Ania"));
        System.out.println();

        // 12) Napisz metode ktora jako parametr przyjmuje Liste Stringow oraz znak. Zwroc
        // liste zawierajaca wszystkie
        // Stringi ktore zawieraja podana znak
        // Lista: Ania Kasia Grzegorz Tomek Magda a znak to a, to lista zwracana powinna
        // zawierac Ania Kasia Magda

        System.out.println("zad12");
        System.out.println(getNamesWhichContainsMark(imiona, 'a'));
        System.out.println();

        // 13) Napisz metode ktora jako parametr przyjmuje 2 Listy Stringow i zwraca liste
        // elementów wspolnych, ktore sa na obu listach

        System.out.println("zad13");
        ArrayList<String> imiona2 = new ArrayList<>();
        imiona2.addAll(Arrays.asList("gryz", "Ania", "krzysiu", "Grzes", "komuna", "konon", "major"));
        System.out.println(getListWithCommonData(imiona, imiona2));
        System.out.println();

        // 14) Napisz metode ktora dla listy intów zwroci roznice pomiedzy jej najwiekszym a
        // najmniejszym elementem

        System.out.println("zad14");
        System.out.println(getDifferenceBetweenMaxAndMinElement(intList));
        System.out.println();

        // 15) Napisz metode ktora przyjmuje liste Stringow i zwraca listę (intow) indeksow
        // wszystkich elementow na liscie, ktore sa takie same jak parametr metody
        // np dla Listy Ania Krzys Ania Piotr Tomek Ania i imienia Ania
        // output: to 0,2,5

        System.out.println("zad15");
        System.out.println(getListWithIndex(imiona, "Ania") + "\n");

        // 16) Napisz metode ktora odwraca kolejnosc liczb w liscie ktora jest podana jako parametr
        // nie mozna uzywac nic z Collections

        System.out.println("zad16");
        System.out.println(getListWhichIsSortedAscending(intList) + "\n");


        // 17) Napisz metode ktora odwraca kolejnosc liczb w liscie ktora jest podana jako parametr
        // metoda ma odwrocic liste, nie ma nic zwracac, nie mozna wykorzystywac innych list/tablic
        // nie mozna uzywac nic z Collections

        System.out.println("zad17");
        System.out.println(Arrays.toString(intList.toArray()));
        reverseOrderOfList(intList);
        System.out.println(Arrays.toString(intList.toArray()));

        // 18) majac liste intow zwróc liste intow tych ktore te ktore koncza sie na cyfre
        // podana jako porametr

        System.out.println("Zad18");
        System.out.println(getListOfNumbersWhichAreEndingWithNumberFromArgument(intList, 3) + "\n");

        // 19) Wyświetl ile razy ktorekolwiek imie zostało powtórzone Np dla imion ania piotr ania tomek krzys tomek ania program
        // powinien wypisac 3, bo byly 3 potworki
        List<String> listZad19 = new ArrayList<>(Arrays.asList("ania", "piotr", "ania", "tomek", "krzys", "tomek", "ania"));

        System.out.println("zad19");
        System.out.println(getNumberOfRepeats(listZad19) + "\n");

        // 20) Wyswietl ile razy we wszystkich imionach była użyta samogłoska

        System.out.println("zad20");
        System.out.println(getListWithsNumbersOfHowManyTimesVowelWasUsed(imiona) + "\n");


        // 21) Napisz metodę która wyswietli unikalne imiona

        System.out.println("zad21");
        System.out.println(Arrays.toString(getSetWithUniqueNames(imiona).toArray()) + "\n");

        // 23) Zwroc liczbe słow ktore sa zlozone z samych whitespaców np spacji

        List<String> listZad23 = new ArrayList<>(Arrays.asList("    ", "robak", " kol arz", " ", "kotwica", "pir at"));
        System.out.println("zad23");
        System.out.println(getNumberOfWordsWhichAllMarksEqualsParameter(listZad23, '\s') + "\n");


        // 24) Napisz metode ktora przyjmuje jako parametr liste Stringow oraz liste intow (tej samej dlugosci obie listy)
        // Metoda ma zwrocic liste Stringow z pirwszej listy ktorych dlugosc odpowiada liczbom na 2 liscie
        // Ania Krzys Tomek Kasia Jan
        // 4 2 5 8 3
        // Ania Tomek Jan

        List<String> listWithNames = new ArrayList<>(Arrays.asList("Ania", "Krzys", "Tomek", "Kasia", "Jan"));
        List<Integer> listWithNumbers = new ArrayList<>(Arrays.asList(4, 2, 5, 8, 3));

        System.out.println("zad24");
        System.out.println(Arrays.toString((getListWithSameLength(listWithNames, listWithNumbers).toArray())) + "\n");

        // 25) napisz metode ktora przyjmuje liste intow i zwraca z niej wszystkie liczby pierwsze

        System.out.println("zad25");
        System.out.println(Arrays.toString(getSetWithPrimeNumbers(intList).toArray()) + "\n");

        // 27) Napisz metode ktora przyjmuje jako parametr liste tablic Stringow i oblicza
        // sume dlugosci wszystkich Stringów

        System.out.println("zad27");
        System.out.println(Arrays.toString(getListWithLengthOfWords(listWithNames).toArray()));


    }

    public static int getSumOfList(List<Integer> arrayList) {
        return Optional.ofNullable(arrayList)
                .orElse(Collections.emptyList())
                .stream()
                .mapToInt(Integer::intValue)
                .filter(Objects::nonNull)
                .sum();
    }

    public static List<Integer> getElementFromListWhichAreLargerThan3(List<Integer> arrayList) {
        return Optional.ofNullable(arrayList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.intValue() > 3)
                .collect(Collectors.toList());
//                new LinkedList<>();
////        tutaj lepiej liste arraylist
//        for (int i = 0; i < arrayList.size(); i++) {
//            if (arrayList.get(i) > 3) {
//                result.add(arrayList.get(i));
//            }
//        }
//        return result;
    }

    public static String getLongestName(List<String> list) {
//        Optional<String> longestName = list.stream()
//                .max(Comparator.comparing(String::length));
//                list.get(0);
//        for (String element : list) {
//            if (longestName.length() < element.length()) {
//                longestName = element;
//            }
//        }
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .max(Comparator.comparing(String::length))
                .orElseThrow(IllegalArgumentException::new);
    }

    public static boolean checkIfExists(List<String> list, String name) {
        //        for (String element : list) {
//            if (element.equalsIgnoreCase(name)) {
//                return true;
//            }
//        }
//        return false;
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .anyMatch(n -> n.equalsIgnoreCase(name));
    }

    public static List<Integer> getListWithRandomNumbers() {
        Random generator1 = new Random();
        int randomNumber = generator1.nextInt(8) + 2;
        List<Integer> listWithRandomNumbers = new LinkedList<>();
        Random generator = new Random();
        for (int i = 0; i < randomNumber; i++) {
            listWithRandomNumbers.add(generator.nextInt(10) + 1);
        }
        listWithRandomNumbers.sort(Collections.reverseOrder());
        return listWithRandomNumbers;
    }

    public static List<Integer> getListWithEvenNumbers(List<Integer> integerList) {
//        List<Integer> listWithEvenNumbers = new LinkedList<>();
//        for (int i = 0; i < integerList.size(); i++) {
//            if (integerList.get(i) % 2 == 0) {
//                listWithEvenNumbers.add(integerList.get(i));
//            }
//        }
//        return listWithEvenNumbers;
        return Optional.ofNullable(integerList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
    }

    public static int getNumberOfHowManyTimesWordWasUsed(List<String> list, String word) {
        long counter = Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.equalsIgnoreCase(word))
                .count();
        //        int counter = 0;
//        for (int i = 0; i < list.size(); i++) {
//            if (list.get(i).equalsIgnoreCase(word)) {
//                counter++;
//            }
//        }
//        return counter;
        return (int) counter;
    }

    public static List<String> getNamesWhichContainsMark(List<String> list, char mark) {
        //                new ArrayList<>();
//        for (String element : list) {
//            if (element.indexOf(mark) != -1) {
//                listWithNames.add(element);
//            }
//        }
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.contains(Character.toString(mark)))
                .collect(Collectors.toList());
    }

    public static List<String> getListWithCommonData(List<String> list1, List<String> list2) {
        //                new HashSet<>();
//        for (String element : list1) {
//            for (String element2 : list2) {
//                if (element.equalsIgnoreCase(element2)) {
//                    uniqueCommonData.add(element);
//                }
//            }
//        }
        return Optional.ofNullable(list1)
                .orElse(Collections.emptyList())
                .stream()
                .map(String::toLowerCase)
                .filter(word -> list2.stream().map(String::toLowerCase).collect(Collectors.toSet()).contains(word))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public static int getDifferenceBetweenMaxAndMinElement(List<Integer> arrayList) {
        int maxElement = Collections.max(arrayList);
        int minElement = Collections.min(arrayList);
        return maxElement - minElement;
    }

    public static List<Integer> getListWithIndex(List<String> list, String name) {
        List<Integer> listWithIndex = new LinkedList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(name)) {
                listWithIndex.add(i);
            }
        }
        return listWithIndex;
    }

    public static List<Integer> getListWhichIsSortedAscending(List<Integer> integerArrayList) {
        //        for (int i = 0; i < integerArrayList.size(); i++) {
//            for (int j = 0; j < integerArrayList.size() - 1; j++) {
//                if (integerArrayList.get(j) > integerArrayList.get(i)) {
//                    int element = integerArrayList.get(j);
//                    integerArrayList.set(j, integerArrayList.get(j + 1));
//                    integerArrayList.set(j + 1, element);
//                }
//            }
//        }
        return Optional.ofNullable(integerArrayList)
                .orElse(Collections.emptyList())
                .stream()
                .sorted(Integer::compareTo)
                .collect(Collectors.toList());
    }

    public static List<Integer> getListOfNumbersWhichAreEndingWithNumberFromArgument(List<Integer> integerArrayList, int number) {
        //                new LinkedList<>();
//        for (int i = 0; i < integerArrayList.size(); i++) {
//            if (integerArrayList.get(i) % 10 == number) {
//                listWithNumbers.add(integerArrayList.get(i));
//            }
//        }
        return Optional.ofNullable(integerArrayList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n % 10 == number)
                .collect(Collectors.toList());
    }

    public static List<Integer> getListWithsNumbersOfHowManyTimesVowelWasUsed(List<String> list) {

        List<Character> vowelsList = new ArrayList<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'y'));
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .map(word -> (int) word.chars().filter(c -> vowelsList.contains((char) c)).count())
                .collect(Collectors.toList());
        //z chatem
//        List<Integer> listWithNumbersOfVowels = new ArrayList<>();
//
//        for (String element : list) {
//            int counter = 0;
//            for (int i = 0; i < element.length(); i++) {
//                if (vowelsList.contains(element.charAt(i))) {
//                    counter++;
//                }
//            }
//            listWithNumbersOfVowels.add(counter);
//        }
//        return listWithNumbersOfVowels;
    }

    //------------------------------------------------------------------------------------------------
//    public static Set<String> getSetWithUniqueNames(List<String> list) {
//        Set<String> setWithUniqueNames = new HashSet<>();
//        for (String element : list) {
//            setWithUniqueNames.add(element);
//        }
//        return setWithUniqueNames;
//    }

    public static Set<String> getSetWithUniqueNames(List<String> list) {
        return new HashSet<>(list);
    }

    public static boolean isPrime(Integer integer) {
        int counter = 0;
        for (int i = 1; i <= integer; i++) {
            if (integer % i == 0) {
                counter++;
            }
        }
        return counter == 2;
    }

    public static Set<Integer> getSetWithPrimeNumbers(List<Integer> integerList) {
        return Optional.ofNullable(integerList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(Main::isPrime)
                .collect(Collectors.toSet());
    }

    public static List<String> getListWithSameLength(List<String> stringList, List<Integer> integerList) {
        List<String> listWithSameLength = new ArrayList<>();
        for (int i = 0; i < stringList.size(); i++) {
            if (stringList.get(i).length() == integerList.get(i)) {
                listWithSameLength.add(stringList.get(i));
            }
        }
        return listWithSameLength;
    }

    public static int getNumberOfWordsWhichAllMarksEqualsParameter(List<String> stringList, Character parameter) {
        int headCounter = (int) Optional.ofNullable(stringList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.chars().allMatch(c -> c == parameter))
                .count();
//                0;
//        for (String element : stringList) {
//            int counter = 0;
//            for (int i = 0; i < element.length(); i++) {
//                if (element.charAt(i) == parameter) {
//                    counter++;
//                }
//                if (counter == element.length()) {
//                    headCounter++;
//                }
//            }
//        }
        return headCounter;
    }

    public static List<Integer> getListWithLengthOfWords(List<String> stringList) {
        List<Integer> integerList = Optional.ofNullable(stringList)
                .orElse(Collections.emptyList())
                .stream()
                .map(n -> n.length())
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
//                new ArrayList<>();
//        for (String element : stringList) {
//            integerList.add(element.length());
//        }
        return integerList;
    }

    public static int getNumberOfRepeats(List<String> stringList) {
        Set<String> setWithUniqueElements = new HashSet<>(stringList);
        return stringList.size() - setWithUniqueElements.size();
    }

    public static List<Integer> reverseOrderOfList(List<Integer> list) {
        Collections.reverse(list);
        return list;
//todo do dokonczenia
    }
}






