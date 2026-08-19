/*Una compañía de alquiler de automóviles sin conductor, desea calcular y mostrar lo que debe pagar 
cada cliente, de acuerdo a las siguientes condiciones: 
a. Si no se rebasan los 300 km, se cancelan 5000 Bolívares 
b. Si la distancia recorrida es superior a 300 km 
 Pero inferior a 1000 se cobran 5000 Bolívares más 200 Bolívares por cada kilómetro 
superior a 300.  
 Si es superior a 1000 se cobran 5000 Bolívares más 200 Bolívares por cada kilómetro, 
para las distancias entre 300 y 1000 kilómetros y 150 Bolívares por cada kilómetro para 
las distancias mayores a 1000. */

import java.util.Scanner;

public class Ejercicio31 {

    public static void main(String[] args) {
        Scanner lapiz = new Scanner(System.in);

        double distancia, pago;

        System.out.println("Ingrese la distancia recorrida en kilómetros: ");
        distancia = lapiz.nextDouble();

        if (distancia <= 300) {
            pago = 5000;
        } 
        else if (distancia <= 1000) {
            pago = 5000 + (distancia - 300) * 200;
        } 
        else {
            pago = 5000 + (1000 - 300) * 200 + (distancia - 1000) * 150;
        }

        System.out.println("Distancia recorrida: " + distancia + " km");
        System.out.println("Total a pagar: " + pago + " Bolívares");

        lapiz.close();

    }

}