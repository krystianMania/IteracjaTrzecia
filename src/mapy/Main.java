package mapy;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        //      MAPY

        // mapy skladaja sie z entry [2 obiekty skladajace sie z(key - value)]
        // np (nr ID, nazwa)

        // KLUCZE I WARTOSCI NIE MOGA SIE DUPLIKOWAC

//      IMPLEMENTACJE MAP

        // HashMap
        // nieposortowane elementy, podobnie jak z listami i zbiorami z hash ich kolejnosc nie jest zwiazana z kolejnoscia ich dodawania
        // moze prezchowywac jednego nulla w kluczu

        // LinkedHashMap
        // posortowana ze wzgledu na koljenosc dodawania
        // moze zawierac jednego nulla w kluczu

        // TreeMap
        // nie pozwala przechowywac nulla w kluczu
        // posortowane ze wzgledu na wielkosc klucza (rosnaco)

//      TWORZENIE MAPY

        Map<Integer, String> sortedAvailableMovies = new TreeMap<>();

//      EDYCJA MAP

        // Dodawanie elemntow
        sortedAvailableMovies.put(1, "Batman");
        sortedAvailableMovies.put(2, "Avatar");
        sortedAvailableMovies.put(3, "Ucieczka z Gory");
        sortedAvailableMovies.put(4, "Miedzygalaktyczna Bitwa z Ogorkami");

        // Podmienie filmu dla identyfikatora numer 4
        sortedAvailableMovies.put(4, "Jurassic Park 2");


        // Usuwanie elementow
        // mozna usuwac przy podaniu samego ID
        sortedAvailableMovies.remove(3);

        //wyswietlanie pojedynczego elementu mapy (podajemy sam klucz)
        System.out.println(sortedAvailableMovies.get(4));

//      WYSWIETLANIE MAPY

        // wyswietlanie foreach
        for (Map.Entry<Integer, String> entry : sortedAvailableMovies.entrySet()) {
            int key = entry.getKey();
            String filName = entry.getValue();
            System.out.println("ID: " + key + " Name of the film: " + filName);
        }
        System.out.println();

        //wyswietlanie przy uzyciu petliu while oraz stworzeniu Iteratora
        // na pocztaku pobieramy entries ktore jest zbiorem
        // pozniej tworzymy iterator tak jak w przypadku zbiorow
        // na koncu wkladamu do petli

        Set<Map.Entry<Integer, String>> entries = sortedAvailableMovies.entrySet();
        Iterator<Map.Entry<Integer, String>> moviesIterator = entries.iterator();

        while (moviesIterator.hasNext()) {
            System.out.println(moviesIterator.next());
        }


//------------------------------------------------------------------------------------------------------------------------
//  ZADANIA
        //1 Stwórz HashMapę, w której kluczami będą imiona (String), a wartościami będą wieki (Integer) osób. Dodaj do niej kilka par imię-wiek.

        HashMap<String, Integer> nameAgeMap = new HashMap<>();

        nameAgeMap.put("krystian", 17);
        nameAgeMap.put("patryk", 1);
        nameAgeMap.put("tigerBonzo", 3);
        nameAgeMap.put("roman", 2);
        nameAgeMap.put("grzegorz", 666);

        //2 Stwórz metodę, która jako parametr przyjmuje listę Stringów i zwraca mapę, gdzie kluczem jest unikalne imię,
        // a wartością jest liczba wystąpień tego imienia w liście.


        System.out.println("\n" + "zad2");
        ArrayList<String> nameList = new ArrayList<>(Arrays.asList("pablo", "pablo", "romek", "krystian", "patryk", "wojtek", "filip", "konstacnja", "ania", "agnieszka", "ala", "patryk"));

        System.out.println(List.of(getMapWithUniqueNames(nameList)));


        //3 Napisz funkcję, która jako parametr przyjmuje listę liczb całkowitych i zwraca mapę, gdzie kluczem jest liczba,
        // a wartością jest lista indeksów, pod którymi ta liczba występuje w oryginalnej liście.

        System.out.println("\n" + "zad3");

        List<Integer> liczby = new ArrayList<>(Arrays.asList(21, 32, 43, 64, 9, 87, 54, 5));

        Set<Map.Entry<Integer, Integer>> entrySet = getMapWhichValuesAreNumbersFromList(liczby).entrySet();

        for (Map.Entry<Integer, Integer> entry : entrySet) {
            System.out.println("klucz: " + entry.getKey() + " wartosc: " + entry.getValue());
        }
        System.out.println("\n" + getMapWhichValuesAreNumbersFromList(liczby));


        //4 Stwórz funkcję, która jako parametr przyjmuje listę Stringów i zwraca mapę, gdzie kluczem
        // jest pierwsza litera każdego imienia (jako String), a wartością jest lista imion rozpoczynających się tą literą.

        System.out.println("\n" + "zad4");
        Set<Map.Entry<Character, List<String>>> entries1 = getMapWithNamesWhichStartsWithMark(nameList).entrySet();
        for (Map.Entry<Character, List<String>> entry : entries1) {
            System.out.println("klucz: " + entry.getKey() + " wartosc: " + entry.getValue().toString());
        }
        // todo do poprawki zad 4 dodaje tylko jedno imie do litery

        //5 Napisz metodę, która jako parametr przyjmuje mapę z wartościami numerycznymi i zwraca nową mapę, gdzie kluczem
        // jest liczba z pierwotnej mapy, a wartością jest jej pierwiastek kwadratowy zaokrąglony do dwóch miejsc po przecinku.

        // todo jak zaokroglic do 2 miejsc po przecinku za pomoca funkcji round
        System.out.println("\n" + "zad5");
        Map<Integer, Integer> liczby2 = new HashMap<>();
        liczby2.put(1, 1);
        liczby2.put(2, 16);
        liczby2.put(3, 36);
        liczby2.put(4, 64);
        liczby2.put(5, 36);
        liczby2.put(6, 256);

        System.out.println(liczby2 + "\n");
        System.out.println(Arrays.toString(getMapWithSquareRoot(liczby2).entrySet().toArray()) + "\n");

        //6 Stwórz funkcję, która jako parametr przyjmuje listę liczb całkowitych i zwraca mapę, gdzie kluczem jest liczba,
        // a wartością jest informacja, czy liczba jest liczbą pierwszą.

        System.out.println("zad6");
        System.out.println(Arrays.toString(getMapWhichCheckIfNumbersArePrime(liczby).entrySet().toArray()) + "\n");


        //7 Napisz metodę, która jako parametr przyjmuje listę Stringów reprezentujących nazwy kolorów (np. "czerwony", "zielony", "niebieski")
        // i zwraca mapę, gdzie kluczem jest kolor, a wartością jest liczba jego wystąpień.

        System.out.println("Zad7");
        List<String> colors = new ArrayList<>(Arrays.asList("czerwony", "zielony", "niebieski", "zielony", "Niebieski", "niebieski"));

        System.out.println(Arrays.toString(getMapWithCalculatedNumberOfAppearances(colors).entrySet().toArray()) + "\n");

        //todo jak utzworz set ktory usunie powtorzenie niebieksiego

        //8 Napisz metodę, która jako parametr przyjmuje listę Stringów i zwraca mapę, gdzie kluczem jest imię, a wartością
        // jest zbiór liter występujących w danym imieniu (bez powtórzeń).

        System.out.println("zad8");
        System.out.println(Arrays.toString(getMapWithMarksOfParameter(nameList).entrySet().toArray()) + "\n");


        //9 Stwórz funkcję, która jako parametr przyjmuje mapę z wartościami liczbowymi i zwraca listę wartości,
        // które są liczbami pierwszymi.

        System.out.println("zad9");
        Map<String, Integer> mapOfRooms = new HashMap<>();
        mapOfRooms.put("pokoj1", 1);
        mapOfRooms.put("pokoj2", 2);
        mapOfRooms.put("pokoj3", 5);
        mapOfRooms.put("pokoj43", 49);
        //mapOfRooms.putAll(Arrays.asList()); jak dodawac kilka entries za pomoca putAll
        System.out.println(Arrays.toString(getListWithPrimeNumbersFromMap(mapOfRooms).toArray()) + "\n");


        //10 Napisz metodę, która jako parametr przyjmuje mapę zawierającą imiona jako klucze i wiek jako wartości,
        // a następnie zwraca nową mapę, gdzie kluczem jest imię osoby, a wartością jest jej wiek podniesiony do kwadratu.

        System.out.println("zad10");
        Map<String, Integer> wiek = new HashMap<>();
        wiek.put("Jan", 20);
        wiek.put("Anna", 30);
        wiek.put("Kasia", 40);
        wiek.put("Piotr", 50);
        wiek.put("Marek", 60);
        wiek.put("Krzysztof", 70);
        wiek.put("Tomek", 80);
        wiek.put("Kamil", 90);
        wiek.put("Kuba", 100);
        wiek.put("Ola", 110);

        System.out.println(Arrays.toString(getMapWithAgeToThePower(wiek).entrySet().toArray()) + "\n");

        //11 Napisz metoda która dodaje słowa do mapy. Kluczem maja byc kolejen liczby
        // naturalne zaczynajac od 0.

        System.out.println("zad11");

        System.out.println(addValueToMap(Arrays.asList("romek", "owca", "de bruyne", "ronaldo", "messi")) + "\n");


        //12 Napisz metode ktora pozwala dodawac do mapy kolejne wyrazy. Na koncu ma
        // wyswietlic ile razy jaki s byl dodany

        System.out.println("zad12");
        Map<Integer, String> map2 = new HashMap<>();
        map2.put(0, "Jan");
        map2.put(1, "Anna");
        map2.put(2, "Kasia");
        map2.put(3, "Piotr");
        map2.put(4, "Marek");
        map2.put(5, "Krzysztof");
        map2.put(6, "Tomek");
        map2.put(7, "Kamil");
        map2.put(8, "Kuba");
        map2.put(9, "Ola");
        System.out.println(Arrays.toString(counterOfAddedWords(map2, Arrays.asList("dupa", "pies", "garnek")).entrySet().toArray()) + "\n");

        //todo zrobione ale zostawiam jako odnosinik


        //13 Napisz program, ktory losuje liczby w duzym lotku bez powtorzen, zakres liczb 1-45

        System.out.println("zad13");
        System.out.println(Arrays.toString(lotto().entrySet().toArray()) + "\n");


        //14 napisz metode ktora przyjmuje Mape<Integer, String>, zamien wartosci ktorych
        // klucze sa parzystych wartosci na słowo "parzyste"

        System.out.println("zad14");
        changeValuesWhenKeyIsEven(map2);
        System.out.println(Arrays.toString(map2.entrySet().toArray()) + "\n");


        //15 Napisz program, ktory symuluje dzialanie slownika
        // polsko-angielskiego. Przykładowy program: Podaj slowko po Polsku: mama Slowko
        // po Angielsku to mother. Program dziala dopoki uzytkownik nie zrezygnuje (cancel)

        System.out.println("zad15");
        //translateWord();


        //W systemie przechowujemy nazwe klasy (szkolnej, np 1a, 2b) oraz listę osób
        // (same nazwiska jako Stringi) które uczeszczaja do klasy.

        List<String> klasa1a = List.of("Kowalski", "Nowak", "Wisniewski", "Wojcik", "Kowalczyk", "Kaminski", "Lewandowski", "Zielinski", "Szymanski", "Wozniak", "Dabrowski", "Kozlowski", "Jankowski", "Mazur", "Wojciechowski", "Kwiatkowski", "Krawczyk", "Piotrowski", "Grabowski", "Nowakowski");


        List<String> klasa1b = List.of("Pawlak", "Michalski", "Adamczyk", "Nowicki", "Dudek", "Zajac", "Wieczorek", "Jablonski", "Krol", "Majewski", "Olszewski", "Jaworski", "Wrobel", "Maliniak", "Pawlak", "Witkowski", "Walczak", "Stepien", "Gorski", "Rutkowski");

        List<String> klasa1c = List.of("Michalak", "Sikora", "Nowicka", "Kaczmarek", "Zalewski", "Wojcik", "Swiderski", "Borkowski", "Czarnecki", "Szymczak", "Jakubowski", "Piekarski", "Tomczak", "Wroblewski", "Marciniak", "Zawadzki", "Kubiak", "Szewczyk", "Brzezinski", "Bartoszewska");

        // 17) Napisz metode ktora zwraca liste osob o najdluzszych nazwiskach z kazdej klasy

        System.out.println("\n" + "zad16");
        System.out.println(Arrays.toString(getMapWithLongestLastNamesInEachClass(klasa1a, klasa1b, klasa1c).entrySet().toArray()) + "\n");


        // 18) Napisz metode która zwraca osobe o najdluzszym nazwisku ze wzystkich klas
        System.out.println("zad17");
        System.out.println(getLongestLastNameFromClasses(klasa1a, klasa1b, klasa1c));


    }

    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static Map<String, Integer> getMapWithUniqueNames(List<String> arrayList) {
        Map<String, Integer> mapWithNamesAndNumberOfAppearance = new HashMap<>();
        Set<String> setWithUniqueNames = new HashSet<>(arrayList);
        for (String element : setWithUniqueNames) {
            int counter = Collections.frequency(arrayList, element);
            mapWithNamesAndNumberOfAppearance.put(element, counter);
        }
        return mapWithNamesAndNumberOfAppearance;
    }

    public static Map<Integer, Integer> getMapWhichValuesAreNumbersFromList(List<Integer> list) {
        Map<Integer, Integer> integerMap = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            integerMap.put(i + 1, list.get(i));
        }
        return integerMap;
    }

    public static Map<Character, List<String>> getMapWithNamesWhichStartsWithMark(List<String> list) {
        Map<Character, List<String>> characterListMap = new HashMap<>();
        for (String element : list) {
            char firstMark = element.charAt(0);
            List<String> listWithNames = characterListMap.get(firstMark);
            if (listWithNames == null) {
                listWithNames = new ArrayList<>();
            }
            listWithNames.add(element);
            characterListMap.put(firstMark, listWithNames);
        }
        return characterListMap;
    }

    public static Map<Integer, Double> getMapWithSquareRoot(Map<Integer, Integer> map) {
//        Map<Integer, Double> mapWithRoots = new HashMap<>();
//        Collection<Integer> valuesFromMap = map.values();
//        for (Integer element : valuesFromMap) {
//            mapWithRoots.put(element, (double) Math.round(Math.sqrt((double) element)));
//        }
        return Optional.ofNullable(map)
                .orElse(Collections.emptyMap())
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,   // jak tutaj zcheckowac czy nie jest pusty???
                        entry -> Math.sqrt(entry.getValue())
                ));
    }


    public static Map<Integer, String> getMapWhichCheckIfNumbersArePrime(List<Integer> list) {
        Map<Integer, String> mapWithCheckedNumbers = new HashMap<>();
        String prime = " prime number";
        String notPrime = " not prime number";
        //        for (int element : list) {
//            int counter = 0;
//            for (int i = 1; i <= element; i++) {
//                if (element % i == 0) {
//                    counter++;
//                }
//            }
//            if (counter == 2) {
//                mapWithCheckedNumbers.put(element, prime);
//            } else {
//                mapWithCheckedNumbers.put(element, notPrime);
//            }
//        }
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(n -> n, n -> isPrime(n) ? prime : notPrime)); // ? w skrocie konstrukcja warunkowa if
    }

    public static Map<String, Integer> getMapWithCalculatedNumberOfAppearances(List<String> list) {
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(String::toLowerCase, s -> 1, Integer::sum)); //1 to wartosc poczatkowa
        //        Map<String, Integer> mapWithNumbersOfAppearances = new HashMap<>();
//        Set<String> uniqueColors = new HashSet<>(list);
//        for (String element : uniqueColors) {
//            int counterOfAppearance = 0;
//            for (String element1 : list) {
//                if (element1.equalsIgnoreCase(element)) {
//                    counterOfAppearance++;
//                }
//            }
//            mapWithNumbersOfAppearances.put(element, counterOfAppearance);
//        }
//        return mapWithNumbersOfAppearances;
    }

    public static Map<String, Set<Character>> getMapWithMarksOfParameter(List<String> list) {
//        Map<String, Set<Character>> mapWithMarksOfParameter = new HashMap<>();
//        for (String element : list) {
//            Set<Character> setWithMarks = new HashSet<>();
//            for (int i = 0; i < element.length(); i++) {
//                setWithMarks.add(element.charAt(i));
//            }
//            mapWithMarksOfParameter.put(element, setWithMarks);
//        }
//        return mapWithMarksOfParameter;
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(n -> n, s -> s.chars().mapToObj(c -> (char) c).filter(Objects::nonNull).collect(Collectors.toSet()))); // scgars tworzymy intstream dlaetgo musimy jeszcze raz zmapowac
    }

    public static List<Integer> getListWithPrimeNumbersFromMap(Map<String, Integer> mapWithIntegerValues) {
//        Collection<Integer> primeNumbers = mapWithIntegerValues.values();
        //        for (int element : primeNumbers) {
//            int counter = 0;
//            for (int i = 1; i <= element; i++) {
//                if (element % i == 0) {
//                    counter++;
//                }
//            }
//            if (counter == 2) {
//                listWithPrimeNumbers.add(element);
//            }
//        }

        return Optional.ofNullable(mapWithIntegerValues)
                .orElse(Collections.emptyMap())
                .values()
                .stream()
                .filter(n -> isPrime(n))
                .collect(Collectors.toList());
    }

    public static Map<String, Integer> getMapWithAgeToThePower(Map<String, Integer> map) {
//        Map<String, Integer> mapWithChangedAge = new HashMap<>();
//        for (Map.Entry<String, Integer> entry : map.entrySet()) {
//            String name = entry.getKey();
//            Integer age = entry.getValue();
//            int changedAge = (int) Math.pow((double) age, 2);
//            mapWithChangedAge.put(name, changedAge);
//        }
        return Optional.ofNullable(map)
                .orElse(Collections.emptyMap())
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (int) Math.pow(entry.getValue(), 2)
                ));
    }

    public static Map<Integer, String> addValueToMap(List<String> words) {
//        Map<Integer, String> newMap = new HashMap<>();
//        int index = 0;
//        for (String word : words) {
//            newMap.put(index++, word);
//        }
        return IntStream.range(0, words.size())
                .boxed() //przeksztalcenie danych strumienia z typu prymitywnego na obiektowy
                .collect(Collectors.toMap(
                        index -> index,
                        words::get
                ));
    }

    public static Map<String, Integer> counterOfAddedWords(Map<Integer, String> mapWeWantToAddData, List<String> words) {
        int lengthOfMap = mapWeWantToAddData.size();
//        int lengthOfWords = words.size();
//        int index = 0;
        //        for (int i = lengthOfMap; i < lengthOfWords + lengthOfMap; i++) {
//            mapWeWantToAddData.put(i, words.get(index));
//            index++;
//        }
//
//        for (String element : words) {
//            int counter = 0;
//            if (words.contains(element)) {
//                counter++;
//            }
//            mapWithCountedWords.put(element, counter);
//        }
        return IntStream.range(0, words.size())
                .boxed()
                .collect(Collectors.toMap(
                        index -> mapWeWantToAddData.computeIfAbsent(lengthOfMap + index, i -> words.get(index)),
                        index -> 1,
                        Integer::sum
                ));
    }

    public static Map<Integer, Integer> lotto() {
        Map<Integer, Integer> lottoMap = new LinkedHashMap<>();
        Set<Integer> uniqueNumbers = new HashSet<>();
        Random random = new Random();
        while (uniqueNumbers.size() < 45 && lottoMap.size() < 45) {
            int randomNumber = random.nextInt(1, 46);
            uniqueNumbers.add(randomNumber);
            lottoMap.put(lottoMap.size() + 1, randomNumber);

        }
        return lottoMap;
    }

    public static Map<Integer, String> changeValuesWhenKeyIsEven(Map<Integer, String> integerStringMap) {
//        for (int i = 1; i <= integerStringMap.size(); i++) {
//            if (i % 2 == 0) {
//                integerStringMap.put(i, "parzysta");
//            }
//        }
        return Optional.ofNullable(integerStringMap)
                .orElse(Collections.emptyMap())
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        v -> v.getKey() % 2 == 0 ? "paryszta" : v.getValue()
                ));
    }

    public static void translateWord() {
        Map<String, String> dictionary = new HashMap<>();
        dictionary.put("mama", "mother");
        dictionary.put("tata", "father");
        dictionary.put("syn", "son");
        dictionary.put("córka", "daughter");
        dictionary.put("dziadek", "grandfather");
        dictionary.put("babcia", "grandmother");
        dictionary.put("brat", "brother");
        dictionary.put("siostra", "sister");
        dictionary.put("wujek", "uncle");
        dictionary.put("ciocia", "aunt");
        dictionary.put("aaa", "szukanego slowa nie ma w bazie");
        Collection<String> keys = dictionary.keySet();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("podaj slowo");
            String wordToTranslate = scanner.nextLine();
            if (keys.contains(wordToTranslate)) {
                System.out.println(dictionary.get(wordToTranslate));
            } else if (wordToTranslate.equalsIgnoreCase("cancel")) {
                break;
            } else {
                System.out.println(dictionary.get("aaa"));
            }
        }
    }

    public static Map<String, String> getMapWithLongestLastNamesInEachClass(List<String> class1, List<String> class2, List<String> class3) {
        Map<String, String> mapWithLongestLastNames = new HashMap<>();
        String longestLastNameInClass1 = Optional.ofNullable(class1)
                .orElse(Collections.emptyList())
                .stream()
                .max((s1, s2) -> Integer.compare(s1.length(), s2.length()))
                .orElse(null);
        String longestLastNameInClass2 = Optional.ofNullable(class2)
                .orElse(Collections.emptyList())
                .stream()
                .max((s1, s2) -> Integer.compare(s1.length(), s2.length()))
                .orElse(null);
        String longestLastNameInClass3 = Optional.ofNullable(class3)
                .orElse(Collections.emptyList())
                .stream()
                .max((s1, s2) -> Integer.compare(s1.length(), s2.length()))
                .orElse(null);
//        for (String element : class1) {
//            if (element.length() > longestLastNameInClass1.length()) {
//                longestLastNameInClass1 = element;
//            }
//        }
//        for (String element : class2) {
//            if (element.length() > longestLastNameInClass2.length()) {
//                longestLastNameInClass2 = element;
//            }
//        }
//        for (String element : class3) {
//            if (element.length() > longestLastNameInClass3.length()) {
//                longestLastNameInClass3 = element;
//            }
//        }
        mapWithLongestLastNames.put("class1", longestLastNameInClass1);
        mapWithLongestLastNames.put("class2", longestLastNameInClass2);
        mapWithLongestLastNames.put("class3", longestLastNameInClass3);
        return mapWithLongestLastNames;
    }

    public static String getLongestLastNameFromClasses(List<String> class1, List<String> class2, List<String> class3) {
        Stream<String> headStream = Stream.concat(Stream.concat(class1.stream(), class2.stream()), class3.stream());
        //        String longestLastNameInClass1 = class1.get(0);
//        String longestLastNameInClass2 = class2.get(0);
//        String longestLastNameInClass3 = class3.get(0);
//        for (String element : class1) {
//            if (element.length() > longestLastNameInClass1.length()) {
//                longestLastNameInClass1 = element;
//            }
//        }
//        for (String element : class2) {
//            if (element.length() > longestLastNameInClass2.length()) {
//                longestLastNameInClass2 = element;
//            }
//        }
//        for (String element : class3) {
//            if (element.length() > longestLastNameInClass3.length()) {
//                longestLastNameInClass3 = element;
//            }
//        }
//        if (longestLastNameInClass1.length() > longestLastNameInClass2.length() && longestLastNameInClass1.length() > longestLastNameInClass3.length()) {
//            longestLastName = longestLastNameInClass1;
//        } else if (longestLastNameInClass2.length() > longestLastNameInClass1.length() && longestLastNameInClass2.length() > longestLastNameInClass3.length()) {
//            longestLastName = longestLastNameInClass2;
//        } else {
//            longestLastName = longestLastNameInClass3;
//        }
        return headStream
                .max((s1, s2) -> Integer.compare(s1.length(), s2.length()))
                .orElse(null);
    }
}