
package com.mycompany.ivan_estructura;


public class RoundRobinSinLibreria {
    public static void main(String[] args) {
        int[] procesos = {10, 5, 8}; // tiempos de ejecución de los procesos
        int quantum = 3;
        int n = procesos.length;
        int[] tiempoRestante = new int[n];
        int tiempoTotal = 0;

        // Copiar los tiempos iniciales
        for (int i = 0; i < n; i++) {
            tiempoRestante[i] = procesos[i];
        }

        System.out.println("Simulación Round Robin (sin librerías)");
        while (true) {
            boolean terminado = true;

            for (int i = 0; i < n; i++) {
                if (tiempoRestante[i] > 0) {
                    terminado = false;

                    if (tiempoRestante[i] > quantum) {
                        tiempoTotal += quantum;
                        tiempoRestante[i] -= quantum;
                        System.out.println("Proceso " + (i + 1) + " ejecutado por " + quantum + " unidades.");
                    } else {
                        tiempoTotal += tiempoRestante[i];
                        System.out.println("Proceso " + (i + 1) + " finalizado en " + tiempoTotal + " unidades de tiempo.");
                        tiempoRestante[i] = 0;
                    }
                }
            }

            if (terminado)
                break;
        }
    }
}