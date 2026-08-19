import java.util.Scanner;

public class Ejercicio37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A, B, C;
        double S, area;

        System.out.print("Ingrese el lado A: ");
        A = sc.nextInt();

        System.out.print("Ingrese el lado B: ");
        B = sc.nextInt();

        System.out.print("Ingrese el lado C: ");
        C = sc.nextInt();

         if (A + B > C && A + C > B && B + C > A) {

        System.out.println("\nLos datos corresponden a un triángulo.");
            
        if (A == B && B == C) {
                System.out.println("El triángulo es equilátero.");
            } else if (A == B || A == C || B == C) {
                System.out.println("El triángulo es isósceles.");
            } else {
                System.out.println("El triángulo es escaleno.");
            }

            S = (A + B + C) / 2.0;

             area = Math.sqrt(S * (S - A) * (S - B) * (S - C));

            System.out.println("Área del triángulo: " + area);

        } else {
            System.out.println("\nLos datos NO corresponden a un triángulo.");
        }

        sc.close();
    }
}
