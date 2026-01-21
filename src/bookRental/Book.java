package bookRental;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Book implements Serializable {

    private static final long serialVersionUTD = 1L;
    private int id;
    private String title;
    private String author;
    private int yearOfPublication;
    private String genre;

    public static final List<Book> BOOK_LIST = new ArrayList<>();

    public Book(String title, String author, int yearOfPublication, String genre) {
        this.id = BOOK_LIST.size() + 1;
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
        this.genre = genre;
        BOOK_LIST.add(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return yearOfPublication == book.yearOfPublication && Objects.equals(id, book.id) && Objects.equals(title, book.title) && Objects.equals(author, book.author) && Objects.equals(genre, book.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author, yearOfPublication, genre);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", yearOfPublication=" + yearOfPublication +
                ", genre='" + genre + '\'' +
                '}';
    }

    public static void serializeBooks(){
        ObjectOutputStream objectOutputStream = null;
        try {
            objectOutputStream = new ObjectOutputStream(new FileOutputStream("bookList"));
            objectOutputStream.writeObject(BOOK_LIST);
            objectOutputStream.close();
        } catch (IOException e) {
            throw new SerializeBooksProblemException("Problem with book serialize occurred" + e);
        }

    }

    @SuppressWarnings("unchecked")
    public static void deserializeBooks() {
        File file = new File("bookList");
        if (file.exists() && file.length() > 0) {
            ObjectInputStream objectInputStream = null;
            try {
                objectInputStream = new ObjectInputStream(new FileInputStream(file));
                BOOK_LIST.clear();
                BOOK_LIST.addAll((List<Book>) objectInputStream.readObject());
                objectInputStream.close();
            } catch (IOException | ClassNotFoundException e) {
                throw new DeserializeBooksProblemException("Problem with books deserialize " + e);
            }
        }
    }
}
