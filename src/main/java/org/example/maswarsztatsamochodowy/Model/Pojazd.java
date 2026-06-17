package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pojazd implements Serializable {

    private String nrRejestracyjny;
    private String vin;
    private String marka;
    private String model;
    private int rokProdukcji;

    private Klient wlasciciel;

    private static List<Pojazd> ekstensja = new ArrayList<>();

    public Pojazd(String nrRejestracyjny, String vin, String marka, String model, int rokProdukcji, Klient wlasciciel) {
        setNumerRejestracyjny(nrRejestracyjny);
        setVin(vin);;
        this.marka = marka;
        this.model = model;
        setRokProdukcji(rokProdukcji);

        setWlasciciel(wlasciciel);
        ekstensja.add(this);
    }

    public void setWlasciciel(Klient nowyWlasciciel) {
        if (this.wlasciciel != nowyWlasciciel) {
            if (this.wlasciciel != null) {
                this.wlasciciel.usunPojazd(this);
            }
            this.wlasciciel = nowyWlasciciel;
            if (nowyWlasciciel != null) {
                nowyWlasciciel.dodajPojazd(this);
            }
        }
    }

    public Klient getWlasciciel() { return wlasciciel; }

    public static List<Pojazd> getEkstensja() { return Collections.unmodifiableList(ekstensja); }
    public static void setEkstensja(List<Pojazd> nowaEkstensja) { ekstensja = nowaEkstensja; }

    public String getNrRejestracyjny() { return nrRejestracyjny; }
    public String getVin() { return vin; }
    public String getMarka() { return marka; }
    public String getModel() { return model; }
    public int getRokProdukcji() { return rokProdukcji; }

    public void setRokProdukcji(int rokProdukcji) {
        int obecnyRok = java.time.LocalDate.now().getYear();
        if (rokProdukcji < 1900 || rokProdukcji > obecnyRok) {
            throw new IllegalArgumentException("Nieprawidłowy rok produkcji pojazdu: " + rokProdukcji);
        }
        this.rokProdukcji = rokProdukcji;
    }

    public void setNumerRejestracyjny(String numerRejestracyjny) {
        if (numerRejestracyjny == null || numerRejestracyjny.isEmpty()) {
            throw new IllegalArgumentException("Numer rejestracyjny nie moze byc pusty");
        }
        this.nrRejestracyjny = numerRejestracyjny;
    }

    public void setVin(String vin) {
        if (vin == null || vin.isEmpty()) {
            throw new IllegalArgumentException("Numer rejestracyjny nie moze byc pusty");
        }
        this.vin = vin;
    }

    @Override
    public String toString() {
        return marka + " " + model + " [" + nrRejestracyjny + "]";
    }
}