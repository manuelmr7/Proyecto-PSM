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
    public static final int MAX_FALLOS=6;
    private int fallos;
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
    //Comprueba una letra, si está en la palabra, revela todas sus posiciones
    public boolean intentar(char letra)
    {
        char mayuscula=Character.toUpperCase(letra);
        if(palabra.contiene(mayuscula))
        {
            palabra.revelar(mayuscula);
            return true;
        }
        fallos++;
        return false;
    }
    //Indica si se han acertado todas las letras de la palabra
    public boolean haGanado()
    {
        return palabra.estaCompleta();
    }
    //Devuelve el número de intentos fallidos
    public int getFallos()
    {
        return fallos;
    }
    //Indica si se han agotado los intentos
    public boolean haPerdido()
    {
        return fallos>=MAX_FALLOS;
    }
    //Indica si la partida ha terminado, por victoria o por derrota
    public boolean terminado()
    {
        return haGanado() || haPerdido();
    }

}
