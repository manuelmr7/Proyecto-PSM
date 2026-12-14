package ahorcado;

import java.util.Random;

/**
 *
 * @author manue
 */
public class Juego {

    //Conjunto de palabras
    private static final String[] PALABRAS = {"PROGRAMA", "AHORCADO", "CALIDAD", "POTENCIOMETRO", "LACTATO", "GLUCOLISIS", "ORDENADOR"};
    private final Palabra palabra;
    //Crea una partida con una palabra elegida al azar

    public Juego() {
        this(PALABRAS[new Random().nextInt(PALABRAS.length)]);
    }

    //Crea una partida con una palabra concreta
    public Juego(String secreta) {
        this.palabra = new Palabra(secreta);
    }

    //Devuelve la palabra con guiones en las letras no acertadas
    public String getMascara() {
        return palabra.getMascara();
    }

    //Devuelve la palabra secreta
    public String getSecreta() {
        return palabra.getSecreta();
    }

}
