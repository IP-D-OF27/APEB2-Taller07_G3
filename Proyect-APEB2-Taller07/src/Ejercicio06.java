
import java.util.Scanner;

/**
 * Ejercicio 06: "Analice el siguiente código

Scanner entrada = new Scanner(System.in);
String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
String inicial;
boolean bandera = true;
while(bandera){
    System.out.println("Ingrese una letra");
    inicial = entrada.nextLine();
 }
Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario ingrese 
* por teclado una letra que coincida con la primera letra de los "nombres" 
* contenidos en del arreglo estudiantes. Debe usar un ciclo repetitivo para 
* recorrer el arreglo estudiantes, y no quemar de forma constante dichas iniciales, 
* imagine que estudiantes podría contener millón de nombres, por lo que fijar 
* iniciales, es ineficiente."
 * @author Andy Correa & Diego Loaiza
 * @version 1.0
 */

public class Ejercicio06 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
        String inicial;
        boolean bandera = true;
        while(bandera){
            System.out.print("Ingrese una letra: ");
            inicial = tcl.nextLine();
            for(int i = 0; i < estudiantes.length; i++){
                if(inicial.equalsIgnoreCase(estudiantes[i].substring(0, 1))){
                    bandera = false;
                    System.out.println("Estudiante encontrado: " + estudiantes[i]);
                    break;
                }
            }
            if (bandera == true)
                System.out.println("La letra no coincide con la inicial de ningun nombre");
        }
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run-single:
Ingrese una letra: Ñ
La letra no coincide con la inicial de ningun nombre
Ingrese una letra: W
La letra no coincide con la inicial de ningun nombre
Ingrese una letra: a
Estudiante encontrado: Alcides
BUILD SUCCESSFUL (total time: 9 seconds)

 */
         