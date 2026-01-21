package serializacja;

import java.io.Serializable;

public class Object implements Serializable {

    private String name;

    private String shape;

    private transient String password = "lokds";

    public Object(String name, String shape, String password) {
        this.name = name;
        this.shape = shape;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShape() {
        return shape;
    }

    public void setShape(String shape) {
        this.shape = shape;
    }

    @Override
    public String toString() {
        return "Object{" +
                "name='" + name + '\'' +
                ", shape='" + shape + '\'' +
                '}';
    }
}
