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

        System.out.println("=== COMPETICION ===");

        for (int ronda = 1; ronda <= 2; ronda++) {

            String proponente = ronda % 2 == 1
                    ? "Jugador 1" : "Jugador 2";

            String adivinador = ronda % 2 == 1
                    ? "Jugador 2" : "Jugador 1";

            System.out.println("\nPartida " + ronda);
            System.out.println(proponente + " propone la palabra.");
            System.out.println(adivinador + " debe adivinarla.");

            String palabra = solicitarPalabra();

            if (palabra == null) {
                return;
            }

            Ahorcado partida = new Ahorcado(palabra);

            Boolean resultado = partida.jugar();

            if (resultado == null) {
                return;
            }
        }
    }
}
