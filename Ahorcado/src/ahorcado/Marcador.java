package ahorcado;

/**
 *
 * @author manue
 */
public class Marcador {

    public static final int MAX_PARTIDAS = 5;
    public static final int PUNTOS_PARA_GANAR = 3;
    private final String[] nombres = new String[2];
    private final int[] puntos = new int[2];
    private int partidasJugadas;

    //Crea el marcador de un enfrentamiento entre dos jugadores
    public Marcador(String jugador1, String jugador2) {
        nombres[0] = jugador1;
        nombres[1] = jugador2;
    }

    //Devuelve el jugador (0 o 1) que propone la palabra en la partida actual
    public int getProponente() {
        return partidasJugadas % 2;
    }

    //Devuelve el jugador (0 o 1) que adivina la palabra en la partida actual
    public int getAdivinador() {
        return 1 - getProponente();
    }

    //Da el punto al adivinador si acertó o al proponente si no, y pasa a la siguiente partida
    public void registrarPartida(boolean adivinada) {
        if (adivinada) {
            puntos[getAdivinador()]++;
        } else {
            puntos[getProponente()]++;
        }
        partidasJugadas++;
    }

    //Indica si algún jugador ha llegado a los puntos necesarios o se han jugado todas las partidas
    public boolean haTerminado() {
        return puntos[0] >= PUNTOS_PARA_GANAR || puntos[1] >= PUNTOS_PARA_GANAR
                || partidasJugadas >= MAX_PARTIDAS;
    }

    //Devuelve el nombre de un jugador
    public String getNombre(int jugador) {
        return nombres[jugador];
    }

    //Devuelve los puntos de un jugador
    public int getPuntos(int jugador) {
        return puntos[jugador];
    }

    //Devuelve el número de partidas jugadas
    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    //Devuelve el nombre del jugador con más puntos
    public String getGanador() {
        if (puntos[0] > puntos[1]) {
            return nombres[0];
        }
        return nombres[1];
    }
}