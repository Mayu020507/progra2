package Ajedrez;

public class Reina extends Pieza {

    public Reina(boolean blanca) {
        super(blanca, obtenerSimbolo(blanca, "D"));
    }

    @Override
    public boolean movimientoValido(Tablero tablero, int fi, int ci, int ff, int cf) {

        Torre torre = new Torre(blanca);
        Alfil alfil = new Alfil(blanca);

        if (torre.movimientoValido(tablero, fi, ci, ff, cf)) {
            return true;
        }

        if (alfil.movimientoValido(tablero, fi, ci, ff, cf)) {
            return true;
        }

        return false;
    }
}