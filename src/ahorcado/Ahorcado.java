/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ahorcado;

import java.util.Random;
import java.util.Arrays;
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
    private int fallos = 0;
    private static final int MAX_FALLOS = 6;

    public Ahorcado() {
        this(seleccionarPalabra());
    }

    public Ahorcado(String palabra) {
        palabraSecreta = palabra;
        palabraOculta = new char[palabraSecreta.length()];
        Arrays.fill(palabraOculta, '-');
        letrasUsadas = new HashSet<>();
    }
    
    private static String seleccionarPalabra() {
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

    private void mostrarAhorcado() {
        System.out.println(" +---+");
        System.out.println(" |   |");
        System.out.println(" |   " + (fallos >= 1 ? "O" : ""));

        System.out.println(" |  "
            + (fallos >= 3 ? "/" : " ")
            + (fallos >= 2 ? "|" : " ")
            + (fallos >= 4 ? "\\" : ""));

        System.out.println(" |  "
            + (fallos >= 5 ? "/" : " ")
            + " "
            + (fallos >= 6 ? "\\" : ""));

        System.out.println(" |");
        System.out.println("=======");
        System.out.println("Fallos: " + fallos + "/" + MAX_FALLOS);
    }
    
    private boolean haGanado() {
        return palabraSecreta.equals(new String(palabraOculta));
    }
    
    public Boolean jugar() {
        System.out.println("=== JUEGO DEL AHORCADO ===");

        while (fallos < MAX_FALLOS && !haGanado()) {

            mostrarAhorcado();
            mostrarPalabra();

            System.out.println("Letras utilizadas: " + letrasUsadas);
            System.out.print("Introduce una letra: ");
            
            String entrada = Main.leerLinea();

            if (entrada == null) {
                System.out.println("Partida cancelada.");
                return null;
            }

            entrada = entrada.trim().toUpperCase();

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
                fallos++;
                System.out.println("Letra incorrecta.");
            }

            System.out.println();
        }

        mostrarAhorcado();
        mostrarPalabra();

        if (haGanado()) {
            System.out.println("Enhorabuena! Has ganado.");
        } else {
            System.out.println("Has perdido.");
        }

        System.out.println("La palabra era: " + palabraSecreta);
        return haGanado();
    }
}