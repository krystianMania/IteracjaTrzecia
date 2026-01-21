package stringbuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {

// CZESC 1
//        1.	Tworzenie Stringa z powtórzeń: Napisz metodę, która przyjmuje dwa parametry: String tekst i int ilosc.
//        Metoda powinna używać StringBuilder do zbudowania nowego Stringa, który składa się z ilosc powtórzeń tekst.

        System.out.println("zad1");
        System.out.println(createNewStringFromRepeats("dynia", 5));

//        2.	Usuwanie wybranych znaków: Napisz metodę, która przyjmuje String i usuwa z niego wszystkie wystąpienia podanego znaku,
//        używając StringBuilder. Metoda powinna przyjmować dwa parametry: String tekst i char doUsuniecia.

        System.out.println("\n" + "zad2");
        System.out.println(removeCharFromText("abaobar", 'a'));

//        3.	Zamiana wielkości liter: Napisz metodę, która przyjmuje String i zamienia wszystkie małe litery na wielkie, a wielkie na małe, używając StringBuilder.

        System.out.println("\n" + "zad3");
        System.out.println(changeSizeOfCharacters("KrYsTiAn"));

//        4.	Wyszukiwanie i zamiana za pomocą wyrażeń regularnych: Napisz metodę, która przyjmuje String
//        i zamienia wszystkie adresy email na tekst “[email zastąpiony]”. Użyj wyrażeń regularnych.

        System.out.println("\n" + "zad4");
        System.out.println(changeEmails("sad@ fsdfds @saw pol dafds dsi@fs"));

//        5.	Ekstrakcja numerów: Napisz metodę, która przyjmuje String i zwraca wszystkie numery (ciągi cyfr)
//        z tego Stringa jako oddzielne Stringi. Użyj wyrażeń regularnych.

        System.out.println("\n" + "zad5");
        System.out.println(getNumbersFromSentence("12323 54 432"));

//        6.	Zastąpienie słów: Napisz metodę, która przyjmuje String i zamienia
//        każde wystąpienie słowa “Java” na “JAVA”, używając metody replace w StringBuilder.

        System.out.println("\n" + "zad6");
        System.out.println(changeWordJava("Java to piekny jezyk, kocham proframowac w JAva"));

//        7.	Budowa zdań: Napisz metodę, która przyjmuje listę słów (List) i łączy je w jedno zdanie,
//        używając StringBuilder. Słowa powinny być rozdzielone spacją, a zdanie zakończone kropką.

        System.out.println('\n' + "zad7");
        List<String> stringList = new ArrayList<>(Arrays.asList("Ale", "piekny", "wieczor", "kurwa"));
        System.out.println(combainWordsFromList(stringList));

// CZESC 2
        //NOTATKA
        //W języku Java wyrażenia regularne obsługiwane są przez dwie klasy z biblioteki standardowej. Są to Pattern i Matcher.
        //Klasa Matcher posiada, między innymi, następujące metody:
        //
        //find() – metoda zwraca true jeśli w łańcuchu znaków znajduje się coś co pasuje do wyrażenia regularnego,
        //matches() – metoda zwraca true jeśli łańcuch znaków pasuje w całości do wyrażenia regularnego.
        //
        //przed znakami specjalnaymi dajesz \\ czyli podwojny ukosnik
        //
        //Znak ? -> oznacza – element znajdujący się wcześniej jest opcjonalny. Innymi słowy to co występuje przed ? może wystąpić raz lub może zostać pominięte.
        // Na przykład do wyrażenia regularnego kr?at pasują zarówno "krat" jak i "kat" ale nie pasuje "kot" czy "krrat".
        //
        //Znak * -> oznacza – powtórz dowolną liczbę razy element znajdujący się wcześniej. Dowolna liczba to powtórzenie 0 lub więcej razy.
        //Na przykład wyrażenie regularne uwa*ga jest w stanie dopasować następujące łańcuchy znaków "uwga", "uwaga", "uwaaaaaaga" ale nie pasuje do "uwagaaa".
        //
        //Znak + -> jest podobny do *. Oznacza on, że występujący przed nim element musi być powtórzony 1 lub więcej razy.
        //Na przykład wyrażenie regularne trampo+lina może dopasować następujące łańcuchy znaków: "trampolina", "trampooolina" ale nie pasuje do "tramplina".
        //
        //Znak . -> oznacza dowolny symbol (poza znakiem nowej linii).
        // Innymi słowy do wyrażenia regularnego ko.ek pasują zarówno "kotek" jak i "korek" ale nie pasuje "koek" czy "ktek".
        //
        //Poza znakami ?, + i *, które określają dopuszczalną liczbę powtórzeń możesz też użyć {}. Jednak {} ma większe możliwości:
        //
        //{x} – oznacza że element poprzedzający musi wystąpić dokładnie x razy,
        //{x,} – oznacza, że element poprzedzający musi wystąpić co najmniej x razy,
        //{x,y} – oznacza, że element poprzedzający musi wystąpić od x do y razy.
        //Zauważ, że symbole ?, * i + możemy zastąpić {}. Na przykład wyrażenia regularne al*a i al{0,}a czy al+a i al{1,}a są sobie równoznaczne.
        //Jednak zapis z ?, + czy * jest krótszy przez co częściej stosowany.
        //
        //KLASY
        //Na przykład wyrażenie regularne [rtmp]aca opisuje łańcuchy znaków "raca", "taca", "maca" czy "paca" ale już nie "praca" czy "pacanów".
        //
        //Zakresy znakow
        //Aby ułatwić zapisywanie grup znaków klasy pozwalają na definiowanie zakresów. Można to zrobić przy pomocy -.
        //Na przykład do wyrażenia regularnego [a-d]uma pasują łańcuchy znaków "auma", "buma", "cuma" czy "duma" ale nie pasuje "fuma" czy "abuma".
        //tak samo z cyframi
        //
        //Negacja
        //A co jeśli chcę dopasować wszystkie znaki prócz x, y i z? Klasy też na to pozwalają. Służy do tego znak ^ umieszczony jako pierwszy w klasie.
        //Na przykład do wyrażenia regularnego [^xyz]awa pasują słowa "kawa", "pawa" czy "Wawa" ale nie pasują "zawa" czy "yawa".
        //
        //LINK do strony
        //https://www.samouczekprogramisty.pl/wyrazenia-regularne-w-jezyku-java/?fbclid=IwAR1ngVmA7L8XiiU3cS03Y33QLk5Jc0t70AW57a5igXTFxbh8PlzyuO0vLgc

//        1.	Weryfikacja adresu e-mail: Napisz metodę, która sprawdza, czy dany ciąg znaków
//        jest poprawnym adresem e-mail. Użyj wyrażeń regularnych do zweryfikowania formatu.

        System.out.println("\n" + "zad1");
        checkEmailWithRegex("fsga@saw");

//        2.	Znajdowanie wszystkich dat: Napisz metodę, która przyjmuje String i zwraca listę wszystkich dat w formacie
//        dd/mm/yyyy lub dd-mm-yyyy zawartych w tym Stringu. Wykorzystaj wyrażenia regularne do znalezienia dat.

        System.out.println("\n" + "zad2");
        String numbers = "W dniu 12-12-2023 wybuchla wojna oraz w dniu 19/01/2021";
        System.out.println(Arrays.toString(getDatesFromText(numbers).toArray()));

/*        3.	Usuwanie komentarzy z kodu: Napisz metodę, która przyjmuje String zawierający kod w języku Java i usuwa
/        z niego wszystkie komentarze jednolinijkowe i wielolinijkowe. Wykorzystaj regex do identyfikacji komentarzy.
*/

        System.out.println("\n" + "zad3");
        String exampleCode = "//        2.\tZnajdowanie wszystkich dat: Napisz metodę, która przyjmuje String i zwraca listę wszystkich dat w formacie\n" +
                "//        dd/mm/yyyy lub dd-mm-yyyy zawartych w tym Stringu. Wykorzystaj wyrażenia regularne do znalezienia dat.\n" +
                "\n" +
                "        System.out.println(\"\\n\" + \"zad2\");\n" +
                "        String numbers = \"W dniu 12-12-2023 wybuchla wojna oraz w dniu 19/01/2021\";\n" +
                "        System.out.println(Arrays.toString(getDatesFromText(numbers).toArray()));\n" +
                "\n" +
                "/*        3.\tUsuwanie komentarzy z kodu: Napisz metodę, która przyjmuje String zawierający kod w języku Java i usuwa\n" +
                "/        z niego wszystkie komentarze jednolinijkowe i wielolinijkowe. Wykorzystaj regex do identyfikacji komentarzy.\n" +
                "*/";
        System.out.println(removeComments(exampleCode));


//        4.	Ekstrakcja numerów telefonów: Napisz metodę, która przyjmuje String i zwraca listę numerów telefonów
//        zgodnych z formatem 123-456-7890 lub 123 456 7890. Użyj wyrażeń regularnych do ekstrakcji numerów.

        System.out.println("\n" + "zad4");
        String text = "numer 123 321 7658 jest nie poprawny za to 132-213-8765 jest poprawny";
        System.out.println(Arrays.toString(findNumbers(text).toArray()));


//        5.	Zastąpienie słów: Napisz metodę, która przyjmuje String i zamienia wszystkie wystąpienia słowa “Java” na “JAVA”,
//        niezależnie od wielkości liter słowa “Java”. Użyj wyrażeń regularnych z flagą case-insensitive.

        System.out.println("\n" + "zad5");
        String text1 = "kocham Java uwielbiam java";
        System.out.println(changeJava(text1));

//        6.	Weryfikacja silnego hasła: Napisz metodę, która sprawdza, czy hasło jest silne.
//        Silne hasło powinno mieć co najmniej 8 znaków, zawierać przynajmniej jedną dużą literę, jedną małą literę,
//        cyfrę oraz znak specjalny. Wykorzystaj regex do sprawdzenia tych warunków.

        System.out.println("\n" + "zad6");
        String weakPassword = "bla1@";
        String strongPassword = "1SlonyOgoreczek+";
        checkStrengthOfPassword(weakPassword);
        checkStrengthOfPassword(strongPassword);

//        7.	Formatowanie numeru PESEL: Napisz metodę, która przyjmuje String będący numerem PESEL
//        i formatuje go dodając myślniki (np. 44051401458 na 440514-01458).
//        Użyj regex do zidentyfikowania odpowiednich miejsc na wstawienie myślników.

        System.out.println("\n" + "zad7");
        String pesel = "12345678912";
        formatPesel(pesel);

//        8.	Znajdowanie słów zaczynających się na określoną literę: Napisz metodę, która przyjmuje String i literę,
//        a następnie zwraca listę wszystkich słów z tego Stringa, które zaczynają się na tę literę.
//        Wykorzystaj regex do znalezienia odpowiednich słów.

        System.out.println("\n" + "zad8");
        String randomText = "coco Kola krolewna sneizka ughuhuh";
        System.out.println(Arrays.toString(getWordsWhichStartsWithCharacter(randomText, 'k').toArray()));


    }

    private static String createNewStringFromRepeats(String text, int quantity) {
        return String.valueOf(text).repeat(Math.max(0, quantity));
    }

//        private static String createNewStringFromRepeats(String text, int quantity) {
//        StringBuilder newString = new StringBuilder();
//        newString.append(String.valueOf(text).repeat(Math.max(0, quantity)));
//        return newString.toString();
//    }

    private static String removeCharFromText(String text, char character) {
        StringBuilder newString = new StringBuilder(text);
        for (int i = 0; i < newString.length(); i++) {
            if (newString.charAt(i) == character) {
                newString.deleteCharAt(i);
            }
        }
        return newString.toString();
    }

    private static String changeSizeOfCharacters(String text) {
        StringBuilder stringBuilder = new StringBuilder(text);
        for (int i = 0; i < stringBuilder.length(); i++) {
            char character = stringBuilder.charAt(i);
            if (Character.isUpperCase(character)) {
                stringBuilder.setCharAt(i, Character.toLowerCase(character));
            } else {
                stringBuilder.setCharAt(i, Character.toUpperCase(character));
            }
        }
        return stringBuilder.toString();
    }

    private static String changeEmails(String text) {
        List<String> list = new ArrayList<>(List.of(text.split("\\s++")));
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).contains("@")) {
                list.set(i, "email zastapiony");
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String element : list) {
            stringBuilder.append(element).append("\s");
//            stringBuilder.append(element).append(" ");
//            stringBuilder.append(element + "\s");
        }

        return stringBuilder.toString();
    }

    private static List<String> getNumbersFromSentence(String sentence) {
        return new ArrayList<>((List.of(sentence.split("\\D+"))));
    }

    private static String changeWordJava(String text) {
        return text.replaceAll("Java", "JAVA");
    }

    private static String combainWordsFromList(List<String> stringList) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < stringList.size(); i++) {
            if (i == stringList.size() - 1) {
                stringBuilder.append(stringList.get(i) + ".");
            } else {
                stringBuilder.append(stringList.get(i) + " ");
//                stringBuilder.append(stringList.get(i) + "\s");
            }
        }
        return stringBuilder.toString();
    }

    private static void checkEmailWithRegex(String email) {
        Pattern pattern = Pattern.compile("\\@+");
        Matcher matcher = pattern.matcher(email);
        if (matcher.find()) {
            System.out.println("prawdilowy email");
        } else {
            System.out.println("nieprawidlowy email");
        }
    }

    private static List<String> getDatesFromText(String text) {
        List<String> stringList = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\b(\\d{2}[-/]\\d{2}[-/]\\d{4})\\b"); // \\b oznacza koniec wyrazu
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            stringList.add(matcher.group(1));
        }
        return stringList;
    }

    private static String removeComments(String text) {
        String string = text.replaceAll("//.*", "");
        Pattern pattern = Pattern.compile("/\\*.*?\\*/", Pattern.DOTALL); // Pattern.DOTALL . nie tylko randowmowe znaki ale tez nowe linie
        Matcher matcher = pattern.matcher(string);
        return matcher.replaceAll("");
    }

    private static List<String> findNumbers(String numbers) {
        List<String> list = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\d{3}[\\-\s]\\d{3}[\\-\s]\\d{4}");
        Matcher matcher = pattern.matcher(numbers);
        while (matcher.find()) {
            list.add(matcher.group());
        }
        return list;
    }

    private static String changeJava(String text) {
        Pattern pattern = Pattern.compile("Java", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);
        return matcher.replaceAll("JAVA");
    }

    private static void checkStrengthOfPassword(String password) {
        //moje  Pattern pattern = Pattern.compile(".{5}+[A-Z]{1}+[a-z]{1}+[!@#$%^&*()_+]{1}");
        //poprawione przez chat
        Pattern pattern = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*[!@#$%^&*()_+]).{8,}$");
        Matcher matcher = pattern.matcher(password);
        if (matcher.matches()) {
            System.out.println("mocne haslo");
        } else {
            System.out.println("slabe haslo");
        }
    }

    private static void formatPesel(String pesel) {
        Pattern pattern = Pattern.compile("(\\d{6})(\\d{5})");
        Matcher matcher = pattern.matcher(pesel);
        if (matcher.matches()) {
            String pesel1 = matcher.group(1) + "-" + matcher.group(2);
            System.out.println(pesel1);
        }
    }

    private static List<String> getWordsWhichStartsWithCharacter(String text, Character letter) {
        List<String> list = new ArrayList<>();
//        String patternString = "^[";
//        patternString += Character.toLowerCase(letter) + Character.toUpperCase(letter);
//        patternString += "]";
        String patternString = "\\b" + "[" + Character.toLowerCase(letter) + Character.toUpperCase(letter) + "]" + ".*?\\b";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            list.add(matcher.group());
        }
        return list;
    }
}
