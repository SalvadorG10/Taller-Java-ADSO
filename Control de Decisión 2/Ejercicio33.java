/*en una tienda efectúan un descuento a los clientes dependiendo del monto de la compra.  El 
descuento se efectúa con base en el siguiente criterio: 
a. Si el monto es inferior a $500, no hay descuento. 
b. Si está comprendido entre $500 y $1000 inclusive, se hace un descuento del 5% 
c. 
Si está comprendido entre $1000 y $7000 inclusive, se hace un descuento del 11% 
d. Si está comprendido entre $7000 y $15000 inclusive, el descuento es del 
18% 
e. Si el monto es mayor a $15000, hay un 25% de descuento. 
Calcule y muestre el nombre del cliente, el monto de la compra, monto a pagar y descuento recibido. */

import java.util.Scanner;

public class Ejercicio33 {
     public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);

        String nombre;
        double monto, descuento, montoDescuento, montoPagar;

        System.out.print("Ingrese el nombre del cliente: ");
        nombre = lapiz.nextLine();

        System.out.print("Ingrese el monto de la compra: ");
        monto = lapiz.nextDouble();

        if (monto < 500) {
            descuento = 0;
        } else if (monto <= 1000) {
            descuento = 0.05;
        } else if (monto <= 7000) {
            descuento = 0.11;
        } else if (monto <= 15000) {
            descuento = 0.18;
        } else {
            descuento = 0.25;
        }

        montoDescuento = monto * descuento;
        montoPagar = monto - montoDescuento;

        System.out.println("\n--- RESULTADO ---");
        System.out.println("Cliente: " + nombre);
        System.out.println("Monto de la compra: $" + monto);
        System.out.println("Descuento recibido: $" + montoDescuento);
        System.out.println("Monto a pagar: $" + montoPagar);

        lapiz.close();

     }
    }

