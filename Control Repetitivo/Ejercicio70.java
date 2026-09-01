/* Una estación climática proporciona un par de temperaturas diarias (máx, min), el rango normal de 
temperatura es entre 14 y 30 ° C.  La pareja fin de temperaturas es 0,0.  Se pide determinar: 
g. El número de días cuyas temperaturas se han proporcionado. 
h. Las medias máxima y mínima. 
i. Número de errores que ingresaron (temperaturas fuera de rango). 
j. Porcentaje que representan los errores ingresados. */
import java.util.Scanner;

public class Ejercicio70 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        double temperaturaMaxima;
        double temperaturaMinima;

        double sumaMaximas = 0;
        double sumaMinimas = 0;

        int cantidadDias = 0;
        int cantidadErrores = 0;

        double mediaMaxima;
        double mediaMinima;
        double porcentajeErrores;

        do {

            System.out.print("Ingrese temperatura máxima: ");
            temperaturaMaxima = Lapiz.nextDouble();

            System.out.print("Ingrese temperatura mínima: ");
            temperaturaMinima = Lapiz.nextDouble();

            if (temperaturaMaxima != 0 || temperaturaMinima != 0) {

                cantidadDias++;

                sumaMaximas = sumaMaximas + temperaturaMaxima;
                sumaMinimas = sumaMinimas + temperaturaMinima;

                if (temperaturaMaxima < 14 || temperaturaMaxima > 30 ||
                    temperaturaMinima < 14 || temperaturaMinima > 30) {

                    cantidadErrores++;
                }
            }

        } while (temperaturaMaxima != 0 || temperaturaMinima != 0);

        if (cantidadDias > 0) {

            mediaMaxima = sumaMaximas / cantidadDias;
            mediaMinima = sumaMinimas / cantidadDias;

            porcentajeErrores =
                    (cantidadErrores * 100.0) / cantidadDias;

        } else {

            mediaMaxima = 0;
            mediaMinima = 0;
            porcentajeErrores = 0;
        }

        System.out.println("\n========== RESULTADOS ==========");

        System.out.println("Número de días: " + cantidadDias);

        System.out.printf("Media máxima: %.2f °C%n", mediaMaxima);
        System.out.printf("Media mínima: %.2f °C%n", mediaMinima);

        System.out.println("Número de errores: " + cantidadErrores);

        System.out.printf("Porcentaje de errores: %.2f%%%n",
                porcentajeErrores);

        Lapiz.close();
    }
    
}
