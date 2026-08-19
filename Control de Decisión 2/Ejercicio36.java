/* Dada una cantidad entera de Bolívares, desarrolle un algoritmo que permita desglosar dicha 
cantidad en los billetes de curso legal en el País.  Recuerde que estos son: 50000, 20000, 10000, 
5000, 2000, 1000, 500, 100, 50, 20, 10.  */

import java.util.Scanner;

public class Ejercicio36 {
    public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);

        int cantidad;

        System.out.print("Ingrese la cantidad de Bolívares: ");
        cantidad = lapiz.nextInt();

        System.out.println("\n--- DESGLOSE DE BILLETES ---");

        int billetes50000 = cantidad / 50000;
        cantidad = cantidad % 50000;

        int billetes20000 = cantidad / 20000;
        cantidad = cantidad % 20000;

        int billetes10000 = cantidad / 10000;
        cantidad = cantidad % 10000;

        int billetes5000 = cantidad / 5000;
        cantidad = cantidad % 5000;

        int billetes2000 = cantidad / 2000;
        cantidad = cantidad % 2000;

        int billetes1000 = cantidad / 1000;
        cantidad = cantidad % 1000;

        int billetes500 = cantidad / 500;
        cantidad = cantidad % 500;

        int billetes100 = cantidad / 100;
        cantidad = cantidad % 100;

        int billetes50 = cantidad / 50;
        cantidad = cantidad % 50;

        int billetes20 = cantidad / 20;
        cantidad = cantidad % 20;

        int billetes10 = cantidad / 10;
        cantidad = cantidad % 10;

        System.out.println("Billetes de 50000: " + billetes50000);
        System.out.println("Billetes de 20000: " + billetes20000);
        System.out.println("Billetes de 10000: " + billetes10000);
        System.out.println("Billetes de 5000: " + billetes5000);
        System.out.println("Billetes de 2000: " + billetes2000);
        System.out.println("Billetes de 1000: " + billetes1000);
        System.out.println("Billetes de 500: " + billetes500);
        System.out.println("Billetes de 100: " + billetes100);
        System.out.println("Billetes de 50: " + billetes50);
        System.out.println("Billetes de 20: " + billetes20);
        System.out.println("Billetes de 10: " + billetes10);

        if (cantidad > 0) {
            System.out.println("Cantidad que no puede ser representada: " + cantidad + " Bs");
        }

        lapiz.close();
    
}
}