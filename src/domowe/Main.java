package domowe;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

//        ZADANIE DOMOWE

//        - stworz dwie listy imion, stworz metode ktora zwroci wspolne imiona

        List<String> nameList1 = new ArrayList<>();
        nameList1.add("Anna");
        nameList1.add("Bartek");
        nameList1.add("Cezary");
        nameList1.add("Dorota");
        nameList1.add("Ewa");
        nameList1.add("Filip");
        nameList1.add("Gosia");
        nameList1.add("Hubert");
        nameList1.add("Iza");
        nameList1.add("Jan");

        List<String> namelist2 = new ArrayList<>();
        namelist2.add("Karolina");
        namelist2.add("Łukasz");
        namelist2.add("Monika");
        namelist2.add("Norbert");
        namelist2.add("Ola");
        namelist2.add("Piotr");
        namelist2.add("Ewa");
        namelist2.add("Renata");
        namelist2.add("Sebastian");
        namelist2.add("Teresa");

        System.out.println("wspolne imiona: " + Arrays.toString(getSameNames(nameList1, namelist2).toArray()) + "\n");

//        - stworz liste liczb, napisz fragment kodu ktory usunie wszystkie liczby parzyste z listy

        List<Integer> listWithNumbers = new ArrayList<>(Arrays.asList(2, 865, 97, 54, 324, 12, 79, 653));
        System.out.println(Arrays.toString(listWithNumbers.toArray()));
        removeEvenNumbers(listWithNumbers);
        System.out.println(Arrays.toString(listWithNumbers.toArray()) + "\n");

//        - stworz klasie Osoba (imie, miasto, wiek)

        Osoba osoba1 = new Osoba("Anna", "Warszawa", 25);
        Osoba osoba2 = new Osoba("Jan", "Kraków", 30);
        Osoba osoba3 = new Osoba("Ewa", "Gdańsk", 2);
        Osoba osoba4 = new Osoba("Piotr", "Wrocław", 75);
        Osoba osoba5 = new Osoba("Katarzyna", "Poznań", 28);
        Osoba osoba6 = new Osoba("Marek", "Katowice", 10);
        Osoba osoba7 = new Osoba("Alicja", "Łódź", 26);
        Osoba osoba8 = new Osoba("Bartek", "Szczecin", 12);
        Osoba osoba9 = new Osoba("Karolina", "Olsztyn", 59);
        Osoba osoba10 = new Osoba("Grzegorz", "Bydgoszcz", 33);

//        - stworz liste osob, znajdz najstarsza i najmlodsza osobe

        List<Osoba> listWithPersons = new ArrayList<>(Arrays.asList(osoba1, osoba2, osoba3, osoba4, osoba5, osoba6, osoba7, osoba8, osoba9, osoba10));

        System.out.println("najstarsza i najmlodsza osoba: " + Arrays.toString(getOldestAndYoungestPerson(listWithPersons).toArray()) + "\n");

//        - usun wszystkie osoby mlodsze niz 18 lat

        removeUnderagePeople(listWithPersons);
        System.out.println(Arrays.toString(listWithPersons.toArray()) + "\n");

//        Stworz liste Produktow (nazwa, data przydanosci do spozycia, kraj, cena)

        Product product1 = new Product("Chocolate", LocalDate.of(2023, 12, 25), "Nigeria", 4.5);
        Product product2 = new Product("Coffee", LocalDate.of(2023, 11, 30), "Brazil", 8.99);
        Product product3 = new Product("Tea", LocalDate.of(2023, 10, 15), "India", 3.75);
        Product product4 = new Product("Cereal", LocalDate.of(2023, 9, 1), "USA", 2.99);
        Product product5 = new Product("Milk", LocalDate.of(2023, 8, 10), "Germany", 1.5);
        Product product6 = new Product("Bread", LocalDate.of(2023, 7, 5), "France", 2.0);
        Product product7 = new Product("Apples", LocalDate.of(2023, 6, 20), "Poland", 3.0);
        Product product8 = new Product("Chicken", LocalDate.of(2023, 5, 15), "USA", 6.99);
        Product product9 = new Product("Tomatoes", LocalDate.of(2023, 4, 8), "Spain", 2.49);
        Product product10 = new Product("Butter", LocalDate.of(2033, 3, 1), "Ireland", 4.0);
        Product product11 = new Product("Pasta", LocalDate.of(2023, 2, 12), "Italy", 1.99);
        Product product12 = new Product("Orange Juice", LocalDate.of(2023, 1, 3), "Brazil", 3.25);
        Product product13 = new Product("Eggs", LocalDate.of(2022, 12, 20), "USA", 2.0);
        Product product14 = new Product("Cheese", LocalDate.of(2022, 11, 15), "RPA", 5.5);
        Product product15 = new Product("Salmon", LocalDate.of(2025, 10, 10), "Norway", 12.99);

//        - stworz liste produktow a nastepnie

        List<Product> listOfProducts = new ArrayList<>(Arrays.asList(product1, product2, product3, product3, product4, product5, product6, product7, product8, product9, product10, product11, product12, product13, product14, product15));

//        - wypisz ile jes przeterminowanych produktow

        System.out.println("Liczba przeterminowanych produktow: " + getNumberOfProductWhichExpired(listOfProducts) + "\n");

//        - wypisz sume cen produktow z polski

        System.out.println("Suma cen produtkow z Polski: " + getSumOfPriceOfProductWhichAreFromPoland(listOfProducts) + "\n");

//        - usun wszystkie produkty przeterminowane

        removeProductsWhichAreExpired(listOfProducts);
        System.out.println("dlugosc listy po update (przeterminowane): " + listOfProducts.size() + "\n");

//        - usun wszystkie produkty z RPA

        removeProductsFromRPA(listOfProducts);
        System.out.println("dlugosc listy po update (bez RPA): " + listOfProducts.size() + "\n");

//        - stworz metode ktora jako argument pobiera dwie tablice liczb a jako wynik zwraca tablice ktora bedzie zawierac elementy wspolne dla obu tablic.

        int[] intTab1 = {24, 43, 754, 12, 21, 98, 5};
        int[] intTab2 = {45, 765, 24, 89, 5, 7, 4};

        System.out.println("nowa tablica: ");
        System.out.println(Arrays.toString(getCommonDataFromTables(intTab1, intTab2)));
//        for (int element : getCommonDataFromTables(intTab1, intTab2)) {
//            System.out.println(element + " ");
//        }

//        - stworz klase pracownik (imie. nazwisko. firma) stworz metode co pobiera dwie tablice pracownikow.
//        a jako wynik zwrqca tablice firm wapolnych dla obu list pracownikow

        Pracownik pracownik1 = new Pracownik("Krystian", "Mania", "tesco");
        Pracownik pracownik2 = new Pracownik("Anna", "Kowalska", "google");
        Pracownik pracownik3 = new Pracownik("Piotr", "Nowak", "microsoft");
        Pracownik pracownik4 = new Pracownik("Magdalena", "Wisniewska", "apple");
        Pracownik pracownik5 = new Pracownik("Tomasz", "Kowalczyk", "amazon");
        Pracownik pracownik6 = new Pracownik("Karolina", "Kaminska", "facebook");
        Pracownik pracownik7 = new Pracownik("Marcin", "Lewandowski", "samsung");
        Pracownik pracownik8 = new Pracownik("Joanna", "Dabrowska", "sony");
        Pracownik pracownik9 = new Pracownik("Adam", "Zielinski", "ibm");
        Pracownik pracownik10 = new Pracownik("Alicja", "Szymanska", "oracle");
        Pracownik pracownik11 = new Pracownik("Mateusz", "Kowalski", "tesco");
        Pracownik pracownik12 = new Pracownik("Natalia", "Nowak", "google");
        Pracownik pracownik13 = new Pracownik("Kamil", "Wisniewski", "microsoft");
        Pracownik pracownik14 = new Pracownik("Monika", "Kowalczyk", "apple");
        Pracownik pracownik15 = new Pracownik("Pawel", "Kaminski", "amazon1");
        Pracownik pracownik16 = new Pracownik("Aleksandra", "Lewandowska", "facebook");
        Pracownik pracownik17 = new Pracownik("Bartosz", "Dabrowski", "samsung");
        Pracownik pracownik18 = new Pracownik("Agata", "Zielinska", "sony");
        Pracownik pracownik19 = new Pracownik("Michal", "Szymanski", "ibm32");
        Pracownik pracownik20 = new Pracownik("Karol", "Kowalski", "oracle");

        List<Pracownik> listOfEmployees = new ArrayList<>(Arrays.asList(pracownik1, pracownik2, pracownik3, pracownik4, pracownik5, pracownik6, pracownik7, pracownik8,
                pracownik9, pracownik10, pracownik11, pracownik12, pracownik13, pracownik14, pracownik15, pracownik16, pracownik17, pracownik18, pracownik19, pracownik20));

        Pracownik[] pracownikTab1 = new Pracownik[listOfEmployees.size() / 2];
        Pracownik[] pracownikTab2 = new Pracownik[listOfEmployees.size() - pracownikTab1.length];

        for (int i = 0; i < pracownikTab1.length; i++) {
            pracownikTab1[i] = listOfEmployees.get(i);
        }
        for (int i = 0; i < pracownikTab2.length; i++) {
            pracownikTab2[i] = listOfEmployees.get(i + pracownikTab2.length);
        }

        System.out.println("\n" + "wspolne firmy:");
        for (String element : getTabWithSameEntrepreneurships(pracownikTab1, pracownikTab2)) {
            System.out.println(element);
        }

//        Stworz kilka (4) rowerów (marka, kolor, data produkcji, kraj pochodzenia, cena)

        List<Bike> bikeList = new ArrayList<>();
        bikeList.add(new Bike("brand2", "color2", LocalDate.of(2022, 5, 20), "origin2", 1999.99));
        bikeList.add(new Bike("trek", "color3", LocalDate.of(2020, 8, 8), "germany", 1799.99));
        bikeList.add(new Bike("brand4", "color4", LocalDate.of(2023, 2, 10), "germany", 2999.99));
        bikeList.add(new Bike("trek", "color5", LocalDate.of(2022, 10, 5), "origin5", 2599.99));


//        zrob

        Bike bike1 = new Bike("kross", "black", LocalDate.of(2021, 4, 16), "poland", 2349.99);
        bikeList.add(bike1);

//        - sprawdz czy istnieje rower czarny

        System.out.println("\n" + "Does bike exist: " + checkIfBlackBikeExists(bikeList));

//        - znajdz najmlodszy rower

        System.out.println("\n" + "youngest bike: " + getYoungestBike(bikeList).toString());

//        - znajdz wszystkie rowery ktore wyprodukowane zostaly w niemczech

        System.out.println("\n" + "bikes from germany: " + getBikesFromGermany(bikeList));

//        - policz srednia cene wszystkich marki trek

        System.out.println("\n" + "mean price of treks: " + getMeanOfPriceOfTreks(bikeList));

//        - znajdz najdrozszy rower
//ctr f do szukania wewnatrz klasy
//        ctrl shift r do szukania wewnatrz projektu
//        
        System.out.println("\n" + "the most expensive bike: " + getTheMOstExpensiveBike(bikeList));

//        Stworz 4 miasta (data powstania, liczba ludnosci, powierzchnia, kontynent)

        City city1 = new City(LocalDate.of(1446, 4, 12), 65000, 32000, "Europa");
        City city2 = new City(LocalDate.of(1932, 10, 10), 32000, 15000, "Africa");
        City city3 = new City(LocalDate.of(2103, 3, 29), 500000, 120000, "Asia");
        City city4 = new City(LocalDate.of(2007, 1, 6), 100, 5000, "North America");
        List<City> cityList = new ArrayList<>(Arrays.asList(city1, city2, city3, city4));

//        znajdz:
//        - wszystkie miasta z afryki

        System.out.println("\n" + "all cities from africa: " + getCitiesFromAfrica(cityList).toString());

//        - wszystkie miasta ktore powstaly po 2000 roku

        System.out.println("\n" + "all cities created after 2000: " + getCitiesWhichWereCreatedAfter2000(cityList).toString());

//        - najmniej liczne miasto

        System.out.println("\n" + "least populated city: " + getLeastPopulatedCity(cityList).toString());

//        jesli:
//        - miasto powstalo przed 1950 usun je

        System.out.println("\n" + "po usunieciu starych miast");
        System.out.println(Arrays.toString(removeCitiesWhichWereCreatedBefore1950(cityList).toArray()));

//        - liczba ludnosci miasta jest ponizej 10 tys usun je

        System.out.println("\n" + "po usunieciu miast poniezej 10 tysiecy mieskzancow");
        System.out.println(Arrays.toString(removeCitiesWhichNumberOfPopulationIsUnder10000(cityList).toArray()));

//        stworz:
//        - mozliowsc dodawania nowego miasta (metoda) ALE musi ono miec powyzej 50 tys ludnosci

        addNewCityAbove50k(cityList, "South America", 50001, 45200, LocalDate.of(2014, 12, 3));
        System.out.println("\n" + Arrays.toString(cityList.toArray()));
        addNewCityAbove50k(cityList, "asas", 32, 320, LocalDate.of(321, 2, 21));

//        Zrób aplikację konsolową gdzie będziesz mógł stworzyć obiekt person podając po kolei jego pola
//        Na początku będziesz miał wyświetlany komunikat
//        Cześć to apka do tworzenia obiektu person
//        Kliknij 1 jeśli chcesz stworzyć ten obiekt
//        No i tam potem będzie cię prosić o każde poszczególne pole
//        I jeśli podasz wszystkie
//        To ma się wyświetlić cały obiekt
//        W sensie wypisać
//        Za pomocą metody toString
//        I potem masz mieć możliwość stworzenia kolejnego obiektu
        //todo
        List<Osoba> osobaList = new ArrayList<>();
        System.out.println();
        createNewOsoba(osobaList);
    }

    public static Set<String> getSameNames(List<String> list1, List<String> list2) {
//        Stream<String> stream1 = list1.stream();
//        Stream<String> stream2 = list2.stream();
//        Stream<String> stringStream = Stream.concat(list1.stream(), list2.stream());
//        Set<String> setWithSameNames =
//        for (String element : list1) {
//            for (String element1 : list2) {
//                if (element.equalsIgnoreCase(element1)) {
//                    setWithSameNames.add(element);
//                }
//            }
//        }
        return Optional.ofNullable(list1)
                .orElse(Collections.emptyList())
                .stream()
                .map(String::toLowerCase)
                .filter(word -> list2.stream().map(String::toLowerCase).collect(Collectors.toSet()).contains(word))
                .collect(Collectors.toSet());
    }

    public static List<Integer> removeEvenNumbers(List<Integer> list) { // chat podpowiedzial zeby robic od konca bo gdy zaczynal od poczatku to lista zmieniala wielkosc i niektore elemnty parzyste zostawaly
        //        int iterator = list.size() - 1;
//        while (iterator >= 0) {
//            if (list.get(iterator) % 2 == 0) {
//                list.remove(iterator);
//            }
//            iterator--;
//        }
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.intValue() % 2 != 0)
                .collect(Collectors.toList());
    }

    public static List<Osoba> getOldestAndYoungestPerson(List<Osoba> list) {
        Osoba youngestPerson = Optional.of(list)
                .orElse(Collections.emptyList())
                .stream()
                .min(Comparator.comparing(Osoba::getWiek))
                .orElseThrow(IllegalArgumentException::new);
        Osoba oldestPerson = Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .max(Comparator.comparing(Osoba::getWiek))
                .orElseThrow(IllegalArgumentException::new);

//        for (Osoba person : list) {
//            if (person.getWiek() > oldestPerson.getWiek()) {
//                oldestPerson = person;
//            }
//            if (person.getWiek() < youngestPerson.getWiek()) {
//                youngestPerson = person;
//            }
//        }
        List<Osoba> oldestANdYoungest = List.of(oldestPerson, youngestPerson);
        return oldestANdYoungest;
    }

    public static List<Osoba> removeUnderagePeople(List<Osoba> list) {
        //        int iterator = list.size() - 1;
//        while (iterator >= 0) {
//            if (list.get(iterator).getWiek() < 18) {
//                list.remove(list.get(iterator));
//            }
//            iterator--;
//        }
        return Optional.ofNullable(list)
                .orElse(Collections.emptyList())
                .stream()
                .filter(o -> o.getWiek() > 17)
                .collect(Collectors.toList());
    }

    public static int[] getCommonDataFromTables(int[] tab1, int[] tab2) {
        Set<Integer> setWithcCommonData = new HashSet<>();
        for (int element : tab1) {
            for (int element1 : tab2) {
                if (element == element1) {
                    setWithcCommonData.add(element);
                }
            }
        }
        int[] commonDataTable = setWithcCommonData.stream().mapToInt(Integer::intValue).toArray(); // tworzenie strumienia danych ze zbioru, potem przeksztalcanie danych strumienia w dane typu int a na koncu tworzenie z tego tablicy
        return commonDataTable;
    }

    public static String[] getTabWithSameEntrepreneurships(Pracownik[] tab1, Pracownik[] tab2) {
        Set<String> setWithSameFirms = new HashSet<>();
        for (int i = 0; i < tab1.length; i++) {
            for (int j = 0; j < tab2.length; j++) {
                if (tab2[i].getFirma().equalsIgnoreCase(tab1[j].getFirma())) {
                    setWithSameFirms.add(tab1[i].getFirma());
                }
            }
        }
        return setWithSameFirms.toArray(new String[setWithSameFirms.size()]);
    }

    public static int getNumberOfProductWhichExpired(List<Product> productList) {
        LocalDate dateNow = LocalDate.now();

//        for (Product product : productList) {
//            if (product.getExpiryData().isBefore(dateNow)) {
//                counterOfExpiredProducts++;
//            }
//        }
        return (int) Optional.ofNullable(productList)
                .orElse(Collections.emptyList()).stream()
                .filter(n -> n.getExpiryData().isAfter(dateNow))
                .count();
    }

    public static double getSumOfPriceOfProductWhichAreFromPoland(List<Product> productList) {
        String poland = "Poland";
        //        for (Product product : productList) {
//            if (product.getCountry().equalsIgnoreCase(poland)) {
//                sum += product.getPrice();
//            }
//        }
        return Optional.ofNullable(productList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getCountry().equalsIgnoreCase(poland))
                .mapToDouble(Product::getPrice)
                .filter(Objects::nonNull)
                .sum();
    }

    public static List<Product> removeProductsWhichAreExpired(List<Product> productList) {
        LocalDate dateNow = LocalDate.now();
        //        int iterator = productList.size() - 1;
//        while (iterator >= 0) {
//            if (productList.get(iterator).getExpiryData().isAfter(dateNow)) {
//                productList.remove(iterator);
//            }
//            iterator--;
//        }
        return Optional.ofNullable(productList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> !(n.getExpiryData().isAfter(dateNow)))
                .collect(Collectors.toList());
    }

    public static List<Product> removeProductsFromRPA(List<Product> productList) {
        String rpa = "RPA";
        //        int iterator = productList.size() - 1;
//        while (iterator >= 0) {
//            if (productList.get(iterator).getCountry().equalsIgnoreCase(rpa)) {
//                productList.remove(iterator);
//            }
//            iterator--;
//        }
        return Optional.ofNullable(productList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> !(n.getCountry().equalsIgnoreCase(rpa)))
                .collect(Collectors.toList());
    }

    public static boolean checkIfBlackBikeExists(List<Bike> bikeList) {

//        for (Bike element : bikeList) {
//            if (element.getColor().equalsIgnoreCase("black")) {
//                isBlack = true;
//                break;
//            }
//        }
        return Optional.ofNullable(bikeList)
                .orElse(Collections.emptyList())
                .stream()
                .anyMatch(n -> n.getColor().equalsIgnoreCase("black"));
    }

    public static Bike getYoungestBike(List<Bike> bikeList) {
//        Bike youngestBike = bikeList.get(0);
//        for (Bike bike : bikeList) {
//            if (youngestBike.getYearOfProduction().getYear() < bike.getYearOfProduction().getYear()) {
//                youngestBike = bike;
//            }
//        }
//        return youngestBike;
        return Optional.ofNullable(bikeList)
                .orElse(Collections.emptyList())
                .stream()
                .min(Comparator.comparing(Bike::getYearOfProduction))
                .orElseThrow(IllegalArgumentException::new);
    }

    public static List<Bike> getBikesFromGermany(List<Bike> bikeList) {
        String germany = "Germany";
//        List<Bike> bikesFromGermany =
//                new ArrayList<>();
//        for (Bike bike : bikeList) {
//            if (bike.getCountry().equalsIgnoreCase(germany)) {
//                bikesFromGermany.add(bike);
//            }
//        }
        return Optional.ofNullable(bikeList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getCountry().equalsIgnoreCase(germany))
                .collect(Collectors.toList());

    }

    public static double getMeanOfPriceOfTreks(List<Bike> bikeList) {
        double sum = Optional.ofNullable(bikeList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getBrand().equalsIgnoreCase("trek"))
                .mapToInt(n -> (int) n.getPrice())
                .filter(Objects::nonNull)
                .sum();
        double counterOfTreks = Optional.ofNullable(bikeList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getBrand().equalsIgnoreCase("trek"))
                .count();
//        for (Bike bike : bikeList) {
//            if (bike.getBrand().equalsIgnoreCase("trek")) {
//                sum += bike.getPrice();
//                counterOfTreks++;
//            }
//        }

        return sum / counterOfTreks;
    }

    public static List<City> getCitiesFromAfrica(List<City> cityList) {
        //                new ArrayList<>();
//        for (City city : cityList) {
//            if (city.getContinent().equalsIgnoreCase("Africa")) {
//                citiesFromAfrica.add(city);
//            }
//        }
        return Optional.ofNullable(cityList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getContinent().equalsIgnoreCase("Africa"))
                .collect(Collectors.toList());
    }

    public static List<City> getCitiesWhichWereCreatedAfter2000(List<City> cityList) {
        //                new ArrayList<>();
//        for (City city : cityList) {
//            if (city.getYearOfCreation().getYear() > 2000) {
//                citiesCreatedAfter2000.add(city);
//            }
//        }
        return Optional.ofNullable(cityList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getYearOfCreation().getYear() > 2000)
                .collect(Collectors.toList());
    }

    public static City getLeastPopulatedCity(List<City> cityList) {
//        Optional<City> leastPopulatedCity = cityList.stream()
//                .min(Comparator.comparing(City::getNumberOfPeople));
//                cityList.get(0);
//        for (City city : cityList) {
//            if (city.getNumberOfPeople() < leastPopulatedCity.getNumberOfPeople()) {
//                leastPopulatedCity = city;
//            }
//        }
        return Optional.ofNullable(cityList)
                .orElse(Collections.emptyList())
                .stream()
                .min(Comparator.comparing(City::getNumberOfPeople))
                .orElseThrow(IllegalArgumentException::new);
    }

    public static List<City> removeCitiesWhichWereCreatedBefore1950(List<City> cityList) {
        return Optional.ofNullable(cityList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(c -> c.getYearOfCreation().isAfter(LocalDate.of(1949, 12, 31)))
                .collect(Collectors.toList());
        //        int iterator = cityList.size() - 1;
//        while (iterator >= 0) {
//            if (cityList.get(iterator).getYearOfCreation().isBefore(LocalDate.of(1950, 1, 1))) {
//                cityList.remove(cityList.get(iterator));
//            }
//            iterator--;
//        }
    }

    public static List<City> removeCitiesWhichNumberOfPopulationIsUnder10000(List<City> cityList) {
        //        int iterator = cityList.size() - 1;
//        while (iterator >= 0) {
//            if (cityList.get(iterator).getNumberOfPeople() < 10000) {
//                cityList.remove(cityList.get(iterator));
//            }
//            iterator--;
//        }
        return Optional.ofNullable(cityList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> n.getNumberOfPeople() > 10000)
                .collect(Collectors.toList());
    }

    public static void addNewCityAbove50k(List<City> cityList, String continent, int numberOfPeople, double area, LocalDate yearOfCreation) {
        City city = new City(yearOfCreation, numberOfPeople, area, continent);
        if (numberOfPeople > 50000) {
            cityList.add(city);
        } else {
            System.out.println("nowe maisto musi meic powyzej 50000 mieszkancow");
        }
    }

    public static Bike getTheMOstExpensiveBike(List<Bike> bikeList) {
        //                bikeList.get(0);
//        for (Bike bike : bikeList) {
//            if (bike.getPrice() > mostExpensiveBike.getPrice()) {
//                mostExpensiveBike = bike;
//            }
//        }
        return Optional.ofNullable(bikeList)
                .orElse(Collections.emptyList())
                .stream()
                .max(Comparator.comparing(Bike::getPrice))
                .orElseThrow(IllegalArgumentException::new);
    }

    public static void createNewOsoba(List<Osoba> osobaList) {
        Scanner scanner = new Scanner(System.in);
        int counter = osobaList.size();
        while (true) {
            System.out.println("czesc tu aplikacja do tworzenia obiektu osoba kliknij 1 jesli chcesz stworzyc obiekt 2 jesli nie");
            int number = scanner.nextInt();
            switch (number) {
                case 1:
                    System.out.println("podaj IMIE");
                    String imie = scanner.next();
                    System.out.println("podaj NAZWISKO");
                    String nazwisko = scanner.next();
                    System.out.println("podaj WIEK");
                    int wiek = scanner.nextInt();
                    osobaList.add(new Osoba(imie, nazwisko, wiek));
                    System.out.println(osobaList.get(counter));
                    counter++;
                    break;
                case 2:
                    System.out.println("koniec");
                    return;
                default:
                    System.out.println("podales zla liczbe");
            }
        }
    }
}
