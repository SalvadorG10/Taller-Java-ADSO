/*La UNICEF desea obtener información estadística sobre los orfanatorios ubicados dentro de la 
República y sobre los niños huérfanos internados en esos orfanatorios.  Por cada niño se conoce: 
sexo, edad, nombre del orfanatorio y estado de la República al que pertenece el Orfanatorio.  Escriba 
un Programa para calcular y mostrar lo siguiente: 
a. Porcentaje de huérfanos del Estado Táchira y del Distrito Capital respecto al total del País. 
b. Número de huérfanos en cada grupo.  Los grupos se definen según la Edad: 
Grupo 1: menores de 1 año 
Grupo 2: edad comprendida entre 1 y 3 años 
Grupo 3: edad comprendida entre 4 y 6 años  
Grupo 4: mayores de 6 años 
c. Cantidad de niños y niñas y porcentaje que representa cada uno.  */
import java.util.Scanner;

public class Ejercicio71 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        int edad;
        int sexo;

        String nombreOrfanatorio;
        String estado;

        int totalHuerfanos = 0;

        int huerfanosTachira = 0;
        int huerfanosDistrito = 0;

        int grupo1 = 0;
        int grupo2 = 0;
        int grupo3 = 0;
        int grupo4 = 0;

        int cantidadNinos = 0;
        int cantidadNinas = 0;

        double porcentajeTachira;
        double porcentajeDistrito;
        double porcentajeNinos;
        double porcentajeNinas;

        do {

            System.out.println("\n========== DATOS DEL HUÉRFANO ==========");

            System.out.println("Ingrese 0 en la edad para finalizar.");
            System.out.print("Edad: ");
            edad = Lapiz.nextInt();

            if (edad != 0) {

                System.out.print("Sexo (1 = Niño, 2 = Niña): ");
                sexo = Lapiz.nextInt();

                Lapiz.nextLine();

                System.out.print("Nombre del orfanatorio: ");
                nombreOrfanatorio = Lapiz.nextLine();

                System.out.print("Estado de la República: ");
                estado = Lapiz.nextLine();

                totalHuerfanos++;

                if (estado.equalsIgnoreCase("Táchira")) {

                    huerfanosTachira++;

                } else if (estado.equalsIgnoreCase("Distrito Capital")) {

                    huerfanosDistrito++;
                }

                if (edad < 1) {

                    grupo1++;

                } else if (edad >= 1 && edad <= 3) {

                    grupo2++;

                } else if (edad >= 4 && edad <= 6) {

                    grupo3++;

                } else if (edad > 6) {

                    grupo4++;
                }

                switch (sexo) {

                    case 1:
                        cantidadNinos++;
                        break;

                    case 2:
                        cantidadNinas++;
                        break;

                    default:
                        System.out.println("Sexo inválido.");
                }
            }

        } while (edad != 0);

        if (totalHuerfanos > 0) {

            porcentajeTachira =
                    (huerfanosTachira * 100.0) / totalHuerfanos;

            porcentajeDistrito =
                    (huerfanosDistrito * 100.0) / totalHuerfanos;

            porcentajeNinos =
                    (cantidadNinos * 100.0) / totalHuerfanos;

            porcentajeNinas =
                    (cantidadNinas * 100.0) / totalHuerfanos;

        } else {

            porcentajeTachira = 0;
            porcentajeDistrito = 0;
            porcentajeNinos = 0;
            porcentajeNinas = 0;
        }

        System.out.println("\n\n========================================");
        System.out.println("       ESTADÍSTICAS DE UNICEF");
        System.out.println("========================================");

        System.out.println("\nTOTAL DE HUÉRFANOS: " + totalHuerfanos);

        System.out.println("\n----- ESTADOS -----");

        System.out.println("Huérfanos del Estado Táchira: "
                + huerfanosTachira);

        System.out.printf("Porcentaje de Táchira: %.2f%%%n",
                porcentajeTachira);

        System.out.println("Huérfanos del Distrito Capital: "
                + huerfanosDistrito);

        System.out.printf("Porcentaje del Distrito Capital: %.2f%%%n",
                porcentajeDistrito);

        System.out.println("\n----- GRUPOS POR EDAD -----");

        System.out.println("Grupo 1 (menores de 1 año): "
                + grupo1);

        System.out.println("Grupo 2 (1 a 3 años): "
                + grupo2);

        System.out.println("Grupo 3 (4 a 6 años): "
                + grupo3);

        System.out.println("Grupo 4 (mayores de 6 años): "
                + grupo4);

        System.out.println("\n----- SEXO -----");

        System.out.println("Cantidad de niños: "
                + cantidadNinos);

        System.out.printf("Porcentaje de niños: %.2f%%%n",
                porcentajeNinos);

        System.out.println("Cantidad de niñas: "
                + cantidadNinas);

        System.out.printf("Porcentaje de niñas: %.2f%%%n",
                porcentajeNinas);

        System.out.println("\n========================================");

        Lapiz.close();
    }
    
}
