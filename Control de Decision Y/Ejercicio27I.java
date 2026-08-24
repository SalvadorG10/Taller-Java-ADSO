import java.util.Scanner;

public class Ejercicio27I {
    public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);

        double valor1, valor2, valor3;
        double ATriangulo, ACirculo, ARectangulo;

        System.out.print("Ingrese el valor 1: ");
        valor1 = lapiz.nextDouble();

        System.out.print("Ingrese el valor 2: ");
        valor2 = lapiz.nextDouble();

        System.out.print("Ingrese el valor 3 (área): ");
        valor3 = lapiz.nextDouble();

        ATriangulo = (valor1 * valor2) / 2;
        ACirculo = Math.PI * Math.pow(valor1, 2);
        ARectangulo = valor1 * valor2;

        if (Math.abs(ATriangulo - valor3) < 0.0001) {
            System.out.println("La figura es un TRIANGULO.");
        } 
        
        else if (Math.abs(ACirculo - valor3) < 0.0001) {
            System.out.println("La figura es un CIRCULO.");
        } 
        
        else if (Math.abs(ARectangulo - valor3) < 0.0001) {
            System.out.println("La figura es un RECTANGULO.");
        } 
        
        else {
            System.out.println("No coincide con ninguna de las figuras.");
        }

        lapiz.close();
    }
}
