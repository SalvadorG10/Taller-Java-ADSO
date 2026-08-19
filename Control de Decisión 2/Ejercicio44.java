import java.util.Scanner;

public class Ejercicio44 {

     public static void main(String[] args) {

        Scanner lapiz = new Scanner(System.in);

        double inversionTotal;
        double hipoteca;
        double inversionPersona;
        double inversionSocio;
        double faltante;

        System.out.print("Ingrese el monto total de la inversión: $");
        inversionTotal = lapiz.nextDouble();

        System.out.print("Ingrese el monto de la hipoteca: $");
        hipoteca = lapiz.nextDouble();

        if (hipoteca < 1000000) {

            inversionPersona = inversionTotal / 2;
            inversionSocio = inversionTotal / 2;

        } else {

            faltante = inversionTotal - hipoteca;

            inversionPersona = hipoteca + faltante / 2;
            inversionSocio = faltante / 2;
        }

        System.out.println("\n--- INVERSIÓN DEL NEGOCIO ---");
        System.out.printf("Inversión total: $%.2f%n", inversionTotal);
        System.out.printf("Hipoteca: $%.2f%n", hipoteca);
        System.out.printf("Aporte de la persona: $%.2f%n", inversionPersona);
        System.out.printf("Aporte del socio: $%.2f%n", inversionSocio);

        lapiz.close();
    
}

}