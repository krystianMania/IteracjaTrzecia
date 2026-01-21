package zadania.obiektowosc;

public class Book {
    private String title;
    private String author;
    private int yearOfPublication;

    public Book(String title, String author, int yearOfPublication) {
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
    }

    public void showInfo() {
        System.out.println("Author: " + author + " Title: " + title + " Year Of Publication: " + yearOfPublication);
    }
}
