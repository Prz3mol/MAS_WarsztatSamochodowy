package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CzynnoscSerwisowa implements Serializable {

    private String nazwa;
    private double przewidywanyCzasPracy;
    private double kosztRobocizny;
    private Mechanik mechanik;
    private ZlecenieNaprawy zlecenieNaprawy;

    private static List<CzynnoscSerwisowa> ekstensja = new ArrayList<>();

    public CzynnoscSerwisowa(ZlecenieNaprawy zlecenie, String nazwa, double przewidywanyCzasPracy, double kosztRobocizny) {
        if (zlecenie == null) {
            throw new IllegalArgumentException("Czynność serwisowa nie może istnieć bez przypisanego zlecenia!");
        }
        this.zlecenieNaprawy = zlecenie;

        setNazwa(nazwa);
        setPrzewidywanyCzasPracy(przewidywanyCzasPracy);
        setKosztRobocizny(kosztRobocizny);

        zlecenie.addCzynnoscSerwisowaQualif(this);

        ekstensja.add(this);
    }

    public static void usunZ_Ekstensji(CzynnoscSerwisowa czynnosc) {
        ekstensja.remove(czynnosc);
    }

    public static List<CzynnoscSerwisowa> getEkstensja() {
        return Collections.unmodifiableList(ekstensja);
    }

    public static void setEkstensja(List<CzynnoscSerwisowa> nowaEkstensja) {
        ekstensja = nowaEkstensja;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        if (nazwa == null || nazwa.trim().isEmpty()) {
            throw new IllegalArgumentException("Nazwa czynności serwisowej nie może być pusta.");
        }
        this.nazwa = nazwa.trim();
    }

    public double getPrzewidywanyCzasPracy() {
        return przewidywanyCzasPracy;
    }

    public void setPrzewidywanyCzasPracy(double przewidywanyCzasPracy) {
        if (przewidywanyCzasPracy <= 0) {
            throw new IllegalArgumentException("Przewidywany czas pracy musi być większy od zera. Podano: " + przewidywanyCzasPracy);
        }
        this.przewidywanyCzasPracy = przewidywanyCzasPracy;
    }

    public double getKosztRobocizny() {
        return kosztRobocizny;
    }

    public void setKosztRobocizny(double kosztRobocizny) {
        if (kosztRobocizny < 0) {
            throw new IllegalArgumentException("Koszt robocizny nie może być ujemny. Podano: " + kosztRobocizny);
        }
        this.kosztRobocizny = kosztRobocizny;
    }

    public ZlecenieNaprawy getZlecenieNaprawy() {
        return zlecenieNaprawy;
    }

    public Mechanik getMechanik() {
        return mechanik;
    }
    public void setMechanik(Mechanik nowyMechanik) {
        if (this.mechanik != nowyMechanik) {
            Mechanik staryMechanik = this.mechanik;
            this.mechanik = nowyMechanik;

            if (staryMechanik != null) {
                staryMechanik.usunCzynnosc(this);
            }
            if (nowyMechanik != null) {
                nowyMechanik.dodajCzynnosc(this);
            }
        }
    }
    @Override
    public String toString() {
        return nazwa + " (" + kosztRobocizny + " zł)";
    }
}