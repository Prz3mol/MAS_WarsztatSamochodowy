package org.example.maswarsztatsamochodowy.Controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.maswarsztatsamochodowy.Model.*;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class WarsztatController {
    private final java.util.Map<String, java.util.List<String>> slownikPojazdow = java.util.Map.of(
            "Audi", java.util.List.of("A3", "A4", "A6", "Q5", "Q7"),
            "BMW", java.util.List.of("Seria 3", "Seria 5", "X3", "X5"),
            "Seat", java.util.List.of("Ibiza", "Leon", "Ateca", "Tarraco"),
            "Skoda", java.util.List.of("Fabia", "Octavia", "Superb", "Kodiaq"),
            "Volkswagen", java.util.List.of("Golf", "Passat", "Tiguan", "Polo")
    );

    @FXML private ListView<ZlecenieNaprawy> listaZlecen;
    @FXML private ListView<CzynnoscSerwisowa> listaCzynnosci;
    @FXML private ListView<WykorzystanieCzesci> listaCzesci;

    @FXML private Label labelPojazd;
    @FXML private Label labelKlient;
    @FXML private Label labelVin;
    @FXML private Label labelStatus;
    @FXML private Label labelKoszty;

    @FXML private Button btnZmienStatus;

    @FXML private Label labelMechanik;
    @FXML private Button btnPrzypiszMechanika;
    @FXML private TableView<CzynnoscKatalogowa> tabelaKatalogu;
    @FXML private TableColumn<CzynnoscKatalogowa, String> kolumnaNazwaKatalog;
    @FXML private TableColumn<CzynnoscKatalogowa, Double> kolumnaCzasKatalog;
    @FXML private TableColumn<CzynnoscKatalogowa, Double> kolumnaKosztKatalog;

    @FXML
    public void initialize() {
        listaZlecen.setItems(FXCollections.observableArrayList(ZlecenieNaprawy.getEkstensja()));

        kolumnaNazwaKatalog.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nazwa"));
        kolumnaCzasKatalog.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("czasPracy"));
        kolumnaKosztKatalog.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("kosztRobocizny"));
        tabelaKatalogu.setItems(FXCollections.observableArrayList(CzynnoscKatalogowa.getEkstensja()));

        listaZlecen.setCellFactory(param -> new javafx.scene.control.ListCell<ZlecenieNaprawy>() {
            @Override
            protected void updateItem(ZlecenieNaprawy zl, boolean empty) {
                super.updateItem(zl, empty);

                if (empty || zl == null) {
                    setText(null);
                    setGraphic(null);
                    setStyle("-fx-background-color: transparent;");
                } else {
                    javafx.scene.layout.HBox root = new javafx.scene.layout.HBox();
                    root.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
                    root.setSpacing(10);
                    root.setStyle("-fx-border-color: #45494c; -fx-border-width: 0 0 1 0; -fx-padding: 10 5 10 5;");

                    javafx.scene.layout.VBox lewaStrona = new javafx.scene.layout.VBox();
                    lewaStrona.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
                    lewaStrona.setSpacing(3);

                    Label labelNumer = new Label("📝 ZLC-" + zl.getDataPrzyjecia().getYear() + "/0" + (getIndex() + 1));
                    labelNumer.setStyle("-fx-text-fill: #a9b7c6; -fx-font-weight: bold; -fx-font-size: 14px;");

                    Label labelData = new Label(zl.getDataPrzyjecia().toString());
                    labelData.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 11px;");

                    lewaStrona.getChildren().addAll(labelNumer, labelData);

                    javafx.scene.layout.Region spacer = new javafx.scene.layout.Region();
                    javafx.scene.layout.HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

                    javafx.scene.layout.VBox prawaStrona = new javafx.scene.layout.VBox();
                    prawaStrona.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
                    prawaStrona.setSpacing(5);

                    Pojazd p = zl.getPojazd();
                    Label labelPojazd = new Label(p.getMarka() + " " + p.getModel() + " [" + p.getNrRejestracyjny() + "]");
                    labelPojazd.setStyle("-fx-text-fill: #e8e8e8; -fx-font-weight: bold; -fx-font-size: 13px;");

                    Label labelStatus = new Label(zl.getStatusZlecenia().toString().toUpperCase());
                    String statusToLower = zl.getStatusZlecenia().toString().toLowerCase();

                    if (statusToLower.contains("zakończone") || statusToLower.contains("gotowe")) {
                        labelStatus.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-padding: 3 8 3 8; -fx-background-radius: 10; -fx-font-size: 10px; -fx-font-weight: bold;");
                    } else if (statusToLower.contains("trakcie")) {
                        labelStatus.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; -fx-padding: 3 8 3 8; -fx-background-radius: 10; -fx-font-size: 10px; -fx-font-weight: bold;");
                    } else if (statusToLower.contains("anulowane")) {
                        labelStatus.setStyle("-fx-background-color: #B803FF; -fx-text-fill: white; -fx-padding: 3 8 3 8; -fx-background-radius: 10; -fx-font-size: 10px; -fx-font-weight: bold;");
                    } else {
                        labelStatus.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white; -fx-padding: 3 8 3 8; -fx-background-radius: 10; -fx-font-size: 10px; -fx-font-weight: bold;");
                    }

                    prawaStrona.getChildren().addAll(labelPojazd, labelStatus);

                    root.getChildren().addAll(lewaStrona, spacer, prawaStrona);

                    setText(null);
                    setGraphic(root);
                }
            }
        });

        listaZlecen.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                odswiezWidokZlecenia(newValue);
            }
        });
    }

    private void odswiezWidokZlecenia(ZlecenieNaprawy zl) {
        Pojazd pojazd = zl.getPojazd();
        Klient klient = pojazd.getWlasciciel();

        labelPojazd.setText(pojazd.getMarka() + " " + pojazd.getModel() + " (" + pojazd.getRokProdukcji() + ")");
        labelKlient.setText(klient.getImie() + " " + klient.getNazwisko() + " [Tel: " + klient.getNumerTelefonu() + "]");
        labelVin.setText("VIN: " + pojazd.getVin() + " | Rej: " + pojazd.getNrRejestracyjny());

        String statusKlienta = klient.isKlientStaly() ? "STAŁY KLIENT (Rabat)" : "Nowy Klient";
        labelStatus.setText(zl.getStatusZlecenia().toString() + " / " + statusKlienta);

        labelStatus.setText(zl.getStatusZlecenia().toString() + " / " + statusKlienta + " | Doradca: " + zl.getDoradcaSerwisowy().getImie() + " " + zl.getDoradcaSerwisowy().getNazwisko());

        listaCzynnosci.setItems(FXCollections.observableArrayList(zl.getCzynnosciSerwisowe()));
        listaCzesci.setItems(FXCollections.observableArrayList(zl.getWykorzystaneCzesci()));

        if (zl.getMechanik() != null) {
            labelMechanik.setText(zl.getMechanik().toString());
        } else {
            labelMechanik.setText("BRAK - Oczekuje na przypisanie");
        }

        btnZmienStatus.setDisable(false);
        btnPrzypiszMechanika.setDisable(false);

        labelKoszty.setText(String.format("PODSUMOWANIE KOSZTÓW: %.2f zł", zl.getSzacowanyKosztCalkowity()));

        btnZmienStatus.setDisable(false);
    }

    @FXML
    public void handleNoweZlecenie() {
        java.util.Map<String, java.util.List<String>> slownikPojazdow = java.util.Map.of(
                "Audi", java.util.List.of("A3", "A4", "A6", "Q5", "Q7"),
                "BMW", java.util.List.of("Seria 3", "Seria 5", "X3", "X5"),
                "Seat", java.util.List.of("Ibiza", "Leon", "Ateca", "Tarraco"),
                "Skoda", java.util.List.of("Fabia", "Octavia", "Superb", "Kodiaq"),
                "Volkswagen", java.util.List.of("Golf", "Passat", "Tiguan", "Polo")
        );

        Dialog<ZlecenieNaprawy> dialog = new Dialog<>();
        dialog.setTitle("Nowe Zlecenie Serwisowe");
        dialog.setHeaderText("Wprowadź dane nowego klienta, pojazdu i zlecenia");

        ButtonType przyciskZapisz = new ButtonType("Zapisz Zlecenie", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(przyciskZapisz, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField fImie = new TextField(); fImie.setPromptText("Imię *");
        TextField fNazwisko = new TextField(); fNazwisko.setPromptText("Nazwisko *");
        TextField fTelefon = new TextField(); fTelefon.setPromptText("Numer telefonu *");

        ComboBox<String> fMarka = new ComboBox<>();
        fMarka.setPromptText("Marka *");
        fMarka.setEditable(true);

        ComboBox<String> fModel = new ComboBox<>();
        fModel.setPromptText("Model *");
        fModel.setEditable(true);

        TextField fNrRej = new TextField(); fNrRej.setPromptText("Nr Rejestracyjny *");
        TextField fVin = new TextField(); fVin.setPromptText("Numer VIN *");
        TextField fRok = new TextField(); fRok.setPromptText("Rok produkcji *");

        TextField fCzynnosc = new TextField(); fCzynnosc.setPromptText("np. Diagnoza usterki");

        Label labelBlad = new Label();
        labelBlad.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

        fMarka.getItems().addAll(slownikPojazdow.keySet());
        fMarka.getEditor().textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && slownikPojazdow.containsKey(newVal)) {
                fModel.getItems().setAll(slownikPojazdow.get(newVal));
            } else {
                fModel.getItems().clear();
            }
        });

        grid.add(new Label("--- DANE KLIENTA ---"), 0, 0, 2, 1);
        grid.add(fImie, 0, 1);
        grid.add(fNazwisko, 1, 1);
        grid.add(fTelefon, 0, 2);

        grid.add(new Label("--- DANE POJAZDU ---"), 0, 3, 2, 1);
        grid.add(fMarka, 0, 4);
        grid.add(fModel, 1, 4);
        grid.add(fRok, 0, 5);
        grid.add(fNrRej, 1, 5);
        grid.add(fVin, 0, 6, 2, 1);


        grid.add(labelBlad, 0, 9, 2, 1);
        dialog.getDialogPane().setContent(grid);

        javafx.scene.Node btnZapisz = dialog.getDialogPane().lookupButton(przyciskZapisz);
        btnZapisz.setDisable(true);

        javafx.beans.value.ChangeListener<String> walidator = (observable, oldValue, newValue) -> {
            boolean isImieOk = !fImie.getText().trim().isEmpty();
            boolean isNazwiskoOk = !fNazwisko.getText().trim().isEmpty();
            boolean isMarkaOk = !fMarka.getEditor().getText().trim().isEmpty();
            boolean isModelOk = !fModel.getEditor().getText().trim().isEmpty();
            boolean isNrRejOk = !fNrRej.getText().trim().isEmpty();
            boolean isVinOk = !fVin.getText().trim().isEmpty();

            boolean isTelefonOk = false;
            String tel = fTelefon.getText().trim();
            if (!tel.isEmpty()) {
                String czystyNumer = tel.replaceAll("[\\s\\-]", "");
                if (czystyNumer.matches("^\\+?\\d{9,15}$")) {
                    isTelefonOk = true;
                    fTelefon.setStyle(""); // OK
                } else {
                    fTelefon.setStyle("-fx-border-color: red; -fx-border-width: 2px; -fx-border-radius: 3px;");
                }
            }

            boolean isRokOk = false;
            try {
                int rok = Integer.parseInt(fRok.getText().trim());
                int obecnyRok = java.time.LocalDate.now().getYear();

                if (rok > 1900 && rok <= obecnyRok) {
                    isRokOk = true;
                    fRok.setStyle("");
                } else {
                    fRok.setStyle("-fx-border-color: red; -fx-border-width: 2px; -fx-border-radius: 3px;");
                }
            } catch (NumberFormatException e) {
                if (!fRok.getText().isEmpty()) {
                    fRok.setStyle("-fx-border-color: red; -fx-border-width: 2px; -fx-border-radius: 3px;");
                } else {
                    fRok.setStyle("");
                }
            }

            if (!fRok.getText().isEmpty() && !isRokOk) {
                labelBlad.setText("Błąd: Nieprawidłowy rok produkcji!");
            } else if (!tel.isEmpty() && !isTelefonOk) {
                labelBlad.setText("Błąd: Nieprawidłowy numer telefonu!");
            } else {
                labelBlad.setText("");
            }

            btnZapisz.setDisable(!(isImieOk && isNazwiskoOk && isTelefonOk && isMarkaOk && isModelOk && isNrRejOk && isVinOk && isRokOk));
        };

        fImie.textProperty().addListener(walidator);
        fNazwisko.textProperty().addListener(walidator);
        fTelefon.textProperty().addListener(walidator);
        fMarka.getEditor().textProperty().addListener(walidator);
        fModel.getEditor().textProperty().addListener(walidator);
        fNrRej.textProperty().addListener(walidator);
        fVin.textProperty().addListener(walidator);
        fRok.textProperty().addListener(walidator);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == przyciskZapisz) {

                Klient nowyKlient = new Klient(fImie.getText().trim(), fNazwisko.getText().trim(), fTelefon.getText().trim(), null);

                int rokProdukcji = Integer.parseInt(fRok.getText().trim());

                Pojazd nowyPojazd = new Pojazd(
                        fNrRej.getText().trim(),
                        fVin.getText().trim(),
                        fMarka.getEditor().getText().trim(),
                        fModel.getEditor().getText().trim(),
                        rokProdukcji,
                        nowyKlient
                );
                Pracownik doradcaTworzacy = Pracownik.getEkstensja().stream()
                        .filter(p -> p.maRole(DoradcaSerwisowy.class))
                        .findFirst()
                        .orElseThrow(() -> new IllegalStateException("Brak doradcy w systemie! Nie można utworzyć zlecenia."));

                String nazwaCzynnosci = fCzynnosc.getText().trim();
                ZlecenieNaprawy noweZlecenie = new ZlecenieNaprawy(java.time.LocalDate.now(), StatusZlecenia.NOWE, nowyPojazd, doradcaTworzacy, nazwaCzynnosci);

                return noweZlecenie;
            }
            return null;
        });

        Optional<ZlecenieNaprawy> rezultat = dialog.showAndWait();

        rezultat.ifPresent(zlecenie -> {
            listaZlecen.setItems(FXCollections.observableArrayList(ZlecenieNaprawy.getEkstensja()));
            listaZlecen.getSelectionModel().select(zlecenie);
        });
    }

    @FXML
    public void handleZmienStatus() {
        ZlecenieNaprawy wybraneZlecenie = listaZlecen.getSelectionModel().getSelectedItem();

        if (wybraneZlecenie == null) {
            return;
        }

        List<StatusZlecenia> dostepneStatusy = List.of(StatusZlecenia.values());

        ChoiceDialog<StatusZlecenia> dialog = new ChoiceDialog<>(wybraneZlecenie.getStatusZlecenia(), dostepneStatusy);
        dialog.setTitle("Zmiana statusu zlecenia");
        dialog.setHeaderText("Aktualizuj status dla wybranego pojazdu: " + wybraneZlecenie.getPojazd().getMarka());
        dialog.setContentText("Wybierz nowy status:");

        Optional<StatusZlecenia> rezultat = dialog.showAndWait();

        rezultat.ifPresent(nowyStatus -> {
            wybraneZlecenie.setStatusZlecenia(nowyStatus);

            listaZlecen.refresh();

            odswiezWidokZlecenia(wybraneZlecenie);
        });
    }

    @FXML
    public void handleDodajCzynnosc() {
        ZlecenieNaprawy wybraneZlecenie = listaZlecen.getSelectionModel().getSelectedItem();
        if (wybraneZlecenie == null) return;

        List<CzynnoscKatalogowa> katalog = CzynnoscKatalogowa.getEkstensja();

        ChoiceDialog<CzynnoscKatalogowa> dialog = new ChoiceDialog<>(null, katalog);
        dialog.setTitle("Dodawanie czynności");
        dialog.setHeaderText("Wybierz czynność z katalogu:");

        Optional<CzynnoscKatalogowa> result = dialog.showAndWait();
        result.ifPresent(ck -> {
            new CzynnoscSerwisowa(wybraneZlecenie, ck.getNazwa(), ck.getCzasPracy(), ck.getKosztRobocizny());

            listaCzynnosci.setItems(FXCollections.observableArrayList(wybraneZlecenie.getCzynnosciSerwisowe()));
            odswiezWidokZlecenia(wybraneZlecenie);
        });
    }

    @FXML
    public void handleDodajCzesc() {
        ZlecenieNaprawy wybraneZlecenie = listaZlecen.getSelectionModel().getSelectedItem();
        if (wybraneZlecenie == null) return;

        // 1. Tworzymy okno dialogowe z formularzem
        Dialog<WykorzystanieCzesci> dialog = new Dialog<>();
        dialog.setTitle("Dodaj zużytą część");
        dialog.setHeaderText("Wprowadź dane części użytej w naprawie:");

        ButtonType przyciskZapisz = new ButtonType("Dodaj Część", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(przyciskZapisz, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        // Pola tekstowe
        TextField fNazwa = new TextField(); fNazwa.setPromptText("np. Klocki hamulcowe przód");
        TextField fIlosc = new TextField(); fIlosc.setPromptText("Ilość sztuk (np. 1)");
        TextField fCena = new TextField(); fCena.setPromptText("Cena za sztukę (np. 150.50)");

        grid.add(new Label("Nazwa części:"), 0, 0); grid.add(fNazwa, 1, 0);
        grid.add(new Label("Ilość zużytych sztuk:"), 0, 1); grid.add(fIlosc, 1, 1);
        grid.add(new Label("Cena za sztukę (zł):"), 0, 2); grid.add(fCena, 1, 2);

        dialog.getDialogPane().setContent(grid);

        // --- Lekka walidacja (zabezpieczenie przed wpisaniem liter w pole ceny) ---
        javafx.scene.Node btnZapisz = dialog.getDialogPane().lookupButton(przyciskZapisz);
        btnZapisz.setDisable(true);

        javafx.beans.value.ChangeListener<String> walidator = (obs, old, newVal) -> {
            boolean ok = !fNazwa.getText().trim().isEmpty() &&
                    fIlosc.getText().matches("\\d+") && // Tylko liczby całkowite
                    fCena.getText().matches("\\d+(\\.\\d+)?"); // Liczby z kropką
            btnZapisz.setDisable(!ok);
        };
        fNazwa.textProperty().addListener(walidator);
        fIlosc.textProperty().addListener(walidator);
        fCena.textProperty().addListener(walidator);

        // 2. Logika po kliknięciu przycisku "Dodaj Część"
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == przyciskZapisz) {
                String nazwa = fNazwa.getText().trim();
                int ilosc = Integer.parseInt(fIlosc.getText().trim());
                double cena = Double.parseDouble(fCena.getText().trim());

                // --- MAGIA ZGODNA Z DIAGRAMEM PROJEKTOWYM ---
                // Tworzymy "część jednorazową" (ad-hoc) specjalnie na potrzeby tego zlecenia
                CzescZamienna nowaCzescAdHoc = new CzescZamienna(nazwa, "BRAK/INDYWIDUALNE", cena, 0);

                // Tworzymy klasę asocjacyjną, która wiąże część ze zleceniem
                WykorzystanieCzesci wc = new WykorzystanieCzesci(wybraneZlecenie, nowaCzescAdHoc, ilosc);

                return wc;
            }
            return null;
        });

        // 3. Wyświetlenie okienka i odświeżenie GUI po zatwierdzeniu
        Optional<WykorzystanieCzesci> result = dialog.showAndWait();
        result.ifPresent(wc -> {
            listaCzesci.setItems(FXCollections.observableArrayList(wybraneZlecenie.getWykorzystaneCzesci()));
            odswiezWidokZlecenia(wybraneZlecenie);
        });
    }
    @FXML
    public void handleUsunCzynnosc() {
        ZlecenieNaprawy zlecenie = listaZlecen.getSelectionModel().getSelectedItem();
        CzynnoscSerwisowa zaznaczonaCzynnosc = listaCzynnosci.getSelectionModel().getSelectedItem();

        if (zlecenie != null && zaznaczonaCzynnosc != null) {
            zlecenie.usunCzynnosc(zaznaczonaCzynnosc);

            listaCzynnosci.setItems(FXCollections.observableArrayList(zlecenie.getCzynnosciSerwisowe()));
            odswiezWidokZlecenia(zlecenie);
        }
    }

    @FXML
    public void handleUsunCzesc() {
        ZlecenieNaprawy zlecenie = listaZlecen.getSelectionModel().getSelectedItem();
        WykorzystanieCzesci zaznaczonaCzesc = listaCzesci.getSelectionModel().getSelectedItem();

        if (zlecenie != null && zaznaczonaCzesc != null) {
            zlecenie.usunWykorzystanaCzesc(zaznaczonaCzesc);

            listaCzesci.setItems(FXCollections.observableArrayList(zlecenie.getWykorzystaneCzesci()));
            odswiezWidokZlecenia(zlecenie);
        }
    }


    @FXML
    public void handleDodajDoKatalogu() {
        TextInputDialog dialog = new TextInputDialog("Wymiana rozrządu, 4.0, 800.0");
        dialog.setHeaderText("Podaj po przecinku: Nazwa, Czas(h), Cena(zł)");
        dialog.showAndWait().ifPresent(dane -> {
            try {
                String[] czesci = dane.split(",");
                new CzynnoscKatalogowa(czesci[0].trim(), Double.parseDouble(czesci[1].trim()), Double.parseDouble(czesci[2].trim()));
                tabelaKatalogu.setItems(FXCollections.observableArrayList(CzynnoscKatalogowa.getEkstensja()));
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Błąd! Wpisz poprawnie np: Diagnoza, 1.0, 150.0").showAndWait();
            }
        });
    }

    @FXML
    public void handleEdytujKatalog() {
        CzynnoscKatalogowa wybrana = tabelaKatalogu.getSelectionModel().getSelectedItem();
        if (wybrana == null) return;

        TextInputDialog dialog = new TextInputDialog(String.valueOf(wybrana.getKosztRobocizny()));
        dialog.setHeaderText("Nowa cena dla: " + wybrana.getNazwa());
        dialog.showAndWait().ifPresent(cena -> {
            try {
                wybrana.setKosztRobocizny(Double.parseDouble(cena.trim()));
                tabelaKatalogu.refresh();
            } catch (Exception e) {}
        });
    }

    @FXML
    public void handleUsunZKatalogu() {
        CzynnoscKatalogowa wybrana = tabelaKatalogu.getSelectionModel().getSelectedItem();
        if (wybrana != null) {
            CzynnoscKatalogowa.usunZ_Ekstensji(wybrana);
            tabelaKatalogu.setItems(FXCollections.observableArrayList(CzynnoscKatalogowa.getEkstensja()));
        }
    }

    @FXML
    public void handlePrzypiszMechanika() {
        ZlecenieNaprawy wybraneZlecenie = listaZlecen.getSelectionModel().getSelectedItem();
        if (wybraneZlecenie == null) return;

        // Magia filtracji: wyciągamy z ekstensji Pracowników tylko tych z rolą Mechanika
        List<Pracownik> dostepniMechanicy = Pracownik.getEkstensja().stream()
                .filter(p -> p.maRole(Mechanik.class))
                .toList();

        if (dostepniMechanicy.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Brak zarejestrowanych pracowników z rolą mechanika w bazie danych!");
            alert.showAndWait();
            return;
        }

        // ChoiceDialog operuje teraz na obiektach typu Pracownik
        ChoiceDialog<Pracownik> dialog = new ChoiceDialog<>(wybraneZlecenie.getMechanik(), dostepniMechanicy);
        dialog.setTitle("Przypisywanie Mechanika");
        dialog.setHeaderText("Wybierz pracownika odpowiedzialnego za naprawę pojazdu:");
        dialog.setContentText("Mechanik:");

        Optional<Pracownik> result = dialog.showAndWait();
        result.ifPresent(pracownik -> {
            // Bezpieczne przypisanie (zadziała nasz nowy setter z walidacją)
            wybraneZlecenie.setMechanik(pracownik);

            // Automatyczna zmiana statusu z NOWE na W_TRAKCIE
            if (wybraneZlecenie.getStatusZlecenia() == StatusZlecenia.NOWE) {
                wybraneZlecenie.setStatusZlecenia(StatusZlecenia.W_TRAKCIE);
                listaZlecen.refresh();
            }

            odswiezWidokZlecenia(wybraneZlecenie);
        });
    }
}