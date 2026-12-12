
package ahorcado;

import java.util.Random;

public class BancoPalabras {

    private static final String[] palabras = {
        "JAVA",
        "ORDENADOR",
        "TECLADO",
        "PANTALLA",
        "PROGRAMA",
        "SOFTWARE",
        "INTERNET",
        "MEMORIA",
        "SISTEMA",
        "VARIABLE"
    };

    public String seleccionarPalabra() {

        Random random = new Random();

        int posicion = random.nextInt(palabras.length);

        return palabras[posicion];
    }
}
