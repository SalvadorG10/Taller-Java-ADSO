/*Una persona se encuentra en la disyuntiva de comprar un automóvil o un terreno, los cuales 
cuestan exactamente la misma cantidad de dinero.  Sabe que mientras el automóvil se devalúa, 
con el terreno sucede lo contrario.  Esta persona comprará el automóvil si al cabo de tres años la 
devaluación de éste no es mayor que la mitad del incremento del valor del terreno.  Ayúdele a esta 
persona a determinar si debe o no comprar el automóvil.  */

import java.util.Scanner;

public class Ejercicio39 {

    public static void main(String[] args) {

        Scanner lapiz = new Scanner(System.in);

        System.out.print("Ingrese el precio del automóvil y del terreno: ");
        double precio = lapiz.nextDouble();

        System.out.print("Ingrese el porcentaje de devaluación anual del automóvil: ");
        double devaluacion = lapiz.nextDouble();

        System.out.print("Ingrese el porcentaje de incremento anual del terreno: ");
        double incremento = lapiz.nextDouble();

        // Valor después de 3 años
        double valorAutomovil = precio * Math.pow(1 - devaluacion / 100, 3);
        double valorTerreno = precio * Math.pow(1 + incremento / 100, 3);

        // Pérdida del automóvil y ganancia del terreno
        double perdidaAutomovil = precio - valorAutomovil;
        double gananciaTerreno = valorTerreno - precio;

        System.out.println("\n--- RESULTADOS ---");
        System.out.printf("Valor del automóvil después de 3 años: %.2f%n", valorAutomovil);
        System.out.printf("Valor del terreno después de 3 años: %.2f%n", valorTerreno);
        System.out.printf("Devaluación del automóvil: %.2f%n", perdidaAutomovil);
        System.out.printf("Incremento del terreno: %.2f%n", gananciaTerreno);

        // Decisión
        if (perdidaAutomovil <= gananciaTerreno / 2) {
            System.out.println("Debe comprar el AUTOMÓVIL.");
        } else {
            System.out.println("Debe comprar el TERRENO.");
        }

        lapiz.close();
    }
}