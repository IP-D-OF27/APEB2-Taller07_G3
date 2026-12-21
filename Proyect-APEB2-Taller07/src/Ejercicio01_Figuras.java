import java.util.Scanner;
/**
 * Ejercicio 01: Con el objetivo practicar el uso del ciclo repetitivo for, se
 * propone que dado un límite, se presenten las siguientes figuras. Por ejemplo
 * si el límite es 4:
 *
 * Figura 1:
 *
 *
 **
 ***
 ****
 * Figura 2:
 *
 *
 ***
 *****
 *******
 * Figura 3:
 *
 *
 ***
 *****
 *******
 *****
 ***
 *
 * @author Andy Correa & Diego Loaiza
 * @version 1.0
 */
public class Ejercicio01_Figuras {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim;
        System.out.print("Deme Lim: ");
        lim = tcl.nextInt();
        //Figura 1 y su run:
        /*System.out.println("Figura 1");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        run:
        Deme Lim: 4
Figura 1
*
**
***
****
BUILD SUCCESSFUL (total time: 5 seconds)*/
        
        //figura 2 y su run
        /*System.out.println("Figura 2");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");   
            }
            for (int j = 1; j <= (2*i-1); j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        run:
        run-single:
Deme Lim: 4
Figura 2
   *
  ***
 *****
*******
BUILD SUCCESSFUL (total time: 1 second)*/
        
        //figura 3 y su run
        System.out.println("Figura 3");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        for (int i = lim - 1; i >= 1; i--) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();   
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run-single:
Deme Lim: 4
Figura 3
   *
  ***
 *****
*******
 *****
  ***
   *
BUILD SUCCESSFUL (total time: 1 second)

 */
