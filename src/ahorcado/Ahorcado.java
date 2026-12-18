package ahorcado;

import java.util.HashSet;
import java.util.Set;

public class Ahorcado {

    private String palabraSecreta;
    private char[] palabraOculta;
    private int errores;
    private Set<Character> letrasIntroducidas;

    private static final int MAX_ERRORES = 6;

    private static final String[] dibujos = {

        // 0 errores
        "  +---+\n" +
        "  |   |\n" +
        "      |\n" +
        "      |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        // 1 error: cabeza
        "  +---+\n" +
        "  |   |\n" +
        "  O   |\n" +
        "      |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        // 2 errores: tronco
        "  +---+\n" +
        "  |   |\n" +
        "  O   |\n" +
        "  |   |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        // 3 errores: brazo izquierdo
        "  +---+\n" +
        "  |   |\n" +
        "  O   |\n" +
        " /|   |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        // 4 errores: brazo derecho
        "  +---+\n" +
        "  |   |\n" +
        "  O   |\n" +
        " /|\\  |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        // 5 errores: pierna izquierda
        "  +---+\n" +
        "  |   |\n" +
        "  O   |\n" +
        " /|\\  |\n" +
        " /    |\n" +
        "      |\n" +
        "=========",

        // 6 errores: pierna derecha
        "  +---+\n" +
        "  |   |\n" +
        "  O   |\n" +
        " /|\\  |\n" +
        " / \\  |\n" +
        "      |\n" +
        "========="
    };

    public Ahorcado(String palabra) {

        palabraSecreta = palabra;
        palabraOculta = new char[palabraSecreta.length()];
        errores = 0;
        letrasIntroducidas = new HashSet<>();

        for (int i = 0; i < palabraOculta.length; i++) {
            palabraOculta[i] = '-';
        }
    }

    public String mostrarPalabra() {

        String resultado = "";

        for (int i = 0; i < palabraOculta.length; i++) {
            resultado += palabraOculta[i] + " ";
        }

        return resultado.trim();
    }

    public boolean letraYaIntroducida(char letra) {

        letra = Character.toUpperCase(letra);

        return letrasIntroducidas.contains(letra);
    }

    public boolean introducirLetra(char letra) {

        letra = Character.toUpperCase(letra);

        if (!letrasIntroducidas.add(letra)) {
            return palabraSecreta.indexOf(letra) >= 0;
        }

        boolean acertada = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {

            if (palabraSecreta.charAt(i) == letra) {
                palabraOculta[i] = letra;
                acertada = true;
            }
        }

        if (!acertada && errores < MAX_ERRORES) {
            errores++;
        }

        return acertada;
    }

    public int getErrores() {
        return errores;
    }

    public int getMaxErrores() {
        return MAX_ERRORES;
    }

    public void mostrarAhorcado() {
        System.out.println(dibujos[errores]);
    }

    public boolean haGanado() {

        for (int i = 0; i < palabraOculta.length; i++) {

            if (palabraOculta[i] == '-') {
                return false;
            }
        }

        return true;
    }

    public boolean haPerdido() {
        return errores >= MAX_ERRORES;
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }
}