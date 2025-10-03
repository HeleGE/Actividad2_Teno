package org.example;
import java.io.*;
import java.util.*;

public class AnalisisDatos {

    @SuppressWarnings("unchecked")
    private static ArrayList<InstanciaTeno> leerBinario() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("TenoCars.dat"))) {
            return (ArrayList<InstanciaTeno>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer TenoCars.dat: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void minPorcentajeGente() {
        ArrayList<InstanciaTeno> lista = leerBinario();
        double maxRatio = 0;
        InstanciaTeno mejor = null;

        for (InstanciaTeno it : lista) {
            if (it.getCoches() > 0) {
                double ratio = (double) it.getPersonas() / it.getCoches();
                if (ratio > maxRatio) {
                    maxRatio = ratio;
                    mejor = it;
                }
            }
        }

        if (mejor != null) {
            System.out.println("Máxima ocupación: " + maxRatio + " personas/coche -> " + mejor);
        }
    }

    public static boolean escribirMaxCochesDiario(@org.jetbrains.annotations.NotNull ArrayList<InstanciaTeno> lista) {
        Map<String, Integer> maxPorDia = new HashMap<>();

        for (InstanciaTeno it : lista) {
            String fecha = it.getFecha().toString();
            maxPorDia.put(fecha, Math.max(maxPorDia.getOrDefault(fecha, 0), it.getCoches()));
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("maxDaily.dat"))) {
            oos.writeObject(maxPorDia);
            return true;
        } catch (IOException e) {
            System.out.println("Error al escribir maxDaily.dat: " + e.getMessage());
            return false;
        }
    }
}
