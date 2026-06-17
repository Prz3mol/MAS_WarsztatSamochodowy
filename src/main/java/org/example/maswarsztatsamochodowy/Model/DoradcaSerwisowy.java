package org.example.maswarsztatsamochodowy.Model;

public class DoradcaSerwisowy extends RolaPracownika {

    private double podstawa;
    private double stalaPremia;

    public DoradcaSerwisowy(Pracownik pracownik, double podstawa, double stalaPremia) {
        super(pracownik);
        setPodstawa(podstawa);
        setStalaPremia(stalaPremia);

        pracownik.dodajRole(this);
    }

    @Override
    public double obliczWynagrodzenie() {
        return podstawa + stalaPremia;
    }

    public double getPodstawa() {
        return podstawa;
    }

    public void setPodstawa(double podstawa) {
        if (podstawa <= 0) {
            throw new IllegalArgumentException("Podstawa wynagrodzenia musi być większa od zera. Podano: " + podstawa);
        }
        this.podstawa = podstawa;
    }

    public double getStalaPremia() {
        return stalaPremia;
    }

    public void setStalaPremia(double stalaPremia) {
        if (stalaPremia < 0) {
            throw new IllegalArgumentException("Stała premia nie może być ujemna. Podano: " + stalaPremia);
        }
        this.stalaPremia = stalaPremia;
    }
}