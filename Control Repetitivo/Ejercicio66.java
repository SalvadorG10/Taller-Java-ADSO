/*  Una aerolínea está interesada en diseñar un software que le permita calcular y acumular los montos 
a pagar por equipaje para cada uno de sus vuelos. El algoritmo debe procesar todos los vuelos del 
día con sus respectivos pasajeros y maletas, las cuales están identificadas por un código. Las tarifas 
por kilogramos se muestran en la siguiente tabla: 
PESOS                                                        TARIFA POR Kgs. 
1 a 3 Kgs.                                                           0 
3.01 a 6 Kgs                                                        600 
6.01 a 9 Kgs                                                        1200 
9.01 a 12 Kgs                                                       1500 
12.01 a 15 Kgs                                                      2000 
más de 15 Kgs.                                                      2500 
         
Se quiere un algoritmo en seudocódigo o diagrama estructurado que permita: 
i. Imprimir por pasajero el número de vuelo, el código de abordo, el nombre, el total 
de kilogramos del equipaje con su respectivo monto a pagar. 
ii. Imprimir por pasajero el número de vuelo, el nombre y el código de la maleta con 
mayor peso. 
iii. Imprimir para cada vuelo el número de vuelo, el código de abordo, el nombre y el 
peso total para el pasajero con mayor y menor peso total del equipaje.
iv. Imprimir para cada vuelo el número de vuelo y el monto total cancelado por 
equipaje. 
v. Imprimir el porcentaje de pasajeros que no pagaron por equipaje. 
NOTA: No se podrán utilizar vectores ni matrices. */

import java.util.Scanner;

public class Ejercicio66 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        int cantidadVuelos;
        int cantidadPasajeros;
        int cantidadMaletas;

        int vuelo;
        int pasajero;
        int maleta;

        int numeroVuelo;

        String codigoAbordo;
        String nombre;
        String codigoMaleta;
        String codigoMaletaMayor;

        double peso;
        double pesoTotalPasajero;
        double mayorPesoMaleta;

        double tarifa;
        double montoMaleta;
        double montoPasajero;
        double montoTotalVuelo;

        double mayorPesoPasajero;
        double menorPesoPasajero;

        String nombreMayor;
        String nombreMenor;
        String codigoMayor;
        String codigoMenor;

        int totalPasajeros = 0;
        int pasajerosNoPagaron = 0;

        double porcentaje;

        System.out.print("Ingrese cantidad de vuelos: ");
        cantidadVuelos = Lapiz.nextInt();

        vuelo = 1;

        do {

            System.out.println("\n========== VUELO " + vuelo + " ==========");

            System.out.print("Ingrese número de vuelo: ");
            numeroVuelo = Lapiz.nextInt();

            System.out.print("Ingrese cantidad de pasajeros: ");
            cantidadPasajeros = Lapiz.nextInt();

            montoTotalVuelo = 0;

            mayorPesoPasajero = -1;
            menorPesoPasajero = Double.MAX_VALUE;

            nombreMayor = "";
            nombreMenor = "";

            codigoMayor = "";
            codigoMenor = "";

            pasajero = 1;

            do {

                System.out.println("\n----- PASAJERO " + pasajero + " -----");

                System.out.print("Código de abordo: ");
                codigoAbordo = Lapiz.next();

                Lapiz.nextLine();

                System.out.print("Nombre: ");
                nombre = Lapiz.nextLine();

                System.out.print("Cantidad de maletas: ");
                cantidadMaletas = Lapiz.nextInt();

                pesoTotalPasajero = 0;
                montoPasajero = 0;

                mayorPesoMaleta = -1;
                codigoMaletaMayor = "";

                maleta = 1;

                do {

                    System.out.println("\nMaleta " + maleta);

                    System.out.print("Código de la maleta: ");
                    codigoMaleta = Lapiz.next();

                    System.out.print("Peso de la maleta en Kg: ");
                    peso = Lapiz.nextDouble();

                    pesoTotalPasajero = pesoTotalPasajero + peso;

                    if (peso > mayorPesoMaleta) {
                        mayorPesoMaleta = peso;
                        codigoMaletaMayor = codigoMaleta;
                    }

                    if (peso >= 1 && peso <= 3) {

                        tarifa = 0;

                    } else if (peso > 3 && peso <= 6) {

                        tarifa = 600;

                    } else if (peso > 6 && peso <= 9) {

                        tarifa = 1200;

                    } else if (peso > 9 && peso <= 12) {

                        tarifa = 1500;

                    } else if (peso > 12 && peso <= 15) {

                        tarifa = 2000;

                    } else {

                        tarifa = 2500;
                    }

                    montoMaleta = peso * tarifa;

                    montoPasajero = montoPasajero + montoMaleta;

                    maleta++;

                } while (maleta <= cantidadMaletas);

                System.out.println("\n===== INFORMACIÓN DEL PASAJERO =====");
                System.out.println("Número de vuelo: " + numeroVuelo);
                System.out.println("Código de abordo: " + codigoAbordo);
                System.out.println("Nombre: " + nombre);
                System.out.println("Peso total del equipaje: "
                        + pesoTotalPasajero + " Kg");
                System.out.println("Monto a pagar: $" + montoPasajero);

                System.out.println("\nMaleta con mayor peso:");
                System.out.println("Número de vuelo: " + numeroVuelo);
                System.out.println("Nombre: " + nombre);
                System.out.println("Código de maleta: "
                        + codigoMaletaMayor);

                if (pesoTotalPasajero > mayorPesoPasajero) {

                    mayorPesoPasajero = pesoTotalPasajero;
                    nombreMayor = nombre;
                    codigoMayor = codigoAbordo;
                }

                if (pesoTotalPasajero < menorPesoPasajero) {

                    menorPesoPasajero = pesoTotalPasajero;
                    nombreMenor = nombre;
                    codigoMenor = codigoAbordo;
                }

                montoTotalVuelo = montoTotalVuelo + montoPasajero;

                totalPasajeros++;

                if (montoPasajero == 0) {
                    pasajerosNoPagaron++;
                }

                pasajero++;

            } while (pasajero <= cantidadPasajeros);

            System.out.println("\n======================================");
            System.out.println("PASAJEROS DEL VUELO " + numeroVuelo);
            System.out.println("======================================");

            System.out.println("\nPasajero con MAYOR peso:");
            System.out.println("Código de abordo: " + codigoMayor);
            System.out.println("Nombre: " + nombreMayor);
            System.out.println("Peso total: " + mayorPesoPasajero + " Kg");

            System.out.println("\nPasajero con MENOR peso:");
            System.out.println("Código de abordo: " + codigoMenor);
            System.out.println("Nombre: " + nombreMenor);
            System.out.println("Peso total: " + menorPesoPasajero + " Kg");

            System.out.println("\nNúmero de vuelo: " + numeroVuelo);
            System.out.println("Monto total cancelado por equipaje: $"
                    + montoTotalVuelo);

            vuelo++;

        } while (vuelo <= cantidadVuelos);

        porcentaje = (pasajerosNoPagaron * 100.0) / totalPasajeros;

        System.out.println("\n======================================");
        System.out.println("RESULTADO GENERAL");
        System.out.println("======================================");

        System.out.println("Total de pasajeros: " + totalPasajeros);
        System.out.println("Pasajeros que no pagaron: "
                + pasajerosNoPagaron);
        System.out.println("Porcentaje de pasajeros que no pagaron: "
                + porcentaje + "%");

        Lapiz.close();
    }
    
}