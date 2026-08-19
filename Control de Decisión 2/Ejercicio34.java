import java.util.Scanner;

public class Ejercicio34 {
    public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);

        int categoria;
        double sueldo, porcentaje, aumento, nuevoSueldo;

        System.out.print("Ingrese la categoría del trabajador (1-4): ");
        categoria = lapiz.nextInt();

        System.out.print("Ingrese el sueldo del trabajador: ");
        sueldo = lapiz.nextDouble();

        if (categoria == 1) {
            porcentaje = 0.15;
        } else if (categoria == 2) {
            porcentaje = 0.10;
        } else if (categoria == 3) {
            porcentaje = 0.08;
        } else if (categoria == 4) {
            porcentaje = 0.07;
        } else {
            porcentaje = 0;
            System.out.println("Categoría no válida.");
        }

        aumento = sueldo * porcentaje;
        nuevoSueldo = sueldo + aumento;

        System.out.println("\n--- RESULTADO ---");
        System.out.println("Categoría: " + categoria);
        System.out.println("Sueldo actual: $" + sueldo);
        System.out.println("Aumento: $" + aumento);
        System.out.println("Nuevo sueldo: $" + nuevoSueldo);

        lapiz.close();
    
}
}