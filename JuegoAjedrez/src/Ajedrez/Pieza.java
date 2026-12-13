package Ajedrez;

public class Pieza implements Movimiento {

    protected boolean blanca;
    protected String simbolo;

    public Pieza(boolean blanca, String simbolo) {
        this.blanca = blanca;
        this.simbolo = simbolo;
    }

    public static String obtenerSimbolo(boolean blanca, String simbolo) {

        if (blanca) {
            return simbolo+"B";
        } else {
            return simbolo+"N";
        }
    }

    public boolean esBlanca() {
        return blanca;
    }

    public String getSimbolo() {
        return simbolo;
    }

    @Override
    public boolean movimientoValido(Tablero tablero, int fi, int ci, int ff, int cf) {
        return false;
    }
}
