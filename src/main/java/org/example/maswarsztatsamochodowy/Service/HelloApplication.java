package org.example.maswarsztatsamochodowy.Service;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.maswarsztatsamochodowy.Model.Ekstensja;

import java.io.IOException;

import org.example.maswarsztatsamochodowy.Model.*;
import java.time.LocalDate;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Ekstensja.wczytajDane();

        if (ZlecenieNaprawy.getEkstensja().isEmpty()) {
            wygenerujTestoweDane();
        }

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1600, 900);
        stage.setTitle("Autoryzowany Warsztat Samochodowy");
        stage.setScene(scene);
        stage.setMaximized(false);
        stage.setOnCloseRequest(e -> Ekstensja.zapiszDane());

        stage.show();
    }

    private void wygenerujTestoweDane() {

        Klient k1 = new Klient("Jan", "Kowalski", "501-202-303", "jan@kowalski.pl");
        Klient k2 = new Klient("Anna", "Nowak", "604-303-404", null);


        Pojazd p1 = new Pojazd("WI-7777X", "VIN1234567890AAAA", "Audi", "A4", 2018, k1);
        Pojazd p2 = new Pojazd("WI-8888Y", "VIN9876543210BBBB", "Skoda", "Octavia", 2020, k1);
        Pojazd p3 = new Pojazd("PO-12345", "VIN5555555555CCCC", "Ford", "Focus", 2015, k2);

        Pracownik pracownikDoradca = new Pracownik("Janusz", "Nosacz", "70010198765", LocalDate.of(2010, 1, 1));
        new DoradcaSerwisowy(pracownikDoradca, 4000.0, 1500.0); // podstawa, premia

        Pracownik pracownik1 = new Pracownik("Mariusz", "Pudzianowski", "80010112345", LocalDate.of(2015, 5, 10));
        new Mechanik(pracownik1, 45.50);

        Pracownik pracownik2 = new Pracownik("Krzysztof", "Jarzyna", "85052054321", LocalDate.of(2018, 11, 20));
        new Mechanik(pracownik2, 50.00);

        ZlecenieNaprawy z1 = new ZlecenieNaprawy(LocalDate.now().minusDays(2), StatusZlecenia.W_TRAKCIE, p1, pracownikDoradca, "Wymiana oleju silnikowego i filtrów");
        ZlecenieNaprawy z2 = new ZlecenieNaprawy(LocalDate.now().minusDays(1), StatusZlecenia.NOWE, p2, pracownikDoradca, "Wymiana paska rozrządu");
        ZlecenieNaprawy z3 = new ZlecenieNaprawy(LocalDate.now(), StatusZlecenia.NOWE, p1, pracownikDoradca, "Diagnoza usterek układu hamulcowego");

        z1.setMechanik(pracownik1);

        new CzynnoscSerwisowa(z1, "Wymiana oleju silnikowego i filtrów", 1.0, 150.0);
        new CzynnoscSerwisowa(z1, "Klimatyzacja - serwis i odgrzybianie", 1.5, 200.0);
        new CzynnoscSerwisowa(z2, "Wymiana paska rozrządu wraz z pompą", 4.0, 750.0);
        new CzynnoscSerwisowa(z3, "Wymiana klocków hamulcowych przód", 1.2, 180.0);

        CzescZamienna olej = new CzescZamienna("Olej Motul 5W30 4L", "MOT-5W30", 180.0, 30);
        CzescZamienna filtrO = new CzescZamienna("Filtr Oleju Filtron", "OP-520", 35.0, 15);
        CzescZamienna rozrzad = new CzescZamienna("Zestaw Rozrządu INA", "INA-4432", 420.0, 5);

        new CzynnoscKatalogowa("Wymiana oleju silnikowego i filtrów", 1.0, 150.0);
        new CzynnoscKatalogowa("Klimatyzacja - serwis i odgrzybianie", 1.5, 200.0);
        new CzynnoscKatalogowa("Wymiana klocków hamulcowych przód", 1.2, 180.0);
        new CzynnoscKatalogowa("Wymiana paska rozrządu wraz z pompą", 4.0, 750.0);
        new CzynnoscKatalogowa("Diagnostyka komputerowa OBD", 0.5, 100.0);

        new WykorzystanieCzesci(z1, olej, 1);
        new WykorzystanieCzesci(z1, filtrO, 1);
        new WykorzystanieCzesci(z2, rozrzad, 1);
    }

}