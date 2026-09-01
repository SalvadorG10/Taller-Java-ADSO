/*Desarrolle un algoritmo o programa que partiendo de la cantidad de habitantes que tiene cada uno 
de los M municipios de los 5 principales Estados del País, calcule y muestre:  
a. Estado con mayor población (nombre y cantidad),  
b. Estado con menor población (nombre y cantidad),  
c. Porcentaje que representan el total de los habitantes de los 5 Estados, respecto al total del 
País y  
d. Promedio de habitantes por Estado.   */

import java.util.Scanner;

public class Ejercicio77 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        final int CANTIDAD_ESTADOS = 5;

        int estado = 1;
        int cantidadMunicipios;
        int municipio;

        String nombreEstado;
        int habitantes;

        int poblacionEstado;

        int mayorPoblacion = -1;
        int menorPoblacion = -1;

        String estadoMayor = "";
        String estadoMenor = "";

        int totalCincoEstados = 0;

        double porcentajePais;
        double promedioEstados;

        do {

            System.out.println("\n========== ESTADO " + estado + " ==========");

            Lapiz.nextLine();

            System.out.print("Nombre del estado: ");
            nombreEstado = Lapiz.nextLine();

            System.out.print("Cantidad de municipios: ");
            cantidadMunicipios = Lapiz.nextInt();

            municipio = 1;
            poblacionEstado = 0;

            do {

                System.out.println("\nMunicipio " + municipio);

                System.out.print("Cantidad de habitantes: ");
                habitantes = Lapiz.nextInt();

                poblacionEstado =
                        poblacionEstado + habitantes;

                municipio++;

            } while (municipio <= cantidadMunicipios);


            // Mostrar población del estado
            System.out.println("\nPoblación de " + nombreEstado
                    + ": " + poblacionEstado);

            if (estado == 1 || poblacionEstado > mayorPoblacion) {

                mayorPoblacion = poblacionEstado;
                estadoMayor = nombreEstado;
            }

            if (estado == 1 || poblacionEstado < menorPoblacion) {

                menorPoblacion = poblacionEstado;
                estadoMenor = nombreEstado;
            }

            totalCincoEstados =
                    totalCincoEstados + poblacionEstado;

            estado++;

        } while (estado <= CANTIDAD_ESTADOS);

        int poblacionPais;

        System.out.print("\nIngrese población total del país: ");
        poblacionPais = Lapiz.nextInt();

        porcentajePais =
                (totalCincoEstados * 100.0)
                / poblacionPais;

        promedioEstados =
                (totalCincoEstados * 1.0)
                / CANTIDAD_ESTADOS;

        System.out.println("\n==========================================");
        System.out.println("       RESULTADOS DE POBLACIÓN");
        System.out.println("==========================================");

        System.out.println("\nEstado con mayor población: "
                + estadoMayor);

        System.out.println("Cantidad de habitantes: "
                + mayorPoblacion);

        System.out.println("\nEstado con menor población: "
                + estadoMenor);

        System.out.println("Cantidad de habitantes: "
                + menorPoblacion);

        System.out.printf(
                "\nPoblación de los 5 estados: %d%n",
                totalCincoEstados);

        System.out.printf(
                "Porcentaje respecto al país: %.2f%%%n",
                porcentajePais);

        System.out.printf(
                "\nPromedio de habitantes por estado: %.2f%n",
                promedioEstados);

        System.out.println("==========================================");

        Lapiz.close();
    }
    
}
