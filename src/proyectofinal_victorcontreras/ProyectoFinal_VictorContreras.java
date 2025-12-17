/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal_victorcontreras;

import java.util.Scanner;
import java.util.ArrayList;

public class ProyectoFinal_VictorContreras {

    public static Scanner leer = new Scanner(System.in);
    public static int filas = 9;
    public static int columnas = 9;
    public static int[][] matrizLaberinto = new int[filas][columnas];
    public static ArrayList<String> eventos = new ArrayList<>();
    public static Jugador jugador = new Jugador();

    public static void main(String[] args) {
        reiniciarJuego();
        mostrarMenu();
    }

    public static void mostrarMenu() {
        System.out.println("--- MENU ---");
        System.out.println("1. Jugar");
        System.out.println("2. Ver eventos");
        System.out.println("3. Reiniciar juego");
        System.out.println("4. Salir");

        int op = leer.nextInt();

        switch (op) {
            case 1:
                moverJugador();
                break;
            case 2:
                mostrarEventos();
                break;
            case 3:
                reiniciarJuego();
                break;
            case 4:
                System.out.println("Terminaste el juego");
                return;
            default:
                System.out.println("Opción inválida");
        }

        mostrarMenu(); // recursividad
    }

    public static void generarLaberinto() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matrizLaberinto[i][j] = (int) (Math.random() * 4);
            }
        }
        matrizLaberinto[0][0] = 0;
        matrizLaberinto[filas - 1][columnas - 1] = 0;
        
        int i = 0;
        int j = 0;

        while (i < filas - 1 || j < columnas - 1) {
            matrizLaberinto[i][j] = 0;

            if (i == filas - 1) {
                j++; // solo derecha
            } else if (j == columnas - 1) {
                i++; // solo abajo
            } else {
                int dir = (int) (Math.random() * 2);
                if (dir == 0) {
                    j++; // derecha
                } else {
                    i++; // abajo
                }
            }
        }

        matrizLaberinto[i][j] = 0; // meta
    }

    public static void imprimirLaberinto() {
        System.out.println("LABERINTO");
        System.out.println("Vidas: "+jugador.vidas);
        System.out.println("Dinero: "+jugador.dinero);
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (i == jugador.fila && j == jugador.columna) {
                    System.out.print(" J ");
                } else {
                    System.out.print(" " + matrizLaberinto[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void moverJugador() {
        boolean enMeta = false;
        while (!enMeta) {
            imprimirLaberinto();

            int mov;
            do {
                System.out.println("Movimientos");
                System.out.println("1. Arriba");
                System.out.println("2. Abajo");
                System.out.println("3. Izquierda");
                System.out.println("4. Derecha");
                mov = leer.nextInt();
            } while (mov < 1 || mov > 4);

            int nuevaFila = jugador.fila;
            int nuevaColumna = jugador.columna;

            if (mov == 1) {
                nuevaFila--;
            } else if (mov == 2) {
                nuevaFila++;
            } else if (mov == 3) {
                nuevaColumna--;
            } else if (mov == 4) {
                nuevaColumna++;
            }

            // validar los limites del mapa
            if (nuevaFila < 0 || nuevaFila >= filas || nuevaColumna < 0 || nuevaColumna >= columnas) {
                System.out.println("Movimiento fuera del mapa");
                continue;
            }

            // validar las paredes
            if (matrizLaberinto[nuevaFila][nuevaColumna] == 1) {
                System.out.println("Hay una pared");
                continue;
            }

            // mover el jugador
            jugador.fila = nuevaFila;
            jugador.columna = nuevaColumna;

            // para encontrar el tesoro
            if (matrizLaberinto[jugador.fila][jugador.columna] == 2) {
                int dineroGanado = (int) (Math.random() * 10) + 1;// esto es para que el usuario pueda salir con dinero del laberinto 
                jugador.dinero += dineroGanado;
                System.out.println("Encontraste un tesoro");
                eventos.add("Encontró un tesoro y gano " + dineroGanado);
                eventos.add("Tesoro! Ganaste " + dineroGanado);
                matrizLaberinto[jugador.fila][jugador.columna] = 0;
            }

            // trampa
            if (matrizLaberinto[jugador.fila][jugador.columna] == 3) {
                jugador.vidas--;
                System.out.println("Caíste en una trampa -1");
                eventos.add("Cayo en una trampa");
                continue;
                
            }
            if (jugador.vidas <=0) {
                System.out.println("Te quedaste sin vida ");
                eventos.add("Perdio se que sin vidas ");
                break;
                
            }

            // meta
            if (jugador.fila == filas - 1 && jugador.columna == columnas - 1) {
                System.out.println("LLEGASTE A LA META!");
                eventos.add("Salio con tanto dinero: "+jugador.dinero);
                enMeta = true;
            }
        }
    }

    public static void mostrarEventos() {
        System.out.println("EVENTOS");
        if (eventos.size() == 0) {
            System.out.println("No hay eventos");
        } else {
            for (int i = 0; i < eventos.size(); i++) {
                System.out.println("- " + eventos.get(i));
            }
        }
    }

    public static void contarTesoros() {
        int total = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matrizLaberinto[i][j] == 2) {
                    total++;
                }
            }
        }
        System.out.println("Total de tesoros: " + total);
    }

    public static void contarTrampas() {
        int total = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matrizLaberinto[i][j] == 3) {
                    total++;
                }
            }
        }
        System.out.println("Total de trampas: " + total);
    }

    public static void esMeta() {
        if (jugador.fila == filas - 1 && jugador.columna == columnas - 1) {
            System.out.println("Llegaste a la meta");
        } else {
            System.out.println("Aún no llegas a la meta");
        }
    }

    public static void reiniciarJuego() {
        generarLaberinto();
        jugador = new Jugador();
        eventos.clear();
        System.out.println("Juego reiniciado");
    }
}
