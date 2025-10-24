

package com.mycompany.ivan_estructura2;

import java.util.LinkedList;
import java.util.Queue;

class Proceso {
    String nombre;
    int tiempoRestante;

    public Proceso(String nombre, int tiempo) {
        this.nombre = nombre;
        this.tiempoRestante = tiempo;
    }
}

public class RoundRobinConLibreria {
    public static void main(String[] args) {
        Queue<Proceso> cola = new LinkedList<>();
        cola.add(new Proceso("P1", 10));
        cola.add(new Proceso("P2", 5));
        cola.add(new Proceso("P3", 8));

        int quantum = 3;
        int tiempoTotal = 0;

        System.out.println("Simulación Round Robin (con librerías)");

        while (!cola.isEmpty()) {
            Proceso p = cola.poll(); // saca el primero
            if (p.tiempoRestante > quantum) {
                tiempoTotal += quantum;
                p.tiempoRestante -= quantum;
                System.out.println(p.nombre + " ejecutado por " + quantum + " unidades. Resta " + p.tiempoRestante);
                cola.add(p); // se vuelve a poner al final de la cola
            } else {
                tiempoTotal += p.tiempoRestante;
                System.out.println(p.nombre + " finalizado en " + tiempoTotal + " unidades de tiempo.");
            }
        }
    }
}