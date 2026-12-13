package Ajedrez;

public class Rey extends Pieza {

    public Rey(boolean blanca) {
        super(blanca, obtenerSimbolo(blanca, "R"));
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

        if (diferenciaFila <= 1 && diferenciaColumna <= 1) {
            return true;
        }

        return false;
    }
}

