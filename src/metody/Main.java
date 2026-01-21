package metody;

public class Main {
    public static void main(String[] args) {
        showSumOfTwoIntParametrs(5, 15);
        showSumOfTwoIntParametrs(-6, 8);
        System.out.println("\n");
        System.out.println("Kwadrat liczby to " + calculateSquare(9));
        System.out.println("\n");
        System.out.println("Wynik potegowania to " + calculatePow(2.5, 3));
        System.out.println("\n");

        String x = "xd";
        System.out.println(x);

        System.out.println(joinStrings("Prawo podatkowe", "Niemcy"));

        showNumber(2);
        showNumber(2.34241);
        System.out.println("Ilosc znakow w stringu wynosi: " + getLengthOfWord("hala stulecia"));
        System.out.println("dluzszy wyraz to: " + getLongerString("ala", "kolo"));
        System.out.println("wikesza liczba to " + getLargerActualNumber(2.34, 56.232));
        System.out.println("plec to: " + getGenderByName("Ala"));
        System.out.println("liczba znakow w wyrazie to " + getCountOfCharsInString("Agnieszka", 'a'));
    }

    //1. Czym są metody?
    //2. Zapoznaj się z metodą void
    //3. Zapoznaj się z metodą która zwraca deklarowany typ np. String, int, double
    //4. Na czym polega podawanie parametrów do metody?
    //bonus task: Czym jest przeciążanie metod


    //1. CZYM SA METODY I ICH BUDOWA
    // Metoda to fragmenty kodu, ktore wykonuja pewne zadania nie moga znajdowac sie w ciele innej metody PAMIETAJ ZEBY ODDZIELAC
    // Argumenty zawsze mają postać <typ argumentu> <nazwa argumentu>,
    // jeśli występuje więcej argumentów oddzielone są one przecinkiem

    // BUDOWA METODY
    //               zwracany typ    nazwa metody    argumenty metody
    //public static      void           main          (String[] args){
    //                                             <--- cialo metody
    //}

    // bez void na koncu znajduje sie RETURN a za nim co ma nam zwracac dana metoda

    //STATIC
    // -moga byc wywolywane bez tworzenia obiektu danej klasy
    // -moga byc wykorzystawane tylko do innych statycznych skaldowaych klasy (musza miec static)

    //2. METODA VOID
    // Metoda void odnosi sie do do braku zwracanej wartosci przez nasza metode lub zwracaniu null
    // rownowazne temu ze zwraca undefined, ale wykonuje to co w niej zawarte
    // wazne przy woidzie musimu uzywac sout
    public static void showSumOfTwoIntParametrs(int number1, int number2) {
        System.out.println(number1 + number2);
    }

    //3. Metdoy zwracajace deklarowany typ

    // INT
    public static int calculateSquare(int liczba) {
        return liczba * liczba; // Math.pow odnosi sie do double
    }

    // DOUBLE

    public static double calculatePow(double liczba1, double liczba2) {
        System.out.println("Liczymy szescian z liczby " + liczba1 + " do " + liczba2);
        return Math.pow(liczba1, liczba2);
    }

    // STRING

    public static String joinStrings(String name, String author) {
        return name + " " + author;
    }


    //4. PODAWANIE PARAMETROW
    // Podawanie parametrow polega na przypisaniu ich w odpowiednicm miesjcu tak jak w przypadku JOptionPane
    // nie wiem do konca jak to opisac ???
    // nie mozna mieszac typow danych w metodach


    //5. PRZECIAZENIE METOD
    // Jest to tworzenie metody o tej samej nazwie jednak o innych typach argumentow
    public static void showNumber(int totalNumber) {
        System.out.println("Total number: " + totalNumber);
    }

    public static void showNumber(double actualNumber) {
        System.out.println("Actual number: " + actualNumber);
    }


    // 1. Stwórz metode ktora zwraca dlugosc Stringa podanego jako parametr

    public static int getLengthOfWord(String word) {
        return word.length();
    }

    // 2 Stworz metode ktora zwraca dluszzy z dwoch podanych jako parametr Stringow

    public static String getLongerString(String word1, String word2) {
        if (word1.length() > word2.length()) {
            return word1;
        } else {
            return word2;
        }
    }


    // 3 Stworz metode ktora zwraca wieksza z dwoch podanych liczb typu double jako
    // parametr

    public static double getLargerActualNumber(double number1, double number2) {
        if (number1 > number2) {
            return number1;
        } else {
            return number2;
        }
    }

    // 4. Napisz metode ktora przyjmuje jako argument liczbe i sprawdza czy jest to liczba parzysta
    public static boolean isEven(int number) {
        //        warunek ? <jesli sie spelni> : <jesli sie nie spelni>
        return number % 2 == 0 ? true : false;
    }


    // 5.  Napisz metode ktora przyjmuje jako parametr Stringa i zwraca odpowiedz "Kobieta" lub "Mezczyzna" w zależności od podanego imienia

    public static String getGenderByName(String name) {
        if (name.endsWith("a")) {
            return "Woman";
        } else {
            return "Men";
        }
    }

    // 6.
    // Napisz metode ktora liczy ile razy podany znak wystepuje w podanym Stringu
    // slowo: Magdalena   |      znak: a    | rezultat metody to: 3

    public static int getCountOfCharsInString(String word, char mark){
        // charAt(x) -> zwraca znak o indeksie x
        // Magdalena.charAt(0) -> M
        // chary porownujemy za pomoca ==
        int licznik = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.toLowerCase().charAt(i) == mark){
                licznik++;
            }
        }
        return licznik;
    }

}