import java.util.Scanner;

public class Ejercicio30Y {
    public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);

        int P, Q;
        int resultado;

        System.out.print("Ingrese el valor de P: ");
        P = lapiz.nextInt();

        System.out.print("Ingrese el valor de Q: ");
        Q = lapiz.nextInt();

        resultado = (int) (Math.pow(P, 3) + Math.pow(Q, 4) - 2 * Math.pow(P, 2));

        if (resultado > 680) {
            System.out.println("Los valores de P y Q satisfacen la expresión.");
            System.out.println("P = " + P);
            System.out.println("Q = " + Q);
        } else {
            System.out.println("Los valores de P y Q NO satisfacen la expresión.");
        }

        lapiz.close();
    }
}
