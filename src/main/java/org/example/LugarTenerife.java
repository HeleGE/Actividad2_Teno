package org.example;
import java.io.Serializable;

public class LugarTenerife implements Serializable {
    private static final long serialVersionUID = 1L;

    private String lugar;
    private int gente;
    private float dinero;

    public LugarTenerife(String lugar, int gente, float dinero) {
        this.lugar = lugar.length() > 10 ? lugar.substring(0, 10) : lugar;
        this.gente = gente;
        this.dinero = dinero;
    }

    public String getLugar() {
        return lugar;
    }

    public int getGente() {
        return gente;
    }

    public float getDinero() {
        return dinero;
    }

    @Override
    public String toString() {
        return "Lugar: " + lugar + " | Gente: " + gente + " | Dinero: " + dinero;
    }
}
