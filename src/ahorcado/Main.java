
package ahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        BancoPalabras banco = new BancoPalabras();

        String palabra = banco.seleccionarPalabra();

        Ahorcado juego = new Ahorcado(palabra);

        System.out.println("===== JUEGO DEL AHORCADO =====");
        System.out.println();
        System.out.println("Modo: Jugador contra la maquina");
        System.out.println();

        juego.mostrarAhorcado();

        System.out.println("Palabra: " + juego.mostrarPalabra());

        System.out.println("Errores: " + juego.getErrores()
                + "/" + juego.getMaxErrores());

        while (juego.getErrores() < juego.getMaxErrores()) {

            System.out.print("Introduce una letra: ");

            String entrada = teclado.nextLine();

            if (entrada.equalsIgnoreCase("salir")) {
                break;
            }

            if (entrada.length() != 1 ||
                    !Character.isLetter(entrada.charAt(0))) {

                System.out.println("Introduce una sola letra.");
                continue;
            }

            char letra = entrada.charAt(0);

            boolean acertada = juego.introducirLetra(letra);

            if (acertada) {
                System.out.println("¡Letra correcta!");
            } else {
                System.out.println("Letra incorrecta.");
            }

            System.out.println();

            juego.mostrarAhorcado();

            System.out.println("Palabra: " + juego.mostrarPalabra());

            System.out.println("Errores: " + juego.getErrores()
                    + "/" + juego.getMaxErrores());

            System.out.println();
        }

        teclado.close();
    }
}
