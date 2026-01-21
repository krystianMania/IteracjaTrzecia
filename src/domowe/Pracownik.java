package domowe;

import java.util.Objects;

public class Pracownik {
    private String imie;
    private String nazwisko;
    private String firma;

    public Pracownik(String imie, String nazwisko, String firma) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.firma = firma;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public String getFirma() {
        return firma;
    }

    public void setFirma(String firma) {
        this.firma = firma;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pracownik pracownik = (Pracownik) o;
        return Objects.equals(imie, pracownik.imie) && Objects.equals(nazwisko, pracownik.nazwisko) && Objects.equals(firma, pracownik.firma);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imie, nazwisko, firma);
    }

    @Override
    public String toString() {
        return "Pracownik{" +
                "imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", firma='" + firma + '\'' +
                '}';
    }
}
