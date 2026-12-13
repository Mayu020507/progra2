package Ajedrez;

import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Tablero tablero = new Tablero();
        System.out.println("================================");
        System.out.println("       JUEGO DE AJEDREZ");
        System.out.println("================================");
        tablero.mostrarTablero();

        while (true) {
            System.out.println("\nJugador 1: Blancas");
            System.out.println("Jugador 2: Negras");
            if (tablero.esTurnoBlancas()) {
                System.out.println("\nTurno de las piezas blancas");
            } else {
                System.out.println("\nTurno de las piezas negras");
            }
            System.out.println("\nIngrese X para salir del juego.");
            System.out.print("Ingrese la fila inicial (A-H): ");
            String filaInicial = entrada.next().toUpperCase();

            if (filaInicial.equals("X")) {
                break;
            }

            if (filaInicial.length() != 1 ||
                filaInicial.charAt(0) < 'A' ||
                filaInicial.charAt(0) > 'H') {

                System.out.println("Fila incorrecta.");
                continue;
            }

            System.out.print("Ingrese la columna inicial (1-8): ");
            int columnaInicial = entrada.nextInt();
            System.out.print("Ingrese la fila final (A-H): ");
            String filaFinal = entrada.next().toUpperCase();
            if (filaFinal.length() != 1 ||
                filaFinal.charAt(0) < 'A' ||
                filaFinal.charAt(0) > 'H') {
                System.out.println("Fila incorrecta.");
                continue;
            }
            System.out.print("Ingrese la columna final (1-8): ");
            int columnaFinal = entrada.nextInt();
            int fi = filaInicial.charAt(0) - 'A';
            int ff = filaFinal.charAt(0) - 'A';
            int ci = columnaInicial - 1;
            int cf = columnaFinal - 1;

            if (tablero.moverPieza(fi, ci, ff, cf)) {
                System.out.println("\nMovimiento realizado correctamente.");
            } else {
                System.out.println("\nMovimiento no valido. Intente nuevamente.");
            }
            tablero.mostrarTablero();
        }

        System.out.println("\nGracias por jugar ajedrez.");
    }
}