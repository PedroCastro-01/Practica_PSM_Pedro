package ahorcado;

import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JDialog;

public class Competicion {

    private static final int MAX_PARTIDAS = 5;
    private static final int PUNTOS_VICTORIA = 3;

    public void iniciar(Scanner teclado) {

        int puntosJugador1 = 0;
        int puntosJugador2 = 0;

        System.out.println("===== MODO COMPETICION =====");
        System.out.println("Jugador contra jugador");
        System.out.println("Al mejor de cinco partidas.");
        System.out.println("El primero en conseguir tres puntos gana.");
        System.out.println();

        mostrarMarcador(puntosJugador1, puntosJugador2);

        for (int partida = 1; partida <= MAX_PARTIDAS; partida++) {

            int jugadorPropone;
            int jugadorAdivina;

            if (partida % 2 == 1) {
                jugadorPropone = 1;
                jugadorAdivina = 2;
            } else {
                jugadorPropone = 2;
                jugadorAdivina = 1;
            }

            System.out.println("===== PARTIDA " + partida + " =====");

            System.out.println("Jugador " + jugadorPropone
                    + ": introduce la palabra secreta.");

            System.out.println("Jugador " + jugadorAdivina
                    + ": aparta la mirada.");

            String palabra = solicitarPalabra(jugadorPropone);

            if (palabra == null) {
                System.out.println("Competicion cancelada.");
                return;
            }

            System.out.println();
            System.out.println("Palabra secreta registrada.");

            System.out.println("Jugador " + jugadorAdivina
                    + ", ya puedes mirar la pantalla.");

            System.out.println();

            boolean victoria = Main.jugarPartida(teclado, palabra);

            int ganadorPartida;

            if (victoria) {
                ganadorPartida = jugadorAdivina;
            } else {
                ganadorPartida = jugadorPropone;
            }

            if (ganadorPartida == 1) {
                puntosJugador1++;
            } else {
                puntosJugador2++;
            }

            System.out.println();
            System.out.println("Punto para el Jugador "
                    + ganadorPartida);

            mostrarMarcador(puntosJugador1, puntosJugador2);

            if (puntosJugador1 == PUNTOS_VICTORIA ||
                    puntosJugador2 == PUNTOS_VICTORIA) {
                break;
            }
        }

        System.out.println("===== FIN DE LA COMPETICION =====");
        System.out.println();

        if (puntosJugador1 > puntosJugador2) {
            System.out.println("¡El Jugador 1 gana la competicion!");
        } else {
            System.out.println("¡El Jugador 2 gana la competicion!");
        }

        mostrarMarcador(puntosJugador1, puntosJugador2);
    }

    private void mostrarMarcador(int puntosJugador1, int puntosJugador2) {

        System.out.println();
        System.out.println("========== MARCADOR ==========");
        System.out.println("Jugador 1: " + puntosJugador1);
        System.out.println("Jugador 2: " + puntosJugador2);
        System.out.println("==============================");
        System.out.println();
    }

    private String solicitarPalabra(int jugador) {

        while (true) {

            JPasswordField campo = new JPasswordField(20);
            campo.setEchoChar('*');

            Object[] mensaje = {
                "Jugador " + jugador + ", introduce una palabra secreta.",
                "El adversario debe apartar la mirada.",
                "Longitud: entre 3 y 20 letras.",
                campo
            };

            JOptionPane panel = new JOptionPane(
                    mensaje,
                    JOptionPane.PLAIN_MESSAGE,
                    JOptionPane.OK_CANCEL_OPTION
            );

            JDialog ventana = panel.createDialog(
                    null,
                    "Palabra secreta - Jugador " + jugador
            );

            ventana.setAlwaysOnTop(true);
            ventana.setVisible(true);

            Object opcion = panel.getValue();

            ventana.dispose();

            if (!Integer.valueOf(JOptionPane.OK_OPTION).equals(opcion)) {
                return null;
            }

            String palabra = new String(campo.getPassword()).trim();

            if (validarPalabra(palabra)) {
                return normalizarPalabra(palabra);
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Introduce entre 3 y 20 letras, sin numeros,"
                    + " espacios internos ni simbolos.",
                    "Palabra no valida",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private boolean validarPalabra(String palabra) {

        return palabra.matches(
                "[a-zA-ZáéíóúüÁÉÍÓÚÜñÑ]{3,20}"
        );
    }

    private String normalizarPalabra(String palabra) {

        String resultado = "";

        for (int i = 0; i < palabra.length(); i++) {

            resultado += Main.normalizarLetra(palabra.charAt(i));
        }

        return resultado;
    }
}