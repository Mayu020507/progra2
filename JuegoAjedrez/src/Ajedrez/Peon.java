package Ajedrez;

public class Peon extends Pieza {

    public Peon(boolean blanca) {
        super(blanca, obtenerSimbolo(blanca, "P"));
    }

    @Override
    public boolean movimientoValido(Tablero tablero, int fi, int ci, int ff, int cf) {

        int direccion;
        int filaInicial;

        if (blanca) {
            direccion = -1;
            filaInicial = 6;
        } else {
            direccion = 1;
            filaInicial = 1;
        }

        if (ci == cf && tablero.getPieza(ff, cf) == null) {

            if (ff == fi + direccion) {
                return true;
            }

            if (fi == filaInicial && ff == fi + (2 * direccion)) {

                if (tablero.getPieza(fi + direccion, ci) == null) {
                    return true;
                }
            }
        }

        if ((cf == ci + 1 || cf == ci - 1) && ff == fi + direccion) {

            if (tablero.getPieza(ff, cf) != null) {
                return true;
            }
        }

        return false;
    }
}