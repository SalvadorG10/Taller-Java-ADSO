/*El dueño de una empresa desea planificar las decisiones financieras que tomará en el siguiente 
año.   La manera de planificarlas depende de lo siguiente: Si actualmente su capital se encuentra 
con saldo negativo, pedirá un préstamo bancario para que su nuevo saldo sea de $10000.  si su 
capital tiene actualmente un saldo positivo pedirá un préstamo bancario para tener un nuevo saldo 
de $20000, pero si su capital tiene actualmente un saldo superior a los $20000 no pedirá ningún 
préstamo.  
Posteriormente repartirá su presupuesto de la siguiente manera: 
$5000 para equipo de cómputo 
$2000 para mobiliario y del resto la mitad será para la compra de insumos y la otra para 
otorgar incentivos al personal.    
Desplegar qué cantidades se destinarán para la compra de insumos e incentivos al personal y, en caso 
de que fuera necesario, a cuánto ascendería la cantidad que se pediría al banco. */

import java.util.Scanner;

public class Ejercicio43 {

     public static void main(String[] args) {

        Scanner lapiz = new Scanner(System.in);

        double capital;
        double prestamo = 0;
        double nuevoSaldo;
        double resto;
        double insumos;
        double incentivos;

        System.out.print("Ingrese el capital actual: $");
        capital = lapiz.nextDouble();

        if (capital < 0) {
            prestamo = 10000 - capital;
            nuevoSaldo = 10000;

        } else if (capital <= 20000) {
            prestamo = 20000 - capital;
            nuevoSaldo = 20000;

        } else {
            nuevoSaldo = capital;
        }

        resto = nuevoSaldo - 5000 - 2000;

        insumos = resto / 2;
        incentivos = resto / 2;

        System.out.println("\n--- PLAN FINANCIERO ---");

        System.out.printf("Capital actual: $%.2f%n", capital);
        System.out.printf("Préstamo bancario: $%.2f%n", prestamo);
        System.out.printf("Presupuesto disponible: $%.2f%n", nuevoSaldo);
        System.out.printf("Equipo de cómputo: $%.2f%n", 5000.0);
        System.out.printf("Mobiliario: $%.2f%n", 2000.0);
        System.out.printf("Insumos: $%.2f%n", insumos);
        System.out.printf("Incentivos al personal: $%.2f%n", incentivos);

        lapiz.close();
    }
}
    
