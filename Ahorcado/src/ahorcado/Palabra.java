package ahorcado;

/**
 *
 * @author manue
 */
public class Palabra {

    private final String secreta;
    private final boolean[] acertadas;
    
    //Crea la palabra a adivinar, en mayúsculas y sin letras acertadas
    public Palabra(String secreta) {
        this.secreta = secreta.toUpperCase();
        this.acertadas = new boolean[this.secreta.length()];
    }

    //Devuelve verdadero si la letra está en la palabra
    public boolean contiene(char letra) {
        return secreta.indexOf(letra) >= 0;
    }

    //Marca como acertadas todas las posiciones donde aparece la letra
    public void revelar(char letra) {
        for (int i = 0; i < secreta.length(); i++) {
            if (secreta.charAt(i) == letra) {
                acertadas[i] = true;
            }
        }
    }
    //Devuelve la palabra con guiones en las letras no acertadas
    public String getMascara() {
        StringBuilder mascara = new StringBuilder();
        for (int i = 0; i < secreta.length(); i++) {
            if (acertadas[i]) {
                mascara.append(secreta.charAt(i));
            } else {
                mascara.append('_');
            }
            if (i < secreta.length() - 1) {
                mascara.append(' ');
            }

        }
        return mascara.toString();
    }
    //Indica si se han acertado todas las letras
    public boolean estaCompleta() {
        for (boolean acertada : acertadas) {
            if (!acertada) {
                return false;
            }

        }
        return true;
    }
    //Devuelve la palabra secreta
    public String getSecreta() {
        return secreta;
    }
}
