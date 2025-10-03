package org.example;

import java.io.*;

public class GestorAleatorio {

    private static final String FILE = "lugaresT.dat";
    private static final int RECORD_SIZE = 10*2 + 4 + 4;
    // 10 chars * 2 bytes + int (4) + float (4) rarete pero es asi :D

    public static boolean guardarLugar(LugarTenerife lt) {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "rw")) {
            raf.seek(raf.length());
            escribirLugar(raf, lt);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar lugar: " + e.getMessage());
            return false;
        }
    }

    public static void verLugar(int pos) {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "r")) {
            long numRegistros = raf.length() / RECORD_SIZE;
            if (pos < 0 || pos >= numRegistros) {
                System.out.println("Posición inválida");
                return;
            }
            raf.seek(pos * RECORD_SIZE);
            LugarTenerife lt = leerLugar(raf);
            System.out.println(lt);
        } catch (IOException e) {
            System.out.println("Error al leer lugar: " + e.getMessage());
        }
    }

    public static void verTodosLugares() {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "r")) {
            long numRegistros = raf.length() / RECORD_SIZE;
            for (int i = 0; i < numRegistros; i++) {
                raf.seek(i * RECORD_SIZE);
                System.out.println(leerLugar(raf));
            }
        } catch (IOException e) {
            System.out.println("Error al leer todos los lugares: " + e.getMessage());
        }
    }

    public static boolean modificarLugar(int pos, LugarTenerife lt) {
        try (RandomAccessFile raf = new RandomAccessFile(FILE, "rw")) {
            long numRegistros = raf.length() / RECORD_SIZE;
            if (pos < 0 || pos >= numRegistros) {
                System.out.println("Posición inválida");
                return false;
            }
            raf.seek(pos * RECORD_SIZE);
            escribirLugar(raf, lt);
            return true;
        } catch (IOException e) {
            System.out.println("Error al modificar lugar: " + e.getMessage());
            return false;
        }
    }

    private static void escribirLugar(RandomAccessFile raf, LugarTenerife lt) throws IOException {
        StringBuilder sb = new StringBuilder(lt.getLugar());
        while (sb.length() < 10) sb.append(' ');
        raf.writeChars(sb.toString());
        raf.writeInt(lt.getGente());
        raf.writeFloat(lt.getDinero());
    }

    private static LugarTenerife leerLugar(RandomAccessFile raf) throws IOException {
        char[] chars = new char[10];
        for (int i = 0; i < 10; i++) {
            chars[i] = raf.readChar();
        }
        String lugar = new String(chars).trim();
        int gente = raf.readInt();
        float dinero = raf.readFloat();
        return new LugarTenerife(lugar, gente, dinero);
    }
}
