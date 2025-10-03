package org.example;
import java.io.Serializable;
import java.time.LocalDateTime;

public class InstanciaTeno implements Serializable {
    private static final long serialVersionUID = 1L;

    private LocalDateTime fecha;
    private int personas;
    private int coches;

    public InstanciaTeno(LocalDateTime fechaHora, int personas, int coches) {
        this.fecha = fechaHora;
        this.personas = personas;
        this.coches = coches;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public int getPersonas() {
        return personas;
    }

    public int getCoches() {
        return coches;
    }

    @Override
    public String toString() {
        return "FechaHora: " + fecha + " | Personas: " + personas + " | Coches: " + coches;
    }
}
