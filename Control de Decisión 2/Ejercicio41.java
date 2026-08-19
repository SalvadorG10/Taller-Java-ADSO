/* */
import java.util.Scanner;

public class Ejercicio41 {

    public static void main(String[] args) {

        Scanner lapiz = new Scanner(System.in);

        double hectareas;
        double metrosCuadrados;

        double superficiePino;
        double superficieOyamel;
        double superficieCedro;

        double pinos;
        double oyameles;
        double cedros;

        System.out.print("Ingrese la cantidad de hectáreas del bosque: ");
        hectareas = lapiz.nextDouble();

        metrosCuadrados = hectareas * 10000;

        if (metrosCuadrados > 1000000) {

            superficiePino = metrosCuadrados * 0.70;
            superficieOyamel = metrosCuadrados * 0.20;
            superficieCedro = metrosCuadrados * 0.10;

        } else {

            superficiePino = metrosCuadrados * 0.50;
            superficieOyamel = metrosCuadrados * 0.30;
            superficieCedro = metrosCuadrados * 0.20;
        }

        pinos = (superficiePino / 10) * 8;
        oyameles = (superficieOyamel / 15) * 15;
        cedros = (superficieCedro / 18) * 10;

        System.out.println("\n--- REFORESTACIÓN ---");
        System.out.printf("Superficie del bosque: %.2f m²%n", metrosCuadrados);
        System.out.printf("Número de pinos: %.0f%n", pinos);
        System.out.printf("Número de oyameles: %.0f%n", oyameles);
        System.out.printf("Número de cedros: %.0f%n", cedros);

        lapiz.close();
    
}
}