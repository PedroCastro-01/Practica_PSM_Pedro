
package ahorcado;

public class Main {

    public static void main(String[] args) {

        BancoPalabras banco = new BancoPalabras();

        String palabra = banco.seleccionarPalabra();

        Ahorcado juego = new Ahorcado(palabra);

        System.out.println("===== JUEGO DEL AHORCADO =====");
        System.out.println();
        System.out.println("Modo: Jugador contra la maquina");
        System.out.println();
        System.out.println("Palabra: " + juego.mostrarPalabra());
    }
}

