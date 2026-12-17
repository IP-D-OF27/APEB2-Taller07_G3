import java.util.Arrays;
import java.util.Scanner;
/**
 * Ejercicio 03: Genera una aplicación que permita ingresar valores a un arreglo 
 * de cadenas. El arreglo almacena el número de elementos que el usuario lo 
 * disponga. Se puede plantear el escenario que se ingresen nombres de marcas 
 * de vehículos.

Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe 
* permitir ingresar ese número de elementos.

Considerar las siguientes excepciones, no se contabilizan dentro del número de 
* elementos, marcas que empiecen con las letras A, C, T.
 * @author Andy Correa & Diego Loaiza
 * @version 1.0
 */

public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamanio = 0;
        String marca;
        System.out.print("Dame tamaño: ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while(true){
                System.out.print("Deme marcas: ");
                marca = tcl.next();
                char inicial = marca.charAt(0);
                if (inicial != 'A' && inicial != 'C' && inicial != 'T')
                    break;
                else
                    System.out.println("Error marca");
            }
            marcas[i] = marca;
        }
        System.out.println("MARCAS VALIDAS: " + Arrays.toString(marcas));
        }
    }

/***
 * EVIDENCIA DEL RUN:
 * run:
Dame tama�o: 3
Deme marcas: Toyota
Error marca
Deme marcas: Mishuvivhi
Deme marcas: Kia
Deme marcas: Amor
Error marca
Deme marcas: BMW
MARCAS VALIDAS: [Mishuvivhi, Kia, BMW]
BUILD SUCCESSFUL (total time: 1 minute 10 seconds)
 */