package obiektowosc;

public class Main {
    public static void main(String[] args) {
//     Obiekty w Javie
//
//        Java jest obiektowym językiem programowania, co oznacza, że ​​programy Java są zorganizowane wokół obiektów.
//        Obiekty są podstawowym budulcem programów Java i reprezentują rzeczy, zdarzenia i interakcje w programie.
//        Poniżej przedstawiam kluczowe informacje na temat obiektów w Javie:
//
//        1. Co to jest obiekt?
//
//	•	Obiekt jest instancją klasy. Klasa to szablon lub definicja, która opisuje,
//  	jakie cechy i zachowania będą miały obiekty utworzone na jej podstawie.
//
//        2. Tworzenie obiektów
//
//	•	Aby stworzyć obiekt w Javie, należy użyć operatora new i wywołać konstruktor klasy. Na przykład:
//
//        MyClass myObject = new MyClass();
//
//        3. Pola (atrybuty) i metody
//
//	•	Obiekt posiada pola (atrybuty) i metody. Pola reprezentują cechy obiektu, podczas gdy metody określają, co obiekt potrafi robić.
//
//        4. Encapsulation (enkapsulacja)
//
//	•	Enkapsulacja to mechanizm, który pozwala na ukrycie pewnych szczegółów implementacyjnych
//  	obiektu i udostępnienie jedynie niezbędnych informacji i operacji.
//  	Osiąga się to poprzez określenie dostępu do pól i metod (public, private, protected).
//
//        5. Dziedziczenie
//
//	•	Dziedziczenie pozwala na tworzenie nowych klas na podstawie istniejących klas.
//  	Klasa dziedzicząca (podklasa) dziedziczy pola i metody od klasy bazowej (nadrzędnej).
//
//        6. Polimorfizm
//
//	•	Polimorfizm pozwala na przesłanianie (overriding) metod w klasach dziedziczących.
//  	Oznacza to, że różne klasy mogą dostarczać różne implementacje tych samych metod.
//
//        7. Abstrakcja
//
//	•	Abstrakcja to proces wyodrębniania istotnych cech obiektu i pomijania tych, które nie są istotne.
//  	Klasa abstrakcyjna może zawierać metody abstrakcyjne, które muszą być zaimplementowane w klasach dziedziczących.
//
//        8. Kolekcje obiektów
//
//	•	W Javie możemy tworzyć kolekcje obiektów, takie jak tablice, listy, zbiory i mapy,
//  	które pozwalają na przechowywanie i zarządzanie wieloma obiektami.
//
//        9. Garbage Collection (zbieranie śmieci)
//
//	•	Java ma mechanizm zbierania śmieci, który automatycznie usuwa obiekty,
//  	które nie są już używane, co pomaga w zarządzaniu pamięcią.
//
//        Obiekty w Javie stanowią fundament programowania obiektowego i pozwalają na tworzenie bardziej modułowych,
//        elastycznych i czytelnych programów. Poprawne korzystanie z obiektów i ich właściwe projektowanie,
//        są kluczowe dla skutecznej pracy w Javie.


//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        //TODO: ### Zadania dotyczące tworzenia obiektów:
        //
        //1. Stwórz klasę Person reprezentującą osobę. Klasa powinna zawierać pola takie jak firstName, lastName, age,
        //   a także metody do ustawiania i pobierania tych pól. Następnie utwórz kilka obiektów klasy Person i wydrukuj informacje o tych osobach.

        System.out.println("zad1");
        Person ja = new Person();
            ja.setFirstName("krystian");
            ja.setLastName("mania");
            ja.setAge(20);
            Person siostra = new Person();
            siostra.setFirstName("roksana");
            siostra.setLastName("mania");
            siostra.setAge(23);
            Person znajomy = new Person();
            znajomy.setAge(21);
            znajomy.setFirstName("menelos");
            znajomy.setLastName("mexicano");
            ja.introduceYourself();
            siostra.introduceYourself();
            znajomy.introduceYourself();
        System.out.println(Person.quantity);
        System.out.println();

        //2. Utwórz klasę Car reprezentującą samochód. Klasa powinna zawierać pola takie jak brand, model, year, a także metody do ustawiania i pobierania tych pól.
        //   Utwórz kilka obiektów klasy Car i wydrukuj informacje o tych samochodach.

        System.out.println("zad2");
        Car car = new Car();
        car.setBrand("volkswagen");
        car.setModel("passat");
        car.setYearOfProduction(2010);
        System.out.println(car.toString() + "\n");

        Car samochod2 = new Car();
        samochod2.setBrand("mercedes");
        samochod2.setModel("s63 amg");
        samochod2.setYearOfProduction(2021);
        System.out.println(samochod2.toString() + "\n");


        //### Zadania dotyczące dziedziczenia:
        //
        //3. Stwórz klasę bazową Shape reprezentującą kształt. Klasa powinna zawierać pole name oraz metodę calculateArea().
        //   Następnie utwórz dwie klasy pochodne, np. Circle i Rectangle, dziedziczące po klasie Shape. Każda z tych klas powinna
        //   implementować metodę calculateArea() w sposób odpowiedni dla swojego kształtu. Utwórz obiekty tych klas i oblicz ich powierzchnie.

        System.out.println("zad3");
        Circle circle1 = new Circle();
        circle1.name = "firstCircle";
        System.out.println("name: " + circle1.name + " calculated area: " + circle1.calculateArea(7));
        Rectangle rectangle1 = new Rectangle();
        rectangle1.name = "rectangle1";
        System.out.println("name: " + rectangle1.name + " calculated area: " + rectangle1.calculateArea(2.5,5));
        System.out.println();

        //4. Stwórz hierarchię klas reprezentujących zwierzęta. Utwórz klasę bazową Animal z polami takimi jak name i age,
        //   a także metodami do ustawiania i pobierania tych pól. Następnie utwórz kilka klas pochodnych, np. Dog, Cat, Bird, które dziedziczą po klasie Animal.
        //   Dodaj dodatkowe pola i metody charakterystyczne dla każdego rodzaju zwierzęcia.

        System.out.println();

        Bird bird1 = new Bird();
        bird1.setAge(10);
        bird1.setName("aparatczyk");
        bird1.setColor("red");
        bird1.setNumberOfFlownKilometers(1009);
        System.out.println(bird1.toString() + "\n");

        Dog dog1 = new Dog();
        dog1.setAge(5);
        dog1.setName("hitler");
        dog1.setBreed("german sheepard");
        System.out.println(dog1 + "\n");


        Cat cat1 = new Cat();
        cat1.setAge(2);
        cat1.setName("martin");
        cat1.setLengthOfClawsInCm(3);

        System.out.println(cat1 + "\n");

        //### Zadania dotyczące konstruktorów:

        //5. W klasie Book dodaj konstruktor, który będzie przyjmował tytuł, autora i rok wydania książki jako argumenty i ustawiał
        //   te pola podczas tworzenia obiektu. Następnie utwórz kilka obiektów klasy Book za pomocą tego konstruktora.

        System.out.println("zad5");
        Book book1 =  new Book("Jak sie Sprzedac", "Patryk Adamczak", 2003);
        book1.getInfomration();
        Book book2 = new Book("zycie gorowskiego bandyty", "patryk adamczak", 2020);
        Book book3 = new Book("Krzyzacy", "Henryk Sienkiewicz", 1899);
        System.out.println();
        System.out.println(book3.getAuthor());

        //6. Stwórz klasę Employee reprezentującą pracownika firmy. Klasa powinna zawierać pola takie jak
        //   firstName, lastName, position, salary, a także konstruktor,
        //   który będzie inicjować te pola. Utwórz kilka obiektów klasy Employee za pomocą konstruktora.

        System.out.println("zad6");
        Employee employee1 = new Employee("Filip", "Kulon", "streamer", 20000);
        Employee employee2 = new Employee("Francesko", "Asyzano", "pope", 99);
        System.out.println(employee1);
        System.out.println(employee2);
        System.out.println();

        //### Zadania dotyczące metod:
        //
        //7. W klasie Rectangle stwórz metodę calculatePerimeter(), która będzie obliczać obwód prostokąta na podstawie jego boków.
        //   Utwórz obiekt klasy Rectangle i użyj tej metody do obliczenia obwodu.

        System.out.println("zad7");
        System.out.println(rectangle1.calculatePerimeter(4,5));
        System.out.println();

        //8. Stwórz klasę BankAccount, która będzie reprezentować konto bankowe. Dodaj metody deposit() i withdraw(),
        //   które będą umożliwiały wpłacanie i wypłacanie środków z konta. Utwórz obiekt klasy BankAccount i wykonaj kilka operacji depozytu i wypłaty.

        System.out.println("zad8");
        BankAccount bankAccount = new BankAccount(0);
        bankAccount.deposit(500);
        bankAccount.deposit(249.99);
        bankAccount.showBalance();
        bankAccount.withdraw(750);
        bankAccount.withdraw(97.59);
        bankAccount.showBalance();


        //Te zadania pomogą Ci lepiej zrozumieć tworzenie, dziedziczenie, konstruktory i metody w języku Java oraz jak używać obiektów do przechowywania i manipulowania danymi.

    }
}
