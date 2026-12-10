
import java.util.Scanner;

/**
 * Ejercicio 01: "Escriba un programa que permita presentar la siguiente serie:
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 * @author Diego Loaiza, Andy Correa
 * @version 1.0
 */


import java.util.Scanner;

public class Ejercicio02_Serie {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int numrs=2, a=0, fib=1, b=1, lim, contP=1;
        int numPrimo;

        System.out.print("Ingrese el limite: ");
        lim = tcl.nextInt();

        for (int i = 1; i <= lim; i++) {
            System.out.print(fib + ", ");
            fib = a+b;
            a = b;
            b = fib;
        }

        System.out.println("");

        while (contP <= lim){
            boolean primo = true;

            for (int i = 2; i < numrs; i++) {
                if(numrs % i == 0){
                    primo = false;
                    break;
                }
            }

            if(primo){
                System.out.print(numrs + ", ");
                contP++;
            }

            numrs++;
        }
        System.out.println("");

        a = 0;
        fib = 1;
        b = 1;
        numPrimo = 2;
        contP = 0;

        for (int i = 1; i <= lim; i++) {
            boolean primo = false;

            while (!primo) {
                primo = true;

                for (int j = 2; j < numPrimo; j++) {
                    if (numPrimo % j == 0) {
                        primo = false;
                        break;
                    }
                }

                if (!primo) {
                    numPrimo++;
                }
            }

            System.out.print(fib + "/" + numPrimo);

            if (i < lim) {
                System.out.print(", ");
            }

            fib = a+b;
            a = b;
            b = fib;

            numPrimo++;
        }
        System.out.println("");
    }
}


/***
 * EVIDENCIA DEL RUN:
Ingrese el limite: 10
1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 
2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 34/23, 55/29
BUILD SUCCESSFUL (total time: 3 seconds)

 */