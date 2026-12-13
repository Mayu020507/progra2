package Ajedrez;

public class Alfil extends Pieza {

    public Alfil(boolean blanca) {
        super(blanca, obtenerSimbolo(blanca, "A"));
    }

    @Override
    public boolean movimientoValido(Tablero tablero, int fi, int ci, int ff, int cf) {

        int diferenciaFila = ff - fi;
        int diferenciaColumna = cf - ci;

        if (diferenciaFila < 0) {
            diferenciaFila = diferenciaFila * -1;
        }

        if (diferenciaColumna < 0) {
            diferenciaColumna = diferenciaColumna * -1;
        }

        if (diferenciaFila != diferenciaColumna) {
            return false;
        }

        int pasoFila;
        int pasoColumna;

        if (ff > fi) {
            pasoFila = 1;
        } else {
            pasoFila = -1;
        }

        if (cf > ci) {
            pasoColumna = 1;
        } else {
            pasoColumna = -1;
        }

        int fila = fi + pasoFila;
        int columna = ci + pasoColumna;

        while (fila != ff && columna != cf) {

            if (tablero.getPieza(fila, columna) != null) {
                return false;
            }

            fila = fila + pasoFila;
            columna = columna + pasoColumna;
        }

        return true;
    }
}