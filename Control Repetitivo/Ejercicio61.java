/* Diseñe un algoritmo o programa que permita calcular la multiplicación de dos números, utilizando el 
método de la multiplicación Rusa, el cual consiste en multiplicar por dos el multiplicando y dividir 
entre dos el multiplicador hasta que el multiplicador tome el valor 1.  Durante este proceso, se deben 
sumar todos los multiplicandos correspondientes a multiplicadores impares y este resultado es el de 
la multiplicación. Ejemplo: 
a. 25 x 7 = 175 
b. 25  7
c. 12  14
d. 6   28
e. 3   56
f. 1   112  */

public class Ejercicio61 {

    public static void main(String[] args) {

        int multiplicador;
        int multiplicando;

        int resultado = 0;

        System.out.print("Ingrese el multiplicador: ");
        multiplicador = Integer.parseInt(System.console().readLine());

        System.out.print("Ingrese el multiplicando: ");
        multiplicando = Integer.parseInt(System.console().readLine());

        do {

            if (multiplicador % 2 != 0) {
                resultado = resultado + multiplicando;
            }

            multiplicando = multiplicando * 2;

            multiplicador = multiplicador / 2;

        } while (multiplicador >= 1);

        System.out.println("Resultado de la multiplicación: " + resultado);
    }
    
}
