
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

        while (!juego.haGanado() && !juego.haPerdido()) {

            System.out.print("Introduce una letra: ");

            String entrada = teclado.nextLine();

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

        System.out.println("===== FIN DE LA PARTIDA =====");
        System.out.println();

        if (juego.haGanado()) {

            System.out.println("¡Enhorabuena!");
            System.out.println("Has ganado la partida.");
            System.out.println("Has descubierto la palabra: "
                    + juego.getPalabraSecreta());

        } else {

            System.out.println("¡Has perdido!");
            System.out.println("Has alcanzado el maximo de errores.");
            System.out.println("La palabra era: "
                    + juego.getPalabraSecreta());
        }

        teclado.close();
    }
}
