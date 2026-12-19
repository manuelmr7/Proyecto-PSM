package ahorcado;

import java.util.Scanner;

/**
 *
 * @author manue
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("==== AHORCADO ====");
        String opcion = "";
        while (!opcion.equals("1") && !opcion.equals("2")) {
            System.out.println("1) Un jugador");
            System.out.println("2) Dos jugadores (al mejor de " + Marcador.MAX_PARTIDAS + ")");
            System.out.print("Elige modo: ");
            opcion = teclado.nextLine().trim();
        }
        if (opcion.equals("1")) {
            jugarPartida(teclado, new Juego());
        } else {
            modoDosJugadores(teclado);
        }
    }

    //Juega un enfrentamiento en el que los dos jugadores se turnan para proponer la palabra
    public static void modoDosJugadores(Scanner teclado) {
        System.out.print("Nombre del jugador 1: ");
        String jugador1 = teclado.nextLine().trim();
        System.out.print("Nombre del jugador 2: ");
        String jugador2 = teclado.nextLine().trim();
        Marcador marcador = new Marcador(jugador1, jugador2);

        while (!marcador.haTerminado()) {
            String proponente = marcador.getNombre(marcador.getProponente());
            String adivinador = marcador.getNombre(marcador.getAdivinador());
            System.out.println();
            System.out.println("=== Partida " + (marcador.getPartidasJugadas() + 1) + " ===");
            String secreta = pedirPalabra(teclado, proponente, adivinador);
            ocultarPantalla();
            System.out.println(adivinador + ", te toca adivinar.");
            boolean adivinada = jugarPartida(teclado, new Juego(secreta));
            marcador.registrarPartida(adivinada);
            System.out.println("Marcador: " + jugador1 + " " + marcador.getPuntos(0)
                    + " - " + marcador.getPuntos(1) + " " + jugador2);
        }
        System.out.println();
        System.out.println("Gana el enfrentamiento: " + marcador.getGanador());
    }

    //Pide la palabra secreta al proponente hasta que solo tenga letras
    public static String pedirPalabra(Scanner teclado, String proponente, String adivinador) {
        String palabra = "";
        while (!esPalabraValida(palabra)) {
            System.out.print(proponente + ", escribe la palabra secreta (que no mire " + adivinador + "): ");
            palabra = teclado.nextLine().trim();
        }
        return palabra;
    }

    //Indica si el texto no está vacío y solo contiene letras
    public static boolean esPalabraValida(String texto) {
        if (texto.isEmpty()) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isLetter(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    //Imprime líneas en blanco para que la palabra secreta deje de verse
    public static void ocultarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    //Juega una partida completa por consola y devuelve true si se adivina la palabra
    public static boolean jugarPartida(Scanner teclado, Juego juego) {
        while (!juego.terminado()) {
            System.out.println();
            System.out.println(Dibujo.dibujar(juego.getFallos()));
            System.out.println("Fallos: " + juego.getFallos() + "/" + Juego.MAX_FALLOS);
            System.out.println("Palabra: " + juego.getMascara());
            System.out.println("Letras usadas: " + juego.getUsadas());
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Debes introducir una sola letra.");
            } else if (juego.yaIntentada(entrada.charAt(0))) {
                System.out.println("Ya habias probado esa letra. No cuenta como fallo.");
            } else if (juego.intentar(entrada.charAt(0))) {
                System.out.println("Bien, la letra esta en la palabra.");
            } else {
                System.out.println("La letra no esta en la palabra.");
            }
        }
        System.out.println();
        System.out.println(Dibujo.dibujar(juego.getFallos()));
        System.out.println("Palabra: " + juego.getMascara());
        if (juego.haGanado()) {
            System.out.println("Has ganado! Has adivinado la palabra.");
        } else {
            System.out.println("Has perdido. La palabra era: " + juego.getSecreta());
        }
        return juego.haGanado();
    }
}