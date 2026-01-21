package serializacja;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //    Zadanie 1: Serializacja Podstawowego Obiektu
//    Cel: Utwórz prostą klasę z kilkoma polami, a następnie zserializuj i zdeserializuj obiekt tej klasy.

        System.out.println("zad1");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("zad1.file"));
        Object object = new Object("kol", "sads", "sasds");
        objectOutputStream.writeObject(object);
        objectOutputStream.close();

        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("zad1.file"));
        Object object1 = (Object) objectInputStream.readObject();
        System.out.println(object1);

//    Utwórz klasę Osoba z polami imie (String), wiek (int) i czyProgramista (boolean).
//    Dodaj konstruktor inicjalizujący wszystkie pola oraz odpowiednie metody get i set.
//    Zaimplementuj interfejs Serializable w klasie Osoba.
//    Napisz metodę, która zapisuje obiekt Osoba do pliku używając ObjectOutputStream.
//    Napisz metodę, która odczytuje obiekt Osoba z pliku używając ObjectInputStream.
//    Utwórz obiekt Osoba, zserializuj go do pliku, a następnie odczytaj z pliku i wyświetl odczytane dane.
//            Zadanie 2: Serializacja Listy Obiektów
//    Cel: Zserializuj listę obiektów.
//
//    Używając klasy Osoba z zadania 1, utwórz ArrayList<Osoba>.
//    Dodaj kilka obiektów Osoba do listy.
//    Zserializuj tę listę do pliku.
//    Odczytaj listę z pliku i wyświetl jej zawartość, aby upewnić się, że deserializacja przebiegła pomyślnie.

        System.out.println("zad2");
        List<Object> objectList = new ArrayList<>(Arrays.asList(new Object("sadkjf", "kgsdfjk", "fds"), new Object("ffdsf", "dsafd", ""), new Object("nvbnhjfh", "sfdfg", "sad")));

        ObjectOutputStream objectOutputStream1 = new ObjectOutputStream(new FileOutputStream("zad2.file"));
        objectOutputStream1.writeObject(objectList);
        objectOutputStream1.close();

        ObjectInputStream objectInputStream1 = new ObjectInputStream(new FileInputStream("zad2.file"));
        List<Object> objectList1 = (List<Object>) objectInputStream1.readObject();
        System.out.println(Arrays.toString(objectList1.toArray()));

//            Zadanie 3: Obsługa Wyjątków i Transient
//    Cel: Zrozumienie obsługi wyjątków i użycia słowa kluczowego transient.
//
//    Dodaj do klasy Osoba nowe pole transient String haslo.
//    Zmodyfikuj konstruktor i dodaj hasło jako argument.
//    Napisz metodę do serializacji i deserializacji obiektu Osoba tak, jak w zadaniu 1, ale upewnij się, że obsługujesz wyjątki odpowiednio.
//    Zserializuj i zdeserializuj obiekt Osoba z hasłem. Zauważ, że hasło nie jest przechowywane po deserializacji.

//            Zadanie 4: Serializacja z Customowymi Metodami writeObject i readObject
//    Cel: Utworzenie niestandardowych metod writeObject i readObject.
//
//    Zmodyfikuj klasę Osoba z zadania 1, dodając niestandardowe implementacje metod writeObject(ObjectOutputStream oos) i readObject(ObjectInputStream ois).
//    W tych metodach dodaj logikę do zapisywania i odczytywania dodatkowych informacji (na przykład zapisz i odczytaj datę serializacji).
//    Przetestuj serializację i deserializację, zwracając uwagę na dodatkowe informacje.

//    Zadanie 5: Serializacja z Użyciem Externalizable
//    Cel: Zrozumienie i zastosowanie interfejsu Externalizable.
//
//    Zmodyfikuj klasę Osoba, aby implementowała Externalizable zamiast Serializable.
//    Zaimplementuj metody writeExternal(ObjectOutput out) i readExternal(ObjectInput in), aby ręcznie zarządzać, jakie dane są zapisywane i odczytywane.
//    Przetestuj serializację i deserializację obiektu Osoba.
//    Te zadania pomogą Ci zrozumieć podstawy serializacji w Javie, w tym jak zarządzać zapisywaniem i odczytywaniem stanu obiektów, obsługą wyjątków i szczególnymi przypadkami, takimi jak pola transient i niestandardowe metody serializacji

    }

}
