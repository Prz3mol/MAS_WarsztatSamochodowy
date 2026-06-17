package org.example.maswarsztatsamochodowy.Model;

import java.io.Serializable;

public abstract class RolaPracownika implements Serializable {

    protected Pracownik pracownik;

    public RolaPracownika(Pracownik pracownik) {
        this.pracownik = pracownik;
    }

    public abstract double obliczWynagrodzenie();

    public Pracownik getPracownik() {
        return pracownik;
    }
}