/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ahorcado;

/**
 *
 * @author manue
 */
public class Dibujo {
    //Devuelve el ahorcado con una parte más del cuerpo por cada fallo (0 a 6)
    public static String dibujar(int fallos)
    {
        String cabeza=" ";
        String tronco=" ";
        String brazoIzquierdo=" ";
        String brazoDerecho=" ";
        String piernaDerecha=" ";
        String piernaIzquierda=" ";
        if (fallos>=1)
        {
            cabeza="O";
        }
        if(fallos>=2)
        {
            tronco="|";
        }
        if(fallos>=3)
        {
            brazoIzquierdo="/";
        }
        if(fallos>=4)
        {
            brazoDerecho="\\";
        }
        if(fallos>=5)
        {
            piernaIzquierda="/";
        }
        if(fallos>=6)
        {
            piernaDerecha="\\";
        }
        return "  +---+\n"
                + "  |   |\n"
                + "  " + cabeza + "   |\n"
                + " " + brazoIzquierdo + tronco + brazoDerecho + "  |\n"
                + " " + piernaIzquierda + " " + piernaDerecha + "  |\n"
                + "      |\n"
                + "=========";
        
    }
    
}
