package Ajedrez;

public class Caballo extends Pieza {

    public Caballo(boolean blanca) {
        super(blanca, obtenerSimbolo(blanca, "C"));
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

        if (diferenciaFila == 2 && diferenciaColumna == 1) {
            return true;
        }

        if (diferenciaFila == 1 && diferenciaColumna == 2) {
            return true;
        }

        return false;
    }
}
