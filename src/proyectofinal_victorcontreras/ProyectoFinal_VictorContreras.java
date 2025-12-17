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
public static int columna = 9;
public static int[][] matrizLaberinto = new int[filas][columna];
public static  ArrayList<String> eventos = new ArrayList<>();
public static Jugador jugador = new Jugador();
    public static void main(String[] args) {
        reiniciarJuego();
        Mostrarmenu();
    }
    public static void Mostrarmenu(){
        System.out.println("---Menu---");
        System.out.println("1. Jugar ");
        System.out.println("2. Eventos ");
        System.out.println("3. Reiniciar juego ");
        System.out.println("4. Salir");
        
        int op = leer.nextInt();
        switch(op){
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
                System.out.println(" Terminaste el juego ");
                return;
        }
        Mostrarmenu();
    }
    public static void generarLaberinto(){
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columna; j++) {
                matrizLaberinto[i][j] = (int) (Math.random() *4);
            }
        }
        matrizLaberinto[0][0] = 0;
        matrizLaberinto[filas -1 ][columna -1] = 0;
    }
    public static void imprimirLaberinto(){
        System.out.println(" LABERINTO ");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columna; j++) {
                if (i == jugador.fila && j == jugador.columna ) {
                    System.out.println(" j ");
                    
                }else{
                    System.out.print(" "+matrizLaberinto[i][j]+" ");
                }
            }
            System.out.println();
        }
    }
    public static void mostrarEventos(){
        System.out.println("Eventos");
        if (eventos.size() == 0) {
            System.out.println(" No tienes eventos ");
            
        }else{
            for (int i = 0; i < eventos.size(); i++) {
                System.out.println("  -  "+eventos.get(i));
            }
        }
    }
    public static void moverJugador(){
        int movi;
        do {
            System.out.println("Movimientos ");
            System.out.println("1. Arriba");
            System.out.println("2. Abajo");
            System.out.println("3. Izquierda");
            System.out.println("4. Derecha");
            movi = leer.nextInt();
        } while (movi <1 || movi > 4);
        int nuevaFila = jugador.fila;
        int nuevaColumna = jugador.columna;
        if (movi == 1) {
            nuevaFila--;
        }else if (movi == 2) {
            nuevaFila++;
        }else if (movi == 3) {
            nuevaColumna--;
        }else if (movi == 4) {
            nuevaColumna ++;
        }
        validar();
        if (matrizLaberinto[jugador.fila][jugador.columna] == 2) {
            eventos.add("Encontró un tesoro");
            matrizLaberinto[jugador.fila][jugador.columna] = 0;
        }
        if (matrizLaberinto[jugador.fila][jugador.columna] == 3) {
            eventos.add("Cayó en una trampa");
        }
        esMeta();
        imprimirLaberinto();
    }
    public static void validar() {
        if (jugador.fila < 0) {
            jugador.fila = 0;
        }
        if (jugador.fila >= filas) {
            jugador.fila = filas - 1;
        }
        if (jugador.columna < 0) {
            jugador.columna = 0;
        }
        if (jugador.columna >= columna) {
            jugador.columna = columna - 1;
        }
    }
    public static void contarTesoros(){
        int total = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columna; j++) {
                if (matrizLaberinto[i][j]==2) {
                    total++;
                    
                }
            }
            System.out.println("Total de tesoros: "+total);
            
        }
    }
    public static void contarTrampas(){
        int total = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columna; j++) {
                if (matrizLaberinto[i][j] == 3) {
                    total++;
                }
            }
            System.out.println("Total de trampas: " + total);
        }
    }
    public static void esMeta(){
        if (jugador.fila == filas -1 && jugador.columna == columna -1) {
            System.out.println("LLEGASTE A LA META");
            eventos.add("LLego a la meta");
        }else{
            System.out.println("Todavia no llegas a la meta");
        }
    }
    public static void reiniciarJuego(){
        generarLaberinto();
        jugador = new Jugador();
        eventos.clear();// para limpiar la lista de eventos asi no se combinan
        System.out.println("Reiniciando Juego");
    }   
    
}
