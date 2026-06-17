package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pracownik implements Serializable {

    private String imie;
    private String nazwisko;
    private String pesel;
    private LocalDate dataZatrudnienia;

    private List<RolaPracownika> role = new ArrayList<>();

    private static List<Pracownik> ekstensja = new ArrayList<>();

    public Pracownik(String imie, String nazwisko, String pesel, LocalDate dataZatrudnienia) {
        setImie(imie);
        setNazwisko(nazwisko);
        setPesel(pesel);
        setDataZatrudnienia(dataZatrudnienia);

        ekstensja.add(this);
    }
    public void dodajRole(RolaPracownika rola) {
        if (!role.contains(rola)) {
            role.add(rola);
        }
    }

    public boolean maRole(Class<? extends RolaPracownika> typRoli) {
        return role.stream().anyMatch(r -> r.getClass().equals(typRoli));
    }

    public double getCalkowiteWynagrodzenie() {
        double suma = 0;
        for (RolaPracownika rola : role) {
            suma += rola.obliczWynagrodzenie();
        }
        return suma;
    }


    public static List<Pracownik> getEkstensja() {
        return Collections.unmodifiableList(ekstensja);
    }

    public static void setEkstensja(List<Pracownik> nowaEkstensja) {
        ekstensja = nowaEkstensja;
    }


    public String getImie() { return imie; }

    public void setImie(String imie) {
        if (imie == null || imie.trim().isEmpty()) {
            throw new IllegalArgumentException("Imię pracownika nie może być puste.");
        }
        this.imie = imie.trim();
    }

    public String getNazwisko() { return nazwisko; }

    public void setNazwisko(String nazwisko) {
        if (nazwisko == null || nazwisko.trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwisko pracownika nie może być puste.");
        }
        this.nazwisko = nazwisko.trim();
    }

    public String getPesel() { return pesel; }

    public void setPesel(String pesel) {
        if (pesel == null || !pesel.matches("^\\d{11}$")) {
            throw new IllegalArgumentException("Nieprawidłowy PESEL pracownika: " + pesel + ". PESEL musi składać się z 11 cyfr.");
        }
        this.pesel = pesel;
    }

    public LocalDate getDataZatrudnienia() { return dataZatrudnienia; }

    public void setDataZatrudnienia(LocalDate dataZatrudnienia) {
        if (dataZatrudnienia == null) {
            throw new IllegalArgumentException("Data zatrudnienia nie może być pusta.");
        }
        if (dataZatrudnienia.isBefore(LocalDate.of(1990, 1, 1))) {
            throw new IllegalArgumentException("Data zatrudnienia jest zła, warsztat wtedy jeszcze nie istniał!");
        }
        this.dataZatrudnienia = dataZatrudnienia;
    }

    @Override
    public String toString() {
        return imie + " " + nazwisko + " (PESEL: " + pesel + ")";
    }
}