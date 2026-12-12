
package ahorcado;

public class Ahorcado {

    private String palabraSecreta;
    private char[] palabraOculta;

    public Ahorcado(String palabra) {

        palabraSecreta = palabra;
        palabraOculta = new char[palabraSecreta.length()];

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

    public boolean introducirLetra(char letra) {

        letra = Character.toUpperCase(letra);

        boolean acertada = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {

            if (palabraSecreta.charAt(i) == letra) {

                palabraOculta[i] = letra;
                acertada = true;
            }
        }

        return acertada;
    }
}
