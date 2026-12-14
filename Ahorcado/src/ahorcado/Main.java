/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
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
        Juego juego = new Juego();
        System.out.println("==== AHORCADO ====");

        while (!juego.haGanado() && juego.getFallos() < Juego.MAX_FALLOS) {
            System.out.println();
            System.out.println(Dibujo.dibujar(juego.getFallos()));
            System.out.println("Fallos: " + juego.getFallos() + "/" + Juego.MAX_FALLOS);
            System.out.println("Palabra: " + juego.getMascara());
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Debes introducir una sola letra.");
            } else if (juego.intentar(entrada.charAt(0))) {
                System.out.println("Bien, la letra esta en la palabra.");
            } else {
                System.out.println("La letra no esta en la palabra.");
            }
        }
        System.out.println(Dibujo.dibujar(juego.getFallos()));
        System.out.println("Palabra: " + juego.getMascara());
    }
}
