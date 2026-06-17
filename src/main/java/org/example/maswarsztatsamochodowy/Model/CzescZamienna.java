package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CzescZamienna implements Serializable {

    private String nazwa;
    private String numerKatalogowy;
    private double cenaJednostkowa;
    private int stanMagazynowy;

    private static List<CzescZamienna> ekstensja = new ArrayList<>();

    private List<WykorzystanieCzesci> wykorzystaniaCzesci = new ArrayList<>();

    public CzescZamienna(String nazwa, String numerKatalogowy, double cenaJednostkowa, int stanMagazynowy) {
        setNazwa(nazwa);
        setNumerKatalogowy(numerKatalogowy);
        setCenaJednostkowa(cenaJednostkowa);
        setStanMagazynowy(stanMagazynowy);

        ekstensja.add(this);
    }

    public void addWykorzystanieCzesci(WykorzystanieCzesci wc) {
        if (!wykorzystaniaCzesci.contains(wc)) {
            wykorzystaniaCzesci.add(wc);
        }
    }

    public List<WykorzystanieCzesci> getWykorzystaniaCzesci() {
        return Collections.unmodifiableList(wykorzystaniaCzesci);
    }

    public static List<CzescZamienna> getEkstensja() {
        return Collections.unmodifiableList(ekstensja);
    }

    public static void setEkstensja(List<CzescZamienna> nowaEkstensja) {
        ekstensja = nowaEkstensja;
    }

    public String getNazwa() { return nazwa; }

    public void setNazwa(String nazwa) {
        if (nazwa == null || nazwa.trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwa części zamiennej nie może być pusta.");
        }
        this.nazwa = nazwa.trim();
    }

    public String getNumerKatalogowy() { return numerKatalogowy; }

    public void setNumerKatalogowy(String numerKatalogowy) {
        if (numerKatalogowy == null || numerKatalogowy.trim().isEmpty()) {
            throw new IllegalArgumentException("Numer katalogowy nie może być pusty.");
        }
        this.numerKatalogowy = numerKatalogowy.trim();
    }

    public double getCenaJednostkowa() { return cenaJednostkowa; }

    public void setCenaJednostkowa(double cenaJednostkowa) {
        if (cenaJednostkowa < 0) {
            throw new IllegalArgumentException("Cena jednostkowa części nie może być ujemna. Podano: " + cenaJednostkowa);
        }
        this.cenaJednostkowa = cenaJednostkowa;
    }

    public int getStanMagazynowy() { return stanMagazynowy; }

    public void setStanMagazynowy(int stanMagazynowy) {
        if (stanMagazynowy < 0) {
            throw new IllegalArgumentException("Stan magazynowy nie może być ujemny. Podano: " + stanMagazynowy);
        }
        this.stanMagazynowy = stanMagazynowy;
    }

    public void usunWykorzystanieCzesci(WykorzystanieCzesci wc) {
        if (this.wykorzystaniaCzesci.contains(wc)) {
            this.wykorzystaniaCzesci.remove(wc);
        }
    }


    @Override
    public String toString() {
        return nazwa + " (" + numerKatalogowy + ") - " + cenaJednostkowa + " zł";
    }
}