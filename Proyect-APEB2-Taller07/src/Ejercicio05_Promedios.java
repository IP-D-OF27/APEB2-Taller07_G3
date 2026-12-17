/**
 * Ejercicio 07: "Dados los siguientes arreglos

double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez", 
* "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"};
Genere los datos para el arreglo

String[] promediosCualitativos = new String[7];

Promedio Regular son todas las notas >=0 y <=5.9
Promedio Bueno son todas las notas >=6 y <=8.9
Promedio Sobresaliente son todas las notas >=9 y <=10
Finalmente presentar un reporte como el que sigue:

Kimberly Gonzalez promedio: 10,00 promedio cualitativo ?
Mark Hogan promedio: 10,00 promedio cualitativo ?
Teresa Martinez promedio: 9,10 promedio cualitativo ?
Julia Johnson promedio: 7,00 promedio cualitativo ?
Mark Cook promedio: 6,10 promedio cualitativo ?
Jennifer Manning promedio: 4,00 promedio cualitativo ?
Juan Vasquez promedio: 8,00 promedio cualitativo ?"
 * @author NombreAutor
 * @version 1.0
 */

public class Ejercicio05_Promedios {
    public static void main(String[] args) {
        double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
        String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan", 
            "Teresa Martinez", "Julia Johnson", "Mark Cook", "Jennifer Manning", 
            "Juan Vasquez"};
        String[] promediosCualitativos = new String[7];
        for (int i = 0; i < promediosCualitativos.length; i++) {
            if (promedios[i] >= 0 && promedios[i] <= 5.9)
                promediosCualitativos[i] = estudiantes[i] + ": " + promedios[i] + " Promedio Regular";
            else if ( promedios[i] >= 6 && promedios[i] <= 8.9)
                promediosCualitativos[i] = estudiantes[i] + ": " + promedios[i] + " Promedio Bueno";
            else 
                promediosCualitativos[i] = estudiantes[i] + ": " + promedios[i] + " Promedio Sobresaliente";
            System.out.println(promediosCualitativos[i]);
        }
        
                


    }
}

/***
 * EVIDENCIA DEL RUN:
 * run-single:
Kimberly Gonzalez: 10.0 Promedio Sobresaliente
Mark Hogan: 10.0 Promedio Sobresaliente
Teresa Martinez: 9.1 Promedio Sobresaliente
Julia Johnson: 7.0 Promedio Bueno
Mark Cook: 6.1 Promedio Bueno
Jennifer Manning: 4.0 Promedio Regular
Juan Vasquez: 8.0 Promedio Bueno
BUILD SUCCESSFUL (total time: 6 seconds)
 */