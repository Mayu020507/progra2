package Ajedrez;

public class Torre extends Pieza {

    public Torre(boolean blanca) {
        super(blanca, obtenerSimbolo(blanca, "T"));
    }

    @Override
    public boolean movimientoValido(Tablero tablero, int fi, int ci, int ff, int cf) {

        if (fi != ff && ci != cf) {
            return false;
        }

        if (fi == ff) {

            int inicio;
            int fin;

            if (ci < cf) {
                inicio = ci + 1;
                fin = cf;
            } else {
                inicio = cf + 1;
                fin = ci;
            }

            for (int i = inicio; i < fin; i++) {

                if (tablero.getPieza(fi, i) != null) {
                    return false;
                }
            }

        } else {

            int inicio;
            int fin;

            if (fi < ff) {
                inicio = fi + 1;
                fin = ff;
            } else {
                inicio = ff + 1;
                fin = fi;
            }

            for (int i = inicio; i < fin; i++) {

                if (tablero.getPieza(i, ci) != null) {
                    return false;
                }
            }
        }

        return true;
    }
}