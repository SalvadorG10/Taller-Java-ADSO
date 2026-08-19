/* Desarrolle un programa que calcule y muestre el monto que debe pagar un suscriptor por concepto 
de consumo de luz eléctrica y servicio de aseo urbano. Dicho monto se calcula multiplicando la 
diferencia de la lectura anterior y la lectura actual por el costo de cada Kilovatio hora, según la 
siguiente escala:  
 0 - 100 2.622,00 Bs. 
 101 - 300       79,78 Bs. / Kwh 
 301 – 500      89,52 Bs. /Kwh 
501 – en adelante        97,95 Bs. / Khw */

import java.util.Scanner;

public class Ejercicio40 {
    public static void main(String[] args) {

        Scanner lapiz = new Scanner(System.in);

        double lecturaAnterior;
        double lecturaActual;
        double consumo;
        double costoKwh;
        double monto;

        System.out.print("Ingrese la lectura anterior: ");
        lecturaAnterior = lapiz.nextDouble();

        System.out.print("Ingrese la lectura actual: ");
        lecturaActual = lapiz.nextDouble();

        // Calcular el consumo
        consumo = lecturaActual - lecturaAnterior;

        if (consumo < 0) {
            System.out.println("Error: la lectura actual no puede ser menor que la lectura anterior.");
        } else {

            // Determinar el costo según el consumo
            if (consumo <= 100) {
                costoKwh = 2622.00;
            } else if (consumo <= 300) {
                costoKwh = 79.78;
            } else if (consumo <= 500) {
                costoKwh = 89.52;
            } else {
                costoKwh = 97.95;
            }

            // Calcular el monto a pagar
            monto = consumo * costoKwh;

            System.out.println("\n--- FACTURA ---");
            System.out.printf("Consumo: %.2f Kwh%n", consumo);
            System.out.printf("Costo por Kwh: %.2f Bs.%n", costoKwh);
            System.out.printf("Monto a pagar: %.2f Bs.%n", monto);
        }

        lapiz.close();
}
}
