package bookRental;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class Rental implements Serializable {

    private static final long serialVersionUTD = 1L;
    private int id;

    //todo kurwo uzywaj ctrl alt L
//    todo IMPORTY -> ctrl alt o
    private Book book;
    private User user;
    private LocalDate dateOfLoan;
    private LocalDate dateOfReturn;
    private String status;

    public static final List<Rental> RENTAL_MAP = new ArrayList<>();

    public Rental(Book book, User user, LocalDate dateOfLoan, LocalDate dateOfReturn, String status) {
        this.id = RENTAL_MAP.size() + 1;
        this.book = book;
        this.user = user;
        this.dateOfLoan = dateOfLoan;
        this.dateOfReturn = dateOfReturn;
        this.status = status;
        RENTAL_MAP.add(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getDateOfLoan() {
        return dateOfLoan;
    }

    public void setDateOfLoan(LocalDate dateOfLoan) {
        this.dateOfLoan = dateOfLoan;
    }

    public LocalDate getDateOfReturn() {
        return dateOfReturn;
    }

    public void setDateOfReturn(LocalDate dateOfReturn) {
        this.dateOfReturn = dateOfReturn;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Rental rental = (Rental) o;
        return id == rental.id && Objects.equals(book, rental.book) && Objects.equals(user, rental.user) && Objects.equals(dateOfLoan, rental.dateOfLoan) && Objects.equals(dateOfReturn, rental.dateOfReturn) && Objects.equals(status, rental.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, book, user, dateOfLoan, dateOfReturn, status);
    }

    @Override
    public String toString() {
        return "Rental{" +
                "id=" + id +
                ", book=" + book +
                ", user=" + user +
                ", dateOfLoan=" + dateOfLoan +
                ", dateOfReturn=" + dateOfReturn +
                ", status='" + status + '\'' +
                '}';
    }

    public static void serializeRentals() {
        ObjectOutputStream objectOutputStream = null;
        try {
            objectOutputStream = new ObjectOutputStream(new FileOutputStream("rentalList"));
            objectOutputStream.writeObject(RENTAL_MAP);
            objectOutputStream.close();
        } catch (IOException e) {
            throw new SerializeRentalsProblemException("Problem with rental serialize occurred " + e);
        }
    }

    @SuppressWarnings("unchecked")
    public static void deserializeRentals() {
        File file = new File("rentalList");
        if (file.exists() && file.length() > 0) {
            ObjectInputStream objectInputStream = null;
            try {
                objectInputStream = new ObjectInputStream(new FileInputStream(file));
                RENTAL_MAP.clear();
                RENTAL_MAP.addAll((List<Rental>) objectInputStream.readObject());
                objectInputStream.close();
            } catch (IOException | ClassNotFoundException e) {
                throw new DeserializeRentalsProblemException("Problem with rental deserialize " + e);
            }
        }
    }

}
