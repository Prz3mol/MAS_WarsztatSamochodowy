package org.example.maswarsztatsamochodowy.Model;

import org.example.maswarsztatsamochodowy.Model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Ekstensja {

    private static final String PLIK_DANYCH = "baza_warsztatu.dat";

    public static void zapiszDane() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PLIK_DANYCH))) {
            oos.writeObject(Klient.getEkstensja());
            oos.writeObject(Pojazd.getEkstensja());
            oos.writeObject(ZlecenieNaprawy.getEkstensja());
            oos.writeObject(CzynnoscSerwisowa.getEkstensja());
            oos.writeObject(CzescZamienna.getEkstensja());
            oos.writeObject(WykorzystanieCzesci.getEkstensja());
            oos.writeObject(Pracownik.getEkstensja());
            oos.writeObject(Specjalizacja.getEkstensja());

            System.out.println("Zapisano dane do pliku pomyślnie!");
        } catch (IOException e) {
            System.err.println("Błąd zapisu danych: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void wczytajDane() {
        File plik = new File(PLIK_DANYCH);
        if (!plik.exists()) {
            System.out.println("Plik z danymi nie istnieje - start z pustą bazą.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(PLIK_DANYCH))) {
            Klient.setEkstensja(new ArrayList<>((List<Klient>) ois.readObject()));
            Pojazd.setEkstensja(new ArrayList<>((List<Pojazd>) ois.readObject()));
            ZlecenieNaprawy.setEkstensja(new ArrayList<>((List<ZlecenieNaprawy>) ois.readObject()));
            CzynnoscSerwisowa.setEkstensja(new ArrayList<>((List<CzynnoscSerwisowa>) ois.readObject()));
            CzescZamienna.setEkstensja(new ArrayList<>((List<CzescZamienna>) ois.readObject()));
            WykorzystanieCzesci.setEkstensja(new ArrayList<>((List<WykorzystanieCzesci>) ois.readObject()));
            Pracownik.setEkstensja(new ArrayList<>((List<Pracownik>) ois.readObject()));
            Specjalizacja.setEkstensja(new ArrayList<>((List<Specjalizacja>) ois.readObject()));

            System.out.println("Wczytano dane z pliku pomyślnie!");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Błąd wczytywania danych: " + e.getMessage());
        }
    }
}