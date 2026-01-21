package domowe;

import java.util.List;
import java.util.Objects;

public class Osoba {
    private String imie;
    private String miasto;
    private int wiek;

    private List<String> przeklenstwa;

    public Osoba(String imie, String miasto, int wiek) {
        this.imie = imie;
        this.miasto = miasto;
        this.wiek = wiek;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getMiasto() {
        return miasto;
    }

    public void setMiasto(String miasto) {
        this.miasto = miasto;
    }

    public int getWiek() {
        return wiek;
    }

    public void setWiek(int wiek) {
        this.wiek = wiek;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Osoba osoba = (Osoba) o;
        return wiek == osoba.wiek && Objects.equals(imie, osoba.imie) && Objects.equals(miasto, osoba.miasto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imie, miasto, wiek);
    }

    @Override
    public String toString() {
        return "Osoba{" +
                "imie='" + imie + '\'' +
                ", miasto='" + miasto + '\'' +
                ", wiek=" + wiek +
                '}';
    }

}
