/*Se tienen 4 dígitos en las variables A, B, C, D que forman un entero positivo N.  Se desea redondear 
N a la centena más próxima y mostrar el resultado.  Considere los siguientes ejemplos:  Si A es 2, B 
es 3, C es 6 y D es 2, entonces N es 2362 y el resultado redondeado es 2400.  Si N es 2342, el 
resultado redondeado será 2300 y si N es 2962, el resultado redondeado será 3000.  */

import java.util.Scanner;

public class Ejercicio30 {

     public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);

        int A, B, C, D, N, Total;

        System.out.print("Ingrese el valor de A: ");
        A = lapiz.nextInt();

        System.out.print("Ingrese el valor de B: ");
        B = lapiz.nextInt();

        System.out.print("Ingrese el valor de C: ");
        C = lapiz.nextInt();

        System.out.print("Ingrese el valor de D: ");
        D = lapiz.nextInt();

        N = (A*1000) + (B*100) + (C*10) + D;

        if ( C < 5 ) {

            Total = (N/100) * 100;
        }

        else {

            Total = ((N/100) + 1)*100;
        }

        System.out.println("N = " + N);
        System.out.println("Resultado redondeado = " +Total);
    
    }

}