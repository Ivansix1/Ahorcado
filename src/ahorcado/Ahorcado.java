/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ahorcado;

import java.util.Random;
import java.util.Arrays;

/**
 *
 * @author usuario
 */
public class Ahorcado {

    private static final String[] PALABRAS = {
        "JAVA", "ORDENADOR", "PROGRAMA",
        "TECLADO", "PANTALLA", "ALGORITMO",
        "INTERNET", "VARIABLE", "CLASE",
        "METODO"
    };

    private String palabraSecreta;
    private char[] palabraOculta;

    public Ahorcado() {
        palabraSecreta = seleccionarPalabra();
        palabraOculta = new char[palabraSecreta.length()];
        Arrays.fill(palabraOculta, '-');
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

    public void jugar() {
        System.out.println("=== JUEGO DEL AHORCADO ===");
        mostrarPalabra();
    }
}
