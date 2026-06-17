package org.example.maswarsztatsamochodowy.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Specjalizacja {
    private String nazwaSpecjalizacji;
    private String opis;
    private List<Mechanik> mechanicy = new ArrayList<>();
    private static List<Specjalizacja> ekstensja = new ArrayList<>();

    public Specjalizacja(String nazwaSpecjalizacji, String opis) {
        setNazwaSpecjalizacji(nazwaSpecjalizacji);
        setOpis(opis);
        ekstensja.add(this);
    }

    public void dodajMechanika(Mechanik mechanik) {
        if (mechanik == null) {
            throw new IllegalArgumentException("Mechanik nie może być nullem!");
        }
        if (!this.mechanicy.contains(mechanik)) {
            this.mechanicy.add(mechanik);
            mechanik.dodajSpecjalizacje(this);
        }
    }

    public void usunMechanika(Mechanik mechanik) {
        if (this.mechanicy.contains(mechanik)) {
            this.mechanicy.remove(mechanik);
            mechanik.usunSpecjalizacje(this);
        }
    }
    public static List<Specjalizacja> getEkstensja() {
        return Collections.unmodifiableList(ekstensja);
    }

    public static void setEkstensja(List<Specjalizacja> nowaEkstensja) {
        ekstensja = nowaEkstensja;
    }

    public static void usunZ_Ekstensji(Specjalizacja s) {
        for (Mechanik m : new ArrayList<>(s.mechanicy)) {
            s.usunMechanika(m);
        }
        ekstensja.remove(s);
    }

    public String getNazwaSpecjalizacji() { return nazwaSpecjalizacji; }
    public void setNazwaSpecjalizacji(String nazwaSpecjalizacji) {
        if (nazwaSpecjalizacji == null || nazwaSpecjalizacji.trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwa specjalizacji nie może być pusta.");
        }
        this.nazwaSpecjalizacji = nazwaSpecjalizacji.trim();
    }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public List<Mechanik> getMechanicy() {
        return Collections.unmodifiableList(mechanicy);
    }

    @Override
    public String toString() {
        return nazwaSpecjalizacji;
    }
}
