/**
 * Ejercicio 04: Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la medía aritmética.

int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 * @author Andy Correa & Diego Loaiza
 * @version 1.0
 */

public class Ejercicio04 {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0, arriba = 0, abajo = 0;
        double promedio = 0;
        for (int num : arreglo) {
            sumatoria += num;
        }
        promedio = sumatoria / arreglo.length;
        for (int num : arreglo) {
            if(num > promedio)
                arriba++;
            else
                abajo++;
        }
        System.out.println("Arriba de " + promedio + " hay: "+arriba);
        System.out.println("Debajo de " + promedio + " hay: "+abajo);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Arriba de 9.0 hay: 8
Debajo de 9.0 hay: 5
BUILD SUCCESSFUL (total time: 1 second)
 */