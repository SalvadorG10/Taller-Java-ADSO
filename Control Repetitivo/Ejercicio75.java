/*Cinco miembros de un club contra la obesidad desean saber cuánto han bajado o subido de peso 
desde la última vez que se reunieron.  Para esto se debe realizar un ritual de pesaje en donde cada 
uno se pesa en diez básculas distintas para así tener el promedio más exacto de su peso.  Si existe 
diferencia positiva entre este promedio de peso y el peso de la última vez que se reunieron, significa 
que subieron de peso.  Pero si la diferencia es negativa, significa que bajaron.  Lo que el problema 
requiere es que por cada persona se imprima un mensaje que diga SUBIO ó BAJO y la cantidad de 
kilos que subió o bajó de peso.  */
import java.util.Scanner;

public class Ejercicio75 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        final int PERSONAS = 5;
        final int BASCULAS = 10;

        String nombre;

        double pesoAnterior;
        double pesoActual;
        double sumaPesos;
        double promedio;
        double diferencia;

        int persona = 1;
        int bascula;

        do {

            System.out.println("\n========== PERSONA " + persona + " ==========");

            Lapiz.nextLine();

            System.out.print("Ingrese nombre: ");
            nombre = Lapiz.nextLine();

            System.out.print("Ingrese peso de la última reunión (Kg): ");
            pesoAnterior = Lapiz.nextDouble();

            sumaPesos = 0;
            bascula = 1;

            do {

                System.out.print("Peso en la báscula "
                        + bascula + " (Kg): ");

                pesoActual = Lapiz.nextDouble();

                sumaPesos = sumaPesos + pesoActual;

                bascula++;

            } while (bascula <= BASCULAS);

            promedio = sumaPesos / BASCULAS;

            diferencia = promedio - pesoAnterior;

            System.out.println("\n----- RESULTADO -----");
            System.out.println("Nombre: " + nombre);
            System.out.printf("Peso promedio actual: %.2f Kg%n",
                    promedio);

            if (diferencia > 0) {

                System.out.printf(
                        "SUBIO %.2f Kg%n",
                        diferencia);

            } else if (diferencia < 0) {

                System.out.printf(
                        "BAJO %.2f Kg%n",
                        Math.abs(diferencia));

            } else {

                System.out.println("MANTUVO EL MISMO PESO");
            }

            persona++;

        } while (persona <= PERSONAS);

        Lapiz.close();
    }
    
}
