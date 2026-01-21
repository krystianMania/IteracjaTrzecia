package obiektowosc;

public class Book {

    public String title;
    public String author;
    public int yearOfPublication;

//    Book(String title, String author, int yearOfPublication){
//        this.title = title;
//        this.author = author;
//        this.yearOfPublication = yearOfPublication;
//    }


    public Book(String title, String author, int yearOfPublication) {
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYearOfPublication() {
        return yearOfPublication;
    }

    public void setYearOfPublication(int yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }

    public void getInfomration(){
        System.out.println("Title: " + title + " Author: " + author + " year of publication " + yearOfPublication);
    }
}
