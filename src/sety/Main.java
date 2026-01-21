package sety;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        //      SETY (zbiory)

        //NIE SA DOZWOLONE DUPLIKATY!!!

//      RODZAJE IMPLEMENTACJI ZBIOROW

        // HashSet -> elemnty sa nieposrtowane, ich kolejnosc nie jest tez zalezna od tego w jakiej koljenosci wkladalsimy je do zbioru
        // moze przechowywac nulle

        // LinkedHashSet -> kolejnosc zalezna od kolejnosci dodawania elemntow do zbioru, moze prezchowywac nulle

        // TreeSet -> leemnty sa posortowane rosnaco, nie przechowuje null

//      TWORZENIE ZBIORU ORAZ EDYCJA

        Set<String> setWithNames = new HashSet<>();
        Set<Number> setWithNumbers = new LinkedHashSet<>();

        //dodawanie elemntow do zboiru

        setWithNames.add("blazej");
        setWithNames.add("karol");
        setWithNames.add("wojtek");

        setWithNumbers.add(2.73);
        setWithNumbers.add(232);

        //usuwanie elemntow ze zbioru

        setWithNames.remove("karol");

        //wyswietlkanie elemntow zbioru
        System.out.println();

        Iterator<Number> numberIterator = setWithNumbers.iterator();
        while (numberIterator.hasNext()) {
            System.out.println(numberIterator.next());
        }

        // drugi sposob na wyswietlenie to petla foreach
        System.out.println();
        for (Number number : setWithNumbers) {
            System.out.println(number);
        }
        System.out.println();


    }
}
