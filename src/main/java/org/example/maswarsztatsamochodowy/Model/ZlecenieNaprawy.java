package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ZlecenieNaprawy implements Serializable {

    private LocalDate dataPrzyjecia;
    private StatusZlecenia statusZlecenia;
    private LocalDate dataZakonczeniaNaprawy;
    private Pojazd pojazd;
    private Pracownik mechanik;
    private Pracownik doradcaSerwisowy;

    private List<WykorzystanieCzesci> wykorzystaneCzesci = new ArrayList<>();
    private List<CzynnoscSerwisowa> czynnosciSerwisowe = new ArrayList<>();

    private static List<ZlecenieNaprawy> ekstensja = new ArrayList<>();


    public ZlecenieNaprawy(LocalDate dataPrzyjecia, StatusZlecenia statusZlecenia, Pojazd pojazd, Pracownik doradcaSerwisowy, String pierwszaCzynnosc) {
        setDataPrzyjecia(dataPrzyjecia);
        setStatusZlecenia(statusZlecenia);
        setPojazd(pojazd);
        setDoradcaSerwisowy(doradcaSerwisowy);

        if (pierwszaCzynnosc == null || pierwszaCzynnosc.trim().isEmpty()) {
            pierwszaCzynnosc = "Wstępna weryfikacja pojazdu";
        }

        new CzynnoscSerwisowa(this, pierwszaCzynnosc, 1.0, 100.0);

        ekstensja.add(this);
    }

    public Pojazd getPojazd() { return pojazd; }

    public void setPojazd(Pojazd pojazd) {
        if (pojazd == null) {
            throw new IllegalArgumentException("Zlecenie naprawy musi mieć przypisany pojazd!");
        }
        this.pojazd = pojazd;
    }

    public static List<ZlecenieNaprawy> getEkstensja() { return Collections.unmodifiableList(ekstensja); }
    public static void setEkstensja(List<ZlecenieNaprawy> nowaEkstensja) { ekstensja = nowaEkstensja; }

    public LocalDate getDataPrzyjecia() { return dataPrzyjecia; }

    public void setDataPrzyjecia(LocalDate dataPrzyjecia) {
        if (dataPrzyjecia == null) {
            throw new IllegalArgumentException("Data przyjęcia zlecenia nie może być pusta.");
        }
        this.dataPrzyjecia = dataPrzyjecia;
    }

    public StatusZlecenia getStatusZlecenia() { return statusZlecenia; }

    public void setStatusZlecenia(StatusZlecenia statusZlecenia) {
        if (statusZlecenia == null) {
            throw new IllegalArgumentException("Status zlecenia nie może być pusty.");
        }
        this.statusZlecenia = statusZlecenia;
    }

    public LocalDate getDataZakonczeniaNaprawy() { return dataZakonczeniaNaprawy; }

    public void setDataZakonczeniaNaprawy(LocalDate dataZakonczeniaNaprawy) {
        if (dataZakonczeniaNaprawy != null && this.dataPrzyjecia != null) {
            if (dataZakonczeniaNaprawy.isBefore(this.dataPrzyjecia)) {
                throw new IllegalArgumentException("Data zakończenia naprawy nie może być wcześniejsza niż data przyjęcia!");
            }
        }
        this.dataZakonczeniaNaprawy = dataZakonczeniaNaprawy;
    }

    public void addCzynnoscSerwisowaQualif(CzynnoscSerwisowa czynnosc) {
        if (!this.czynnosciSerwisowe.contains(czynnosc)) {
            this.czynnosciSerwisowe.add(czynnosc);
        }
    }

    public List<CzynnoscSerwisowa> getCzynnosciSerwisowe() { return Collections.unmodifiableList(czynnosciSerwisowe); }

    public void usunZlecenie() {
        for (CzynnoscSerwisowa czynnosc : new ArrayList<>(czynnosciSerwisowe)) {
            CzynnoscSerwisowa.usunZ_Ekstensji(czynnosc);
        }
        this.czynnosciSerwisowe.clear();
        ekstensja.remove(this);
    }

    public double getKosztRobociznyCalkowity() {
        double suma = 0;
        for (CzynnoscSerwisowa czynnosc : czynnosciSerwisowe) {
            suma += czynnosc.getKosztRobocizny();
        }
        return suma;
    }

    public void addWykorzystaneCzesci(WykorzystanieCzesci wc) {
        if (!this.wykorzystaneCzesci.contains(wc)) {
            this.wykorzystaneCzesci.add(wc);
        }
    }

    public List<WykorzystanieCzesci> getWykorzystaneCzesci() { return Collections.unmodifiableList(wykorzystaneCzesci); }

    public double getSzacowanyKosztCalkowity() {
        double sumaCzynnosci = getKosztRobociznyCalkowity();
        double sumaCzesci = 0;
        for (WykorzystanieCzesci wc : wykorzystaneCzesci) {
            sumaCzesci += wc.getWartoscPozycji();
        }
        return sumaCzynnosci + sumaCzesci;
    }

    public void usunCzynnosc(CzynnoscSerwisowa czynnosc) {
        this.czynnosciSerwisowe.remove(czynnosc);
        CzynnoscSerwisowa.usunZ_Ekstensji(czynnosc);
    }

    public void usunWykorzystanaCzesc(WykorzystanieCzesci wc) {
        if (this.wykorzystaneCzesci.contains(wc)) {
            wc.usunPowiazanie();
            this.wykorzystaneCzesci.remove(wc);
        }
    }

    public Pracownik getMechanik() {
        return mechanik;
    }

    public void setMechanik(Pracownik mechanik) {
        if (mechanik != null && !mechanik.maRole(Mechanik.class)) {
            throw new IllegalArgumentException("Błąd: Pracownik " + mechanik.getImie() + " " + mechanik.getNazwisko() + " nie posiada uprawnień / roli Mechanika!");
        }
        this.mechanik = mechanik;
    }


    public void zniszczZlecenie() {
        for (CzynnoscSerwisowa czynnosc : new ArrayList<>(czynnosciSerwisowe)) {
            CzynnoscSerwisowa.usunZ_Ekstensji(czynnosc);
        }
        czynnosciSerwisowe.clear();

        for (WykorzystanieCzesci wc : new ArrayList<>(wykorzystaneCzesci)) {
            wc.usunPowiazanie();
        }
        wykorzystaneCzesci.clear();

        ekstensja.remove(this);
    }

    public Pracownik getDoradcaSerwisowy() {
        return doradcaSerwisowy;
    }

    public void setDoradcaSerwisowy(Pracownik doradca) {
        if (doradca == null) {
            throw new IllegalArgumentException("Zlecenie naprawy musi mieć przypisanego doradcę serwisowego!");
        }
        if (!doradca.maRole(DoradcaSerwisowy.class)) {
            throw new IllegalArgumentException("Błąd: Pracownik " + doradca.getImie() + " " + doradca.getNazwisko() + " nie posiada roli Doradcy Serwisowego!");
        }
        this.doradcaSerwisowy = doradca;
    }

    @Override
    public String toString() {
        return "Zlecenie z: " + dataPrzyjecia + " | Status: " + statusZlecenia.toString();
    }
}