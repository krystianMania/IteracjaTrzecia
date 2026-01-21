//package bookRental;
//
//import java.io.*;
//import java.time.LocalDate;
//import java.util.*;
//import java.util.stream.Collectors;
//
//class Library extends Rental implements BookStuff, UserStuff, RentalStuff, Serializable {
//
//
//    protected static Library instance;
//
//    public static Library getInstance() {
//        if (instance == null) {
//            instance = new Library();
//        }
//        return instance;
//    }
//
//    private Library() {
//        super(null, null, null, null, null); // rwonie dobrze mozna usunac konstruktor
//    }
//
//    protected List<Book> bookList = new ArrayList<>();
//    protected List<User> userList = new ArrayList<>();
//    protected Map<Integer, Rental> rentalMap = new HashMap<>();
//
//    Set<Integer> idSet = userList.stream().map(User::getIdNumber).collect(Collectors.toSet()); // tworzy zbior ze strumienieania ktroty tworzymy z idNumber uzytkownika
//    private transient Scanner scanner = new Scanner(System.in);
////    public void updateFileWIthBooks () throws IOException{
////        File file = new File("books.txt");
////        try (FileWriter bookFileWriter = new FileWriter("books.txt", false)) {
////            if (!file.exists()){
////                file.createNewFile();
////            }
////            for (Book book: bookList) {
////                bookFileWriter.write(book.toString());
////                bookFileWriter.write(System.lineSeparator());
////            }
////        }
////    }
////    public void updateFileWithUsers () throws IOException{
////        File file = new File("users.txt");
////        try (FileWriter userFileWriter = new FileWriter("users.txt", false)) {
////            if (!file.exists()){
////                file.createNewFile();
////            }
////            for (User user: userList) {
////                userFileWriter.write(user.toString());
////                userFileWriter.write(System.lineSeparator());
////            }
////        }
////    }
////    public void updateFileWithRental () throws IOException{
////        File file = new File("rental.txt");
////        try (FileWriter rentalFileWriter = new FileWriter("rental.txt", false)) {
////            if (!file.exists()){
////                file.createNewFile();
////            }
////            for (Map.Entry<Integer, Rental> entry : rentalMap.entrySet()){
////                rentalFileWriter.write(entry.getKey().toString() + entry.getValue().toString());
////                rentalFileWriter.write(System.lineSeparator());
////            }
////        }
////    }
//
//    @Override
//    public void addNewBook() {
//        System.out.println("\n" + "podaj tytul");
//        scanner.nextLine();
//        String title = scanner.nextLine();
//        System.out.println("podaj autora");
//        String author = scanner.nextLine();
//        System.out.println("podaj rok publikacji");
//        int year = Integer.parseInt(scanner.nextLine());
//        System.out.println("podaj gatunek");
//        String genre = scanner.nextLine();
//        bookList.add(new Book(title, author, year, genre));
//    }
//
//    @Override
//    public void removeBook() {
//        System.out.println("\n" + "podaj tytul ksiazki ktora chcesz usunac");
//        String title = scanner.next();
//        int iterator = bookList.size() - 1;
//        while (iterator >= 0) {
//            if (bookList.get(iterator).getTitle().equalsIgnoreCase(title)) {
//                bookList.remove(iterator);
//            }
//            iterator--;
//        }
//    }
//
//    @Override
//    public void addNewUser() {
//        System.out.println("podaj imie");
//        String firstName = scanner.next();
//        System.out.println("podaj nazwisko");
//        String lastName = scanner.next();
//        System.out.println("ID zosatnie wygenerowane automatycznie");
//        int id = userList.size();
//        while (idSet.contains(id)) {
//            id++;
//        }
//        System.out.println("id uzytkownika: " + id);
//        userList.add(new User(firstName, lastName, id));
//        idSet.add(id);
//    }
//
//    @Override
//    public void changeUserData() {
//        System.out.println(Arrays.toString(userList.toArray()));
//        System.out.println("\n" + "podaj ID uzytkownika, ktoremu chcesz zmienic dane");
//        int userNumber = scanner.nextInt();
//        for (User value : userList) {
//            if (value.getIdNumber() == userNumber) {
//                System.out.println("podaj nowe imie");
//                String newFirstName = scanner.next();
//                value.setFirstName(newFirstName);
//                System.out.println("podaj nowe nazwisko");
//                String newLastName = scanner.next();
//                value.setLastName(newLastName);
//                System.out.println("id zostaje takie same ze wzgledu porzadkowych");
//            }
//        }
//    }
//
//    @Override
//    public void removeUser() {
//        System.out.println("\n" + "podaj ID uzytkownika ktorego chcesz usunac");
//        int userNumber = scanner.nextInt();
//        int iterator = bookList.size();
//        while (iterator >= 0) {
//            if (userList.get(iterator).getIdNumber() == userNumber) {
//                userList.remove(iterator);
//            }
//            iterator--;
//        }
//    }
//
//    public boolean checkIfBookIsAvailable(Book book, String status) {
//        return rentalMap.values().stream().anyMatch(rental -> rental.getBook() == book && rental.getStatus().equals(status)); // sprawdza czy book w wartosciach jest ten sam co podany tak samo status
//    }
//
//    @Override
//    public void loanBook() {
//        System.out.println("\n" + "podaj id uzytkownika ktory chce wypozyczyc ksiazke");
//        int numberID = scanner.nextInt();
//        User wantedUser = null;
//        for (User user : userList) {
//            if (numberID == user.getIdNumber()) {
//                wantedUser = user;
//                break;
//            }
//        }
//        if (wantedUser == null) {
//            System.out.println("nie znaleziono uzytkownika o takim id");
//            return;
//        }
//        System.out.println("podaj ksiazke tytul ksiazki ktora chce wypozyczyc");
//        scanner.nextLine();
//        String bookTitle = scanner.nextLine();
//        Book wantedBook = null;
//        for (Book book : bookList) {
//            if (bookTitle.equalsIgnoreCase(book.getTitle())) {
//                wantedBook = book;
//            }
//        }
//        if (wantedBook == null) {
//            System.out.println("nie znaleziono ksiazki o takim tytule");
//            return;
//        }
//        LocalDate dateNow = LocalDate.now();
//        LocalDate dateOfReturn = dateNow.plusDays(21);
//        String loan = "wypozyczona";
//        if (checkIfBookIsAvailable(wantedBook, loan)) {
//            System.out.println("ksiazka nie jest dostepna");
//        } else {
//            int mapIDNumber = rentalMap.size() + 1;
//            rentalMap.put(mapIDNumber, new Rental(wantedBook, wantedUser, dateNow, dateOfReturn, loan));
//            System.out.println("twoj numer ID to: " + mapIDNumber + " zapamietaj go bedzie potrzebny przy zwrocie!!!");
//            System.out.println("ksiazka zostala wypozyczona masz musisz ja oddac najpozniej za 3 tygodnie");
//        }
//    }
//
//
//    @Override
//    public void returnBook() {
//        System.out.println("\n" + "podaj numer ID wypozyczenia");
//        int idOfReturn = scanner.nextInt();
//        String retruned = "returned";
//        if (rentalMap.containsKey(idOfReturn)) {
//            rentalMap.get(idOfReturn).setDateOfReturn(LocalDate.now());
//            rentalMap.get(idOfReturn).setStatus(retruned);
//            System.out.println("skutecznie zwrocono ksiazke");
//        } else {
//            System.out.println("nie ma takiego id");
//        }
//    }
//    //todo nie pozwalaja wypozyczyc jesli status equals "wypozyczona" ZROBIONE
//    // wyswietlanie list uzytkownikow, ksiazek oraz mapy wypozyczenia ZROBIONE
//    // Singleton ZROBIONE
//    // zapis i odczyt do pliku 3pliki 1 plik ksiazki, 2 plik uzytkownicy, 3 plik mapa wypozyczenia
//
////    public void updateFileWIthBooks () throws IOException{
////        File file = new File("books.txt");
////        try (FileWriter bookFileWriter = new FileWriter("books.txt", false)) {
////            if (!file.exists()){
////                file.createNewFile();
////            }
////            for (Book book: bookList) {
////                bookFileWriter.write(book.toString());
////                bookFileWriter.write(System.lineSeparator());
////            }
////        }
////    }
////    public void updateFileWithUsers () throws IOException{
////        File file = new File("users.txt");
////        try (FileWriter userFileWriter = new FileWriter("users.txt", false)) {
////            if (!file.exists()){
////                file.createNewFile();
////            }
////            for (User user: userList) {
////                userFileWriter.write(user.toString());
////                userFileWriter.write(System.lineSeparator());
////            }
////        }
////    }
//
//    //    public void updateFileWithRental () throws IOException{
////        File file = new File("rental.txt");
////        try (FileWriter rentalFileWriter = new FileWriter("rental.txt", false)) {
////            if (!file.exists()){
////                file.createNewFile();
////            }
////            for (Map.Entry<Integer, Rental> entry : rentalMap.entrySet()){
////                rentalFileWriter.write(entry.getKey().toString() + entry.getValue().toString());
////                rentalFileWriter.write(System.lineSeparator());
////            }
////        }
////    }
//    public void initializeScanner() {
//        this.scanner = new Scanner(System.in);
//    }
//
//    public void libraryApp() {
//        while (true) {
//            System.out.println("witaj w bibliotece wybierz opcje z menu");
//            System.out.println("Menu:");
//            System.out.println("1 = dodaj nowa ksiazke");
//            System.out.println("2 = usun istniejaca ksiazke");
//            System.out.println("3 = wyswietl ksiazki");
//            System.out.println("4 = dodaj uzytkownika");
//            System.out.println("5 = zmien dane uzytkownika");
//            System.out.println("6 = usun uzytkownika");
//            System.out.println("7 = pokaz uzytkownikow");
//            System.out.println("8 = wypozycz ksiazke");
//            System.out.println("9 = zwroc ksiazke");
//            System.out.println("10 = pokaz mape wypozyczen");
//            System.out.println("11 = zakoncz dzialnie aplikacji");
//            int option = scanner.nextInt();
//            switch (option) {
//                case 1:
//                    addNewBook();
//                    break;
//                case 2:
//                    removeBook();
//                    break;
//                case 3:
//                    System.out.println(Arrays.toString(bookList.toArray()));
//                    break;
//                case 4:
//                    addNewUser();
//                    break;
//                case 5:
//                    changeUserData();
//                    break;
//                case 6:
//                    removeUser();
//                    break;
//                case 7:
//                    System.out.println(Arrays.toString(userList.toArray()));
//                    break;
//                case 8:  // zrob ta metode w rentalu w mapie gdzie kluczem jest idUser a wartoscia jest ksiazka popros o idUser i tytul ksiazki jesli bedzie sie zgadzac wypozycz
//                    loanBook();
//                    break;
//                case 9:
//                    returnBook();
//                    break;
//                case 10:
//                    System.out.println(Arrays.toString(rentalMap.entrySet().toArray()));
//                    break;
//                case 11:
//                    return;
//                default:
//                    System.out.println("wybierz istniejaca opcje!!!");
//            }
//        }
//    }
//}
//
