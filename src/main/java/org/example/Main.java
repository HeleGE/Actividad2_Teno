package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Leer CSV y guardar en binario");
            System.out.println("2. Mostrar máxima ocupación personas/coche");
            System.out.println("3. Guardar máximo de coches por día");
            System.out.println("4. Añadir LugarTenerife");
            System.out.println("5. Ver Lugar por posición");
            System.out.println("6. Ver todos los lugares");
            System.out.println("7. Modificar Lugar");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    ArrayList<InstanciaTeno> lista = GestorBinario.leerFichero("src/main/java/ficheroTeno.csv");
                    GestorBinario.hacerCopiaSeguridad(lista);
                    break;
                case 2:
                    AnalisisDatos.minPorcentajeGente();
                    break;
                case 3:
                    ArrayList<InstanciaTeno> lista2 = GestorBinario.leerFichero("src/main/java/ficheroTeno.csv");
                    AnalisisDatos.escribirMaxCochesDiario(lista2);
                    break;
                case 4:
                    System.out.print("Lugar: ");
                    String lugar = sc.nextLine();
                    System.out.print("Gente: ");
                    int g = sc.nextInt();
                    System.out.print("Dinero: ");
                    float d = sc.nextFloat();
                    GestorAleatorio.guardarLugar(new LugarTenerife(lugar, g, d));
                    break;
                case 5:
                    System.out.print("Posición: ");
                    int pos = sc.nextInt();
                    GestorAleatorio.verLugar(pos);
                    break;
                case 6:
                    GestorAleatorio.verTodosLugares();
                    break;
                case 7:
                    System.out.print("Posición a modificar: ");
                    int posM = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nuevo lugar: ");
                    String nl = sc.nextLine();
                    System.out.print("Nueva gente: ");
                    int ng = sc.nextInt();
                    System.out.print("Nuevo dinero: ");
                    float nd = sc.nextFloat();
                    GestorAleatorio.modificarLugar(posM, new LugarTenerife(nl, ng, nd));
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}