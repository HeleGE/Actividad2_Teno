package org.example;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

public class GestorBinario {

    public static ArrayList<InstanciaTeno> leerFichero(String fichero) {
        ArrayList<InstanciaTeno> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            br.readLine();
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                LocalDateTime fechaHora = LocalDateTime.parse(datos[0]);
                int coches = Integer.parseInt(datos[1]);
                int personas = Integer.parseInt(datos[2]);

                InstanciaTeno instanciaTeno = new InstanciaTeno(fechaHora, personas, coches);
                lista.add(instanciaTeno);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
        return lista;
    }

    public static boolean hacerCopiaSeguridad(ArrayList<InstanciaTeno> lista) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("TenoCars.dat"))) {
            oos.writeObject(lista);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar copia: " + e.getMessage());
            return false;
        }
    }
}
