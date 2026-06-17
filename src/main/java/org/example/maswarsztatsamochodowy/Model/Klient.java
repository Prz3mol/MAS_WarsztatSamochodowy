package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Klient implements Serializable {

    private String imie;
    private String nazwisko;
    private String numerTelefonu;
    private String email;


    private List<Pojazd> pojazdy = new ArrayList<>();

    private static List<Klient> ekstensja = new ArrayList<>();

    public Klient(String imie, String nazwisko, String numerTelefonu, String email) {
        setImie(imie);
        setNazwisko(nazwisko);
        setNumerTelefonu(numerTelefonu);
        setEmail(email);

        ekstensja.add(this);
    }

    public void dodajPojazd(Pojazd pojazd) {
        if (!pojazdy.contains(pojazd)) {
            pojazdy.add(pojazd);

            pojazd.setWlasciciel(this);
        }
    }

    public void usunPojazd(Pojazd pojazd) {
        if (pojazdy.contains(pojazd)) {
            pojazdy.remove(pojazd);
            pojazd.setWlasciciel(null);
        }
    }

    public List<Pojazd> getPojazdy() {
        return Collections.unmodifiableList(pojazdy);
    }

    public boolean isKlientStaly() {
        return pojazdy.size() > 1;
    }

    public static List<Klient> getEkstensja() { return Collections.unmodifiableList(ekstensja); }
    public static void setEkstensja(List<Klient> nowaEkstensja) { ekstensja = nowaEkstensja; }

    public String getImie() { return imie; }

    public void setImie(String imie) {
        if (imie == null || imie.trim().isEmpty()) {
            throw new IllegalArgumentException("Imię klienta nie może być puste.");
        }
        this.imie = imie.trim();
    }

    public String getNazwisko() { return nazwisko; }

    public void setNazwisko(String nazwisko) {
        if (nazwisko == null || nazwisko.trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwisko klienta nie może być puste.");
        }
        this.nazwisko = nazwisko.trim();
    }

    public String getNumerTelefonu() { return numerTelefonu; }

    public void setNumerTelefonu(String numerTelefonu) {
        if (numerTelefonu == null || numerTelefonu.trim().isEmpty()) {
            throw new IllegalArgumentException("Numer telefonu klienta nie może być pusty.");
        }
        String czystyNumer = numerTelefonu.replaceAll("[\\s\\-]", "");

        if (!czystyNumer.matches("^\\+?\\d{9,15}$")) {
            throw new IllegalArgumentException("Nieprawidłowy format numeru telefonu: " + numerTelefonu);
        }
        this.numerTelefonu = numerTelefonu.trim();
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            this.email = null;
        } else {
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                throw new IllegalArgumentException("Nieprawidłowy format adresu e-mail: " + email);
            }
            this.email = email.trim();
        }
    }

    @Override
    public String toString() {
        return imie + " " + nazwisko + " (" + numerTelefonu + ")";
    }
}