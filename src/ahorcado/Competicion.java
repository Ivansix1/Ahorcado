/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ahorcado;

/**
 *
 * @author usuario
 */
public class Competicion {

    private static final int MAX_PARTIDAS = 5;
    private static final int VICTORIAS_NECESARIAS = 3;

    private String solicitarPalabra() {

        while (true) {
            String palabra = Main.leerPalabraSecreta();

            if (palabra == null) {
                return null;
            }

            if (palabra.matches("[A-Z]+")) {
                return palabra;
            }

            System.out.println(
                    "La palabra debe contener solo letras de A a Z.");
        }
    }

    public void jugar() {

        if (System.console() == null) {
            System.out.println(
                    "Ejecuta el juego desde CMD para ocultar la palabra.");
            return;
        }

        int[] puntos = {0, 0};

        System.out.println("=== COMPETICION ===");

        for (int ronda = 1;
             ronda <= MAX_PARTIDAS
             && puntos[0] < VICTORIAS_NECESARIAS
             && puntos[1] < VICTORIAS_NECESARIAS;
             ronda++) {

            int proponente = (ronda - 1) % 2;
            int adivinador = 1 - proponente;

            System.out.println("\nPartida " + ronda);
            System.out.println("Jugador " + (proponente + 1)
                    + " propone la palabra.");
            System.out.println("Jugador " + (adivinador + 1)
                    + " debe adivinarla.");

            String palabra = solicitarPalabra();

            if (palabra == null) {
                return;
            }

            Ahorcado partida = new Ahorcado(palabra);

            Boolean resultado = partida.jugar();

            if (resultado == null) {
                return;
            }

            int ganadorRonda = resultado ? adivinador : proponente;

            puntos[ganadorRonda]++;

            System.out.println("\nGanador de la partida: Jugador "+ (ganadorRonda + 1));

            System.out.println("=== MARCADOR ===");
            System.out.println("Jugador 1: " + puntos[0]);
            System.out.println("Jugador 2: " + puntos[1]);
        }

        int ganador = puntos[0] > puntos[1] ? 1 : 2;

        System.out.println("\n=== COMPETICION FINALIZADA ===");
        System.out.println("Resultado final:");
        System.out.println("Jugador 1: " + puntos[0]);
        System.out.println("Jugador 2: " + puntos[1]);
        System.out.println("Enhorabuena! El ganador es el Jugador "+ ganador);
    }
}