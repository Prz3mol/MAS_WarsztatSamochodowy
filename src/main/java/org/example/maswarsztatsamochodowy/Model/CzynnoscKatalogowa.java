package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CzynnoscKatalogowa implements Serializable {
    private String nazwa;
    private double czasPracy;
    private double kosztRobocizny;

    private static List<CzynnoscKatalogowa> ekstensja = new ArrayList<>();

    public CzynnoscKatalogowa(String nazwa, double czasPracy, double kosztRobocizny) {
        this.nazwa = nazwa;
        this.czasPracy = czasPracy;
        this.kosztRobocizny = kosztRobocizny;
        ekstensja.add(this);
    }

    public static List<CzynnoscKatalogowa> getEkstensja() {
        return Collections.unmodifiableList(ekstensja);
    }

    public static void usunZ_Ekstensji(CzynnoscKatalogowa ck) {
        ekstensja.remove(ck);
    }

    // Gettery są absolutnie wymagane dla TableView!
    public String getNazwa() { return nazwa; }
    public void setNazwa(String nazwa) { this.nazwa = nazwa; }

    public double getCzasPracy() { return czasPracy; }
    public void setCzasPracy(double czasPracy) { this.czasPracy = czasPracy; }

    public double getKosztRobocizny() { return kosztRobocizny; }
    public void setKosztRobocizny(double kosztRobocizny) { this.kosztRobocizny = kosztRobocizny; }

    @Override
    public String toString() {
        return nazwa + " (" + kosztRobocizny + " zł)";
    }
}