package bookRental;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User implements Serializable {

    private static final long serialVersionUTD = 1L;
    private int id;
    private String firstName;
    private String lastName;

    public static final List<User> USER_LIST = new ArrayList<>();

    public User(String firstName, String lastName) {
        this.id = USER_LIST.size() + 1;
        this.firstName = firstName;
        this.lastName = lastName;
        USER_LIST.add(this);
    }

    public User() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id == user.id && Objects.equals(firstName, user.firstName) && Objects.equals(lastName, user.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }

    public static void serializeUsers() {
        ObjectOutputStream objectOutputStream = null;
        try {
            objectOutputStream = new ObjectOutputStream(new FileOutputStream("userList"));
            objectOutputStream.writeObject(USER_LIST);
            objectOutputStream.close();
        } catch (IOException e) {
            throw new SerializeUserProblemException("Problem with users serialize occurred " + e);
        }

    }

    @SuppressWarnings("unchecked")
    public static void deserializeUsers(){
        File file = new File("userList");
        if (file.exists() && file.length() > 0) {
            ObjectInputStream objectInputStream = null;
            try {
                objectInputStream = new ObjectInputStream(new FileInputStream(file));
                USER_LIST.clear();
                USER_LIST.addAll((List<User>) objectInputStream.readObject());
                objectInputStream.close();
            } catch (IOException | ClassNotFoundException e) {
                throw new DeserializeUsersProblemException("Problem with users deserialize " + e);
            }
        }
    }


}
