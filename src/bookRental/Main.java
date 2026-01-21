package bookRental;

import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

import static bookRental.Book.BOOK_LIST;
import static bookRental.Book.deserializeBooks;
import static bookRental.Rental.RENTAL_MAP;
import static bookRental.Rental.deserializeRentals;
import static bookRental.User.USER_LIST;
import static bookRental.User.deserializeUsers;

public class Main {

    //    trzeba wyjebac te throwy i zastapic je try catch, porob swoje exceptiony, oraz popraw komunikaty w exceptionach
    public static void main(String[] args) {

//        1.	Klasy:
//	•	Ksiazka: zawiera informacje takie jak tytuł, autor, rok wydania, gatunek.
//	•	Uzytkownik: zawiera dane użytkownika, takie jak imię, nazwisko, numer identyfikacyjny.
//	•	Wypozyczenie: reprezentuje wypożyczenie książki przez użytkownika, zawiera datę wypożyczenia, termin zwrotu i status (np. wypożyczona, zwrócona).
//	•	Biblioteka: zarządza listą książek i wypożyczeniami, umożliwia dodawanie książek, rejestrację użytkowników oraz wypożyczanie i zwracanie książek.

//        2.	Funkcjonalności:
//	•	Dodawanie i usuwanie książek z biblioteki. // implemenatcja ksiazki do biblioteki
//	•	Rejestracja nowych użytkowników i zarządzanie ich danymi. // implementacja srodowiska uzytkownik
//	•	Możliwość wypożyczenia książki przez użytkownika (z uwzględnieniem dostępności). // jesli niewypozyczona/ zwrocona mozesz wypozyczyc
//	•	Zwrot książek i aktualizacja statusu wypożyczenia. // metoda ktora zmienaia status

//        3.	Zaawansowane Aspekty:
//	•	Implementacja wzorca projektowego ‘Singleton’ dla klasy Biblioteka, aby istniała tylko jedna instancja tej klasy. //?
//	•	Użycie kolekcji (np. ArrayList lub HashMap) do przechowywania listy książek i wypożyczeń. // stworzenie mapy po kluczach wypozyczona / zwrocona / niewypozyczona
//	•	Implementacja prostego interfejsu użytkownika (np. tekstowego) do interakcji z systemem. //aplikacja konsolowa
//	•	Zapis i odczyt stanu biblioteki do/z pliku (serializacja). //zapisywanie danych z mapy do pliku napisz metode

//Wypierdalamy klase library, ona nie istnieje juz w ogole jako obiekt. Meotdy z klasy library przenosimy do maina i je stad wywoluemy, serializacja i zapisywanie do pliku
//        ma sie dziac wewnatrz metod. Wywalamy te onerface bo sa zbedne.


//----------------------------------------------------------------------------------------------------------------------------------
        deserializeBooks();
        deserializeRentals();
        deserializeUsers();
        while (true) {
            System.out.println("welcome to library choose option");
            System.out.println("Menu:");
            System.out.println("1 = add new book");
            System.out.println("2 = delete book");
            System.out.println("3 = display books");
            System.out.println("4 = add new user");
            System.out.println("5 = change user data");
            System.out.println("6 = delete user");
            System.out.println("7 = display users");
            System.out.println("8 = loan book");
            System.out.println("9 = return book");
            System.out.println("10 = display loans");
            System.out.println("11 = shut down");
            int option = getInt();
            switch (option) {
                case 1:
                    addNewBook();
                    break;
                case 2:
                    removeBook();
                    break;
                case 3:
                    System.out.println(Arrays.toString(BOOK_LIST.toArray()));
                    break;
                case 4:
                    addNewUser();
                    break;
                case 5:
                    changeUserData();
                    break;
                case 6:
                    removeUser();
                    break;
                case 7:
                    System.out.println(Arrays.toString(USER_LIST.toArray()));
                    break;
                case 8:
                    loanBook();
                    break;
                case 9:
                    returnBook();
                    break;
                case 10:
                    System.out.println(Arrays.toString(RENTAL_MAP.toArray()));
                    break;
                case 11:
                    return;
                default:
                    System.out.println("wybierz istniejaca opcje!!!");
            }
        }


    }

    public static void addNewBook() {
        System.out.println("\n" + "give title");
        String title = getStringLine();
        System.out.println("give author");
        String author = getStringLine();
        System.out.println("give year of publication");
        int year = getInt();
        System.out.println("give genre");
        String genre = getStringLine();
        new Book(title, author, year, genre);
        Book.serializeBooks();
    }


    public static void removeBook() {
        System.out.println("\n" + "give book id which u want to return");
        int idNumber = getInt();
        List<Book> filteredList = Optional.of(BOOK_LIST)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> !(n.getId() == idNumber))
                .toList();
        BOOK_LIST.clear();
        BOOK_LIST.addAll(filteredList);

        Book.serializeBooks();
    }


    public static void addNewUser() {
        System.out.println("give first name");
        String firstName = getString();
        System.out.println("five last name");
        String lastName = getString();
        System.out.println("ID will generate automatically");
        User newUser = new User(firstName, lastName);
        System.out.println("user id: " + newUser.getId());
        User.serializeUsers();
    }


    public static void changeUserData() {
        System.out.println(Arrays.toString(USER_LIST.toArray()));
        System.out.println("\n" + "give ID number of user which u want to change data");
        int userNumber = getInt();
        System.out.println("give new first name");
        String newFirstName = getString();
        System.out.println("give new last anme");
        String newLastName = getString();
        System.out.println("id will be the same");
        Optional.of(USER_LIST)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> Objects.nonNull(n.getId()) && n.getId() == userNumber)
                .forEach(n -> {
                    n.setFirstName(newFirstName);
                    n.setLastName(newLastName);
                });
        User.serializeUsers();
    }


    public static void removeUser() {
        System.out.println("\n" + "give user ID number of which u want to delete");
        int userNumber = getInt();
        List<User> filteredList = Optional.of(USER_LIST)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> !(n.getId() == userNumber))
                .toList();
        USER_LIST.clear();
        USER_LIST.addAll(filteredList);
        User.serializeUsers();
    }

    public static boolean checkIfBookIsAvailable(Book book) {
        String loan = "loaned";
        return Optional.of(RENTAL_MAP)
                .orElse(Collections.emptyList())
                .stream()
                .noneMatch(t -> t.getBook().equals(book) &&
                        t.getStatus().equalsIgnoreCase(loan) &&
                        t.getStatus().equalsIgnoreCase("wypozyczona"));
    }


    public static void loanBook() {
        System.out.println("\n" + "give user ID number which want to loan a book");
        int id = getInt();
        User wantedUser = getUser(id);
        System.out.println("give book title which u want to loan");
        String bookTitle = getStringLine();
        Book wantedBook = getBook(bookTitle);
        LocalDate dateNow = LocalDate.now();
        LocalDate dateOfReturn = dateNow.plusDays(21);
        String loan = "loaned";
        loanABook(wantedBook, wantedUser, dateNow, dateOfReturn, loan);
        Rental.serializeRentals();
    }

    private static void loanABook(Book wantedBook, User wantedUser, LocalDate dateNow, LocalDate dateOfReturn, String loan) {
        if (!checkIfBookIsAvailable(wantedBook)) {
            throw new IllegalArgumentException("book is not available");
        } else {
            Rental rental = new Rental(wantedBook, wantedUser, dateNow, dateOfReturn, loan);
            System.out.println("rental ID number: " + rental.getId() + " remember it!");
        }
    }

    private static Book getBook(String bookTitle) {
        return BOOK_LIST.stream()
                .filter(book -> book.getTitle().equalsIgnoreCase(bookTitle))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Not found book with tittle " + bookTitle));
    }

    private static User getUser(int id) {
        return USER_LIST.stream()
                .filter(user -> id == user.getId())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Do not found User " + id));
    }


    public static void returnBook() {
        System.out.println("\n" + "give renatl ID number");
        int idOfReturn = getInt();
        String retruned = "returned";
        Optional.of(RENTAL_MAP)
                .orElse(Collections.emptyList())
                .stream()
                .filter(n -> Objects.nonNull(n.getId()) && n.getId() == idOfReturn)
                .forEach(n -> {
                    n.setStatus(retruned);
                    n.setDateOfReturn(LocalDate.now());
                });
        System.out.println("Book successfully returned");
        Rental.serializeRentals();
    }

    public static int getInt() {
        return new Scanner(System.in).nextInt();
    }

    public static String getStringLine() {
        return new Scanner(System.in).nextLine();
    }

    public static String getString() {
        return new Scanner(System.in).next();
    }

}
