/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ahorcado;

import java.util.Random;
import java.util.Arrays;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author usuario
 */
public class Ahorcado {

    private static final String[] PALABRAS = {
        "JAVA", "ORDENADOR", "PROGRAMA",
        "TECLADO", "PANTALLA", "ALGORITMO",
        "INTERNET", "VARIABLE", "CLASE", "METODO"
    };

    private String palabraSecreta;
    private char[] palabraOculta;
    private Set<Character> letrasUsadas;

    public Ahorcado() {
        palabraSecreta = seleccionarPalabra();
        palabraOculta = new char[palabraSecreta.length()];
        Arrays.fill(palabraOculta, '-');
        letrasUsadas = new HashSet<>();
    }

    private String seleccionarPalabra() {
        Random random = new Random();
        return PALABRAS[random.nextInt(PALABRAS.length)];
    }

    public void mostrarPalabra() {
        for (char letra : palabraOculta) {
            System.out.print(letra + " ");
        }
        System.out.println();
    }

    private boolean comprobarLetra(char letra) {
        boolean acierto = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                palabraOculta[i] = letra;
                acierto = true;
            }
        }

        return acierto;
    }

    public void jugar() {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== JUEGO DEL AHORCADO ===");

        while (true) {
            mostrarPalabra();
            System.out.print("Introduce una letra (0 para salir): ");

            String entrada = teclado.nextLine().trim().toUpperCase();

            if (entrada.equals("0")) {
                break;
            }

            if (!entrada.matches("[A-Z]")) {
                System.out.println("Introduce una letra valida.");
                continue;
            }

            char letra = entrada.charAt(0);

            if (!letrasUsadas.add(letra)) {
                System.out.println("Ya has utilizado esa letra.");
                continue;
            }

            if (comprobarLetra(letra)) {
                System.out.println("Correcto!");
            } else {
                System.out.println("Letra incorrecta.");
            }
        }
    }
}