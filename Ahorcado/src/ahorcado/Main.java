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
        jugarPartida(teclado, new Juego());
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