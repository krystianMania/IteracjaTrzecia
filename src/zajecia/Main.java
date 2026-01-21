package zajecia;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        Zadania domowe:
//        stworz dwie listy imion, stworz metode ktora zwroci wspolne imiona
//
        List<String> stringList = new ArrayList<>(List.of("Tomek", "Krystian", "Pola", "Ola", "Ala"));
        List<String> stringList1 = new ArrayList<>(List.of("Tomekk", "Krystian", "Pola", "Olaf", "Alaw"));

        System.out.println(getSameNames(stringList, stringList1));
//        stworz liste liczb, napisz fragment kodu ktory usunie wszystkie liczby parzyste z listy
//
        List<Integer> listWithNumbers = new ArrayList<>(List.of(212, 43423, 342, 21, 34434, 6532, 2, 5454, 8865, 996495));
        System.out.println(removeEvenNumbers(listWithNumbers));

//        stworz klasie Osoba (imie, miasto, wiek)
//        stworz liste osob, znajdz najstarsza i najmlodsza osobe
//
//        usun wszystkie osoby mlodsze niz 18 lat
    }

    public static List<String> getSameNames(List<String> stringList, List<String> stringList1) {
        List<String> listWithCommonNames = new ArrayList<>();
        for (String element : stringList) {
            for (String name : stringList1) {
                if (element.equalsIgnoreCase(name)) {
                    listWithCommonNames.add(name);
                }
            }
        }
        return listWithCommonNames;
    }

    public static List<Integer> removeEvenNumbers(List<Integer> integerList) {
        int iterator = integerList.size() - 1;
        while (iterator >= 0) {
            if (integerList.get(iterator) % 2 == 0) {
                integerList.remove(integerList.get(iterator));
            }
            iterator--;
        }
        return integerList;
    }
}
