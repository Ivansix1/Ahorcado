/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ahorcado;

import java.io.Console;
import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Main {

    private static final Console CONSOLA = System.console();

    private static final Scanner TECLADO =
            CONSOLA == null ? new Scanner(System.in) : null;

    public static String leerLinea() {
        if (CONSOLA != null) {
            return CONSOLA.readLine();
        }

        return TECLADO.hasNextLine() ? TECLADO.nextLine() : null;
    }
    
    public static String leerPalabraSecreta() {

        if (CONSOLA == null) {
            return null;
        }

        char[] entrada = CONSOLA.readPassword("Introduce la palabra secreta: ");

        if (entrada == null) {
            return null;
        }

        String palabra = new String(entrada).trim().toUpperCase(java.util.Locale.ROOT);

        java.util.Arrays.fill(entrada, '\0');

        return palabra;
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("=== JUEGO DEL AHORCADO ===");
            System.out.println("1. Jugar contra el ordenador");
            System.out.println("2. Competicion entre dos jugadores");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");

            String opcion = leerLinea();

            if (opcion == null) {
                return;
            }

            switch (opcion.trim()) {
                case "1":
                    Ahorcado juego = new Ahorcado();
                    juego.jugar();
                    return;

                case "2":
                    Competicion competicion = new Competicion();
                    competicion.jugar();
                    return;

                case "0":
                    System.out.println("Hasta pronto!");
                    return;

                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }
}