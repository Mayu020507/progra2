package Ajedrez;

public class Tablero {

    private Pieza[][] tablero;
    private boolean turnoBlancas;

    public Tablero() {

        tablero = new Pieza[8][8];
        turnoBlancas = true;
        
        tablero[0][0] = new Torre(false);
        tablero[0][1] = new Caballo(false);
        tablero[0][2] = new Alfil(false);
        tablero[0][3] = new Reina(false);
        tablero[0][4] = new Rey(false);
        tablero[0][5] = new Alfil(false);
        tablero[0][6] = new Caballo(false);
        tablero[0][7] = new Torre(false);

        for (int i = 0; i < 8; i++) {
            tablero[1][i] = new Peon(false);
        }

        tablero[7][0] = new Torre(true);
        tablero[7][1] = new Caballo(true);
        tablero[7][2] = new Alfil(true);
        tablero[7][3] = new Reina(true);
        tablero[7][4] = new Rey(true);
        tablero[7][5] = new Alfil(true);
        tablero[7][6] = new Caballo(true);
        tablero[7][7] = new Torre(true);

        for (int i = 0; i < 8; i++) {
            tablero[6][i] = new Peon(true);
        }
    }

    public Pieza getPieza(int fila, int columna) {
        return tablero[fila][columna];
    }

    public boolean esTurnoBlancas() {
        return turnoBlancas;
    }

    public void mostrarTablero() {

        System.out.println("\n       1   2   3   4   5   6   7   8");
        System.out.println("     ----------------------------------");
        for (int i = 0; i < 8; i++) {

            System.out.print("   " + (char) ('A' + i) + "| ");

            for (int j = 0; j < 8; j++) {

                if (tablero[i][j] == null) {
                    System.out.print(" --  ");
                } else {
                    System.out.print(" " + tablero[i][j].getSimbolo() + "  ");
                }
            }

            System.out.println("|");
        }
        System.out.println("     ----------------------------------");
    }

    public boolean moverPieza(int fi, int ci, int ff, int cf) {

        if (fi < 0 || fi >= 8 || ci < 0 || ci >= 8 ||
            ff < 0 || ff >= 8 || cf < 0 || cf >= 8) {

            return false;
        }

        if (fi == ff && ci == cf) {
            return false;
        }
        if (tablero[fi][ci] == null) {
            return false;
        }
        if (tablero[fi][ci].esBlanca() != turnoBlancas) {
            return false;
        }
        if (tablero[ff][cf] != null) {

            if (tablero[fi][ci].esBlanca() == tablero[ff][cf].esBlanca()) {
                return false;
            }
        }

        if (!tablero[fi][ci].movimientoValido(this, fi, ci, ff, cf)) {
            return false;
        }

        tablero[ff][cf] = tablero[fi][ci];
        tablero[fi][ci] = null;

        if (turnoBlancas) {
            turnoBlancas = false;
        } else {
            turnoBlancas = true;
        }

        return true;
    }
}