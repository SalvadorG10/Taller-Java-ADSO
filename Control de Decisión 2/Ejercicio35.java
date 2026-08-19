import java.util.Scanner;

public class Ejercicio35 { 
    public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);
    
        double temperatura;

        System.out.print("Ingrese la temperatura en grados Fahrenheit: ");
        temperatura = lapiz.nextDouble();

        if (temperatura > 85) {
            System.out.println("El deporte apropiado es: Natación");
        } else if (temperatura > 70) {
            System.out.println("El deporte apropiado es: Tenis");
        } else if (temperatura > 32) {
            System.out.println("El deporte apropiado es: Golf");
        } else if (temperatura > 10) {
            System.out.println("El deporte apropiado es: Esquí");
        } else {
            System.out.println("El deporte apropiado es: Marcha");
        }

        lapiz.close();
}
}