package ahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String opcion;

        do {
            System.out.println("===== AHORCADO v1.1 =====");
            System.out.println();
            System.out.println("1. Jugador contra la maquina");
            System.out.println("2. Jugador contra jugador");
            System.out.println("3. Salir");
            System.out.print("Selecciona un modo: ");

            opcion = teclado.nextLine();

            switch (opcion) {

                case "1":
                    BancoPalabras banco = new BancoPalabras();

                    System.out.println();
                    System.out.println("Modo: Jugador contra la maquina");

                    jugarPartida(teclado, banco.seleccionarPalabra());
                    break;

                case "2":
                    Competicion competicion = new Competicion();
                    competicion.iniciar(teclado);
                    break;

                case "3":
                    System.out.println("¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

            System.out.println();

        } while (!opcion.equals("3"));

        teclado.close();
    }

    public static boolean jugarPartida(Scanner teclado, String palabra) {

        Ahorcado juego = new Ahorcado(palabra);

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

            char letra = normalizarLetra(entrada.charAt(0));

            if (juego.letraYaIntroducida(letra)) {

                System.out.println("Ya has introducido esa letra.");
                System.out.println("No se pierde ningun intento.");
                System.out.println();

                continue;
            }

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

        return juego.haGanado();
    }

    public static char normalizarLetra(char letra) {

        letra = Character.toUpperCase(letra);

        switch (letra) {

            case 'Á': return 'A';
            case 'É': return 'E';
            case 'Í': return 'I';
            case 'Ó': return 'O';
            case 'Ú':
            case 'Ü': return 'U';

            default: return letra;
        }
    }
}