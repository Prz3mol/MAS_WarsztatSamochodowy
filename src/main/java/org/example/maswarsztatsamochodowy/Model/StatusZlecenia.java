package org.example.maswarsztatsamochodowy.Model;


public enum StatusZlecenia {
    NOWE("Nowe (Oczekujące)"),
    W_TRAKCIE("W trakcie naprawy"),
    OCZEKUJACE_NA_CZESCI("Oczekujące na części"),
    GOTOWE("Gotowe do odbioru"),
    ZAKONCZONE("Zakończone"),
    ANULOWANE("Anulowane");

    private final String opis;

    StatusZlecenia(String opis) {
        this.opis = opis;
    }

    @Override
    public String toString() {
        return opis;
    }
}