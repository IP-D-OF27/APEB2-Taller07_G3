
import java.util.Random;

/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes, 
 * de los cuales al finalizar el ciclo, la Dirección de la carrera de 
 * Computación a solicitado las siguientes estadísticas en función a los 
 * promedios obtenidos del ciclo por estudiantes (use 1 arreglo, no matrices, 
 * y para el promedio por estudiante, no ingrese el valor, si se debe autogenerar).

Promedio del ciclo, del paralelo C.
Listado de estudiantes con su nota por encima del promedio.
Listado de estudiantes con su nota por debajo del promedio.
Estudiante con la mejor calificación.
Estudiante con la calificación mas baja."
 * @author Diego Loaiza y Andy Correa
 * @version 1.0
 */

public class Ejercicios07 {
    public static void main(String[] args) {
        Random ale = new Random();
        String[] estudiantes = {"Diego", "Maria", "Sofia", "Carla", "Mateo", 
                "Carlos", "Romeo", "Teo", "Teresa", "Jeremi", "Ana", "Andy", 
                "Alejandro", "Roberto", "Rodrigo", "Martina", "Alfonsina", "Penelope",
                "Tendou", "Kim", "Nanase", "Guido", "Estalin", "Brandon"};
        double[] notas = new double[estudiantes.length];
        double suma = 0, promedio, mayor = 0, menor = 10;
        int iMayor = 0, iMenor = 0;
        for (int i = 0; i < notas.length; i++) {
            notas[i] = ale.nextDouble() * 10;
            notas[i] = Math.round(notas[i] * 100.0) / 100.0;
            suma = suma + notas[i];
            if (notas[i] > mayor){
                mayor = notas[i];
                iMayor = i;
            }
            if (notas[i] < menor){
                menor = notas[i];
                iMenor = i;
            }
        }
        promedio = suma / notas.length;
        System.out.printf("Promedio del paralelo C: %.2f%n", promedio);
        System.out.println("\n-------ESTUDIANTES POR ENCIMA DEL PROMEDIO-------");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > promedio) {
                System.out.println("Estudiante: " + estudiantes[i] + " ---> Nota: " + notas[i]);
            }
        }
        System.out.println("\n-------ESTUDIANTES POR DEBAJO DEL PROMEDIO-------");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < promedio) {
                System.out.println("Estudiante: " + estudiantes[i] + " ---> Nota: " + notas[i]);
            }
        }
        System.out.println("\n-------MEJOR CALIFICACION-------");
        System.out.println("Estudiante: " + estudiantes[iMayor] + " ---> Nota: " + mayor);
        System.out.println("\n-------PEOR CALIFICACION-------");
        System.out.println("Estudiante: " + estudiantes[iMenor] + " ---> Nota: " + menor);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run-single:
Promedio del paralelo C: 4,48

-------ESTUDIANTES POR ENCIMA DEL PROMEDIO-------
Estudiante: Maria ---> Nota: 9.51
Estudiante: Carlos ---> Nota: 10.0
Estudiante: Andy ---> Nota: 9.58
Estudiante: Roberto ---> Nota: 6.53
Estudiante: Rodrigo ---> Nota: 4.98
Estudiante: Martina ---> Nota: 7.18
Estudiante: Alfonsina ---> Nota: 6.59
Estudiante: Tendou ---> Nota: 8.74
Estudiante: Guido ---> Nota: 8.32

-------ESTUDIANTES POR DEBAJO DEL PROMEDIO-------
Estudiante: Diego ---> Nota: 4.06
Estudiante: Sofia ---> Nota: 3.28
Estudiante: Carla ---> Nota: 4.09
Estudiante: Mateo ---> Nota: 0.02
Estudiante: Romeo ---> Nota: 0.56
Estudiante: Teo ---> Nota: 3.38
Estudiante: Teresa ---> Nota: 2.11
Estudiante: Jeremi ---> Nota: 2.16
Estudiante: Ana ---> Nota: 3.46
Estudiante: Alejandro ---> Nota: 1.91
Estudiante: Penelope ---> Nota: 3.38
Estudiante: Kim ---> Nota: 2.71
Estudiante: Nanase ---> Nota: 0.33
Estudiante: Estalin ---> Nota: 0.73
Estudiante: Brandon ---> Nota: 3.94

-------MEJOR CALIFICACION-------
Estudiante: Carlos ---> Nota: 10.0

-------PEOR CALIFICACION-------
Estudiante: Mateo ---> Nota: 0.02
BUILD SUCCESSFUL (total time: 0 seconds)
 */