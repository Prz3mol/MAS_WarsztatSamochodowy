package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WykorzystanieCzesci implements Serializable {

    private int zuzytaIlosc;
    private double aktualnaCena;

    private ZlecenieNaprawy zlecenieNaprawy;
    private CzescZamienna czescZamienna;

    private static List<WykorzystanieCzesci> ekstensja = new ArrayList<>();

    public WykorzystanieCzesci(ZlecenieNaprawy zlecenie, CzescZamienna czesc, int zuzytaIlosc) {
        if (zlecenie == null || czesc == null) {
            throw new IllegalArgumentException("Klasa asocjacyjna wymaga obu połączonych obiektów!");
        }

        this.zlecenieNaprawy = zlecenie;
        this.czescZamienna = czesc;

        setZuzytaIlosc(zuzytaIlosc);

        setAktualnaCena(czesc.getCenaJednostkowa());

        zlecenie.addWykorzystaneCzesci(this);
        czesc.addWykorzystanieCzesci(this);

        ekstensja.add(this);
    }

    public static List<WykorzystanieCzesci> getEkstensja() {
        return Collections.unmodifiableList(ekstensja);
    }

    public static void setEkstensja(List<WykorzystanieCzesci> nowaEkstensja) {
        ekstensja = nowaEkstensja;
    }

    public int getZuzytaIlosc() { return zuzytaIlosc; }

    public void setZuzytaIlosc(int zuzytaIlosc) {
        if (zuzytaIlosc <= 0) {
            throw new IllegalArgumentException("Zużyta ilość części musi być większa od zera. Podano: " + zuzytaIlosc);
        }
        this.zuzytaIlosc = zuzytaIlosc;
    }

    public double getAktualnaCena() { return aktualnaCena; }

    public void setAktualnaCena(double aktualnaCena) {
        if (aktualnaCena < 0) {
            throw new IllegalArgumentException("Zapamiętana cena części nie może być ujemna. Podano: " + aktualnaCena);
        }
        this.aktualnaCena = aktualnaCena;
    }

    public ZlecenieNaprawy getZlecenieNaprawy() { return zlecenieNaprawy; }

    public CzescZamienna getCzescZamienna() { return czescZamienna; }


    public double getWartoscPozycji() {
        return zuzytaIlosc * aktualnaCena;
    }

    public static void usunZ_Ekstensji(WykorzystanieCzesci wc) {
        ekstensja.remove(wc);
    }

    public void usunPowiazanie() {
        ZlecenieNaprawy stareZlecenie = this.zlecenieNaprawy;
        CzescZamienna staraCzesc = this.czescZamienna;

        this.zlecenieNaprawy = null;
        this.czescZamienna = null;

        if (stareZlecenie != null) {
            stareZlecenie.usunWykorzystanaCzesc(this);
        }

        if (staraCzesc != null) {
            staraCzesc.usunWykorzystanieCzesci(this);
        }

        ekstensja.remove(this);
    }


    @Override
    public String toString() {
        return czescZamienna.getNazwa() + " (x" + zuzytaIlosc + ") - " + String.format("%.2f", getWartoscPozycji()) + " zł";
    }
}