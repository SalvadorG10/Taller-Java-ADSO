/* Conociendo la masa y distancia de dos cuerpos se puede determinar la Fuerza de atracción que se 
ejerce entre ambos. Se desea determinar las fuerzas de atracción ejercida entre la tierra y diversos  
satélites ubicados a distintas alturas. Para lo cual la NASA le ha solicitado a usted construir un 
programa que responda a los siguientes requerimientos: 
a) Cuál es la mayor y menor fuerza de atracción ejercida por los satélites en estudio 
b) La fuerza de atracción promedio ejercida por los satélites en estudio  
c) La mayor masa de todos los satélites estudiados 
d) La masa promedio de los satélites 
e) La menor y mayor altura de los satélites 
La fórmula para determinar la Fuerza de atracción es: */
import java.util.Scanner;

public class Ejercicio72 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        // Constantes
        final double G = 6.67259e-11;
        final double MASA_TIERRA = 5.97e24;

        // Variables
        String nombreSatelite;
        String pais;

        double masa;
        double altura;
        double fuerza;

        double mayorFuerza = 0;
        double menorFuerza = 0;
        double sumaFuerzas = 0;

        double mayorMasa = 0;
        double sumaMasas = 0;

        double menorAltura = 0;
        double mayorAltura = 0;

        double promedioFuerza;
        double promedioMasa;

        int cantidadSatélites;
        int contador = 1;

        System.out.print("Ingrese cantidad de satélites: ");
        cantidadSatélites = Lapiz.nextInt();

        do {

            Lapiz.nextLine();

            System.out.println("\n========== SATÉLITE " + contador + " ==========");

            System.out.print("Nombre del satélite: ");
            nombreSatelite = Lapiz.nextLine();

            System.out.print("País: ");
            pais = Lapiz.nextLine();

            System.out.print("Masa en Kg: ");
            masa = Lapiz.nextDouble();

            System.out.print("Altura en metros: ");
            altura = Lapiz.nextDouble();

            fuerza = (G * masa * MASA_TIERRA)
                    / (altura * altura);

            System.out.printf("Fuerza de atracción: %.4f N%n", fuerza);

            if (contador == 1) {

                mayorFuerza = fuerza;
                menorFuerza = fuerza;

                mayorMasa = masa;

                menorAltura = altura;
                mayorAltura = altura;

            } else {

                if (fuerza > mayorFuerza) {
                    mayorFuerza = fuerza;
                }

                if (fuerza < menorFuerza) {
                    menorFuerza = fuerza;
                }

                if (masa > mayorMasa) {
                    mayorMasa = masa;
                }

                if (altura > mayorAltura) {
                    mayorAltura = altura;
                }

                if (altura < menorAltura) {
                    menorAltura = altura;
                }
            }

            sumaFuerzas = sumaFuerzas + fuerza;
            sumaMasas = sumaMasas + masa;

            contador++;

        } while (contador <= cantidadSatélites);

        promedioFuerza = sumaFuerzas / cantidadSatélites;
        promedioMasa = sumaMasas / cantidadSatélites;

        System.out.println("\n\n==========================================");
        System.out.println("          RESULTADOS GENERALES");
        System.out.println("==========================================");

        System.out.printf("Mayor fuerza de atracción: %.4f N%n",
                mayorFuerza);

        System.out.printf("Menor fuerza de atracción: %.4f N%n",
                menorFuerza);

        System.out.printf("Fuerza de atracción promedio: %.4f N%n",
                promedioFuerza);

        System.out.printf("Mayor masa de los satélites: %.2f Kg%n",
                mayorMasa);

        System.out.printf("Masa promedio de los satélites: %.2f Kg%n",
                promedioMasa);

        System.out.printf("Menor altura: %.2f metros%n",
                menorAltura);

        System.out.printf("Mayor altura: %.2f metros%n",
                mayorAltura);

        System.out.println("==========================================");

        Lapiz.close();
    }
    
}
