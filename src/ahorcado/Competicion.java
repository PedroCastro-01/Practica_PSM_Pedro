package ahorcado;

import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JDialog;

public class Competicion {

    public void iniciar(Scanner teclado) {

        System.out.println("===== MODO COMPETICION =====");
        System.out.println("Jugador contra jugador");
        System.out.println();

        for (int partida = 1; partida <= 5; partida++) {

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

            Main.jugarPartida(teclado, palabra);

            System.out.println();
        }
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