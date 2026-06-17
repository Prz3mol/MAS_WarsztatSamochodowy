package org.example.maswarsztatsamochodowy.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mechanik extends RolaPracownika {

    private double stawkaGodzinowa;
    private double przepracowaneGodziny;
    private List<Specjalizacja> specjalizacje = new ArrayList<>();
    private List<CzynnoscSerwisowa> czynnosciSerwisowe = new ArrayList<>();

    public Mechanik(Pracownik pracownik, double stawkaGodzinowa) {
        super(pracownik);
        setStawkaGodzinowa(stawkaGodzinowa);
        setPrzepracowaneGodziny(0);

        pracownik.dodajRole(this);
    }

    public void dodajSpecjalizacje(Specjalizacja specjalizacja) {
        if (specjalizacja == null) {
            throw new IllegalArgumentException("Specjalizacja nie może być nullem!");
        }
        if (!this.specjalizacje.contains(specjalizacja)) {
            this.specjalizacje.add(specjalizacja);
            specjalizacja.dodajMechanika(this);
        }
    }

    public void usunSpecjalizacje(Specjalizacja specjalizacja) {
        if (this.specjalizacje.contains(specjalizacja)) {
            this.specjalizacje.remove(specjalizacja);
            specjalizacja.usunMechanika(this);
        }
    }

    public List<Specjalizacja> getSpecjalizacje() {
        return Collections.unmodifiableList(specjalizacje);
    }

    @Override
    public double obliczWynagrodzenie() {
        return stawkaGodzinowa * przepracowaneGodziny;
    }

    public double getStawkaGodzinowa() {
        return stawkaGodzinowa;
    }

    public void setStawkaGodzinowa(double stawkaGodzinowa) {
        if (stawkaGodzinowa <= 0) {
            throw new IllegalArgumentException("Stawka godzinowa musi być większa od zera. Podano: " + stawkaGodzinowa);
        }
        this.stawkaGodzinowa = stawkaGodzinowa;
    }

    public double getPrzepracowaneGodziny() { return przepracowaneGodziny; }
    public void setPrzepracowaneGodziny(double przepracowaneGodziny) {
        if (przepracowaneGodziny < 0) {
            throw new IllegalArgumentException("Liczba przepracowanych godzin nie może być ujemna. Podano: " + przepracowaneGodziny);
        }
        this.przepracowaneGodziny = przepracowaneGodziny;
    }

    public void dodajCzynnosc(CzynnoscSerwisowa czynnosc) {
        if (czynnosc == null) {
            throw new IllegalArgumentException("Czynność serwisowa nie może być nullem!");
        }
        if (!this.czynnosciSerwisowe.contains(czynnosc)) {
            this.czynnosciSerwisowe.add(czynnosc);
            czynnosc.setMechanik(this);
        }
    }

    public void usunCzynnosc(CzynnoscSerwisowa czynnosc) {
        if (this.czynnosciSerwisowe.contains(czynnosc)) {
            this.czynnosciSerwisowe.remove(czynnosc);
            czynnosc.setMechanik(null);
        }
    }

    public List<CzynnoscSerwisowa> getCzynnosciSerwisowe() {
        return Collections.unmodifiableList(czynnosciSerwisowe);
    }

    @Override
    public String toString() {
        return getPracownik().getImie() + " " + getPracownik().getNazwisko() + " (Mechanik)";
    }
}