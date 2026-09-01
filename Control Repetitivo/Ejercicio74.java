/* La bloquera “El Milagro” es una pequeña empresa dedicada a la fabricación de bloques de cemento 
para construcción.  Actualmente cuenta con una plantilla de obreros, cada uno de los cuales tiene un 
número X de unidades a producir por semana.  La secretaria registra, cada día, el número de bloques 
que produjo cada obrero, para totalizar el sábado lo producido en la semana.  De cada obrero se 
conoce:  nombre y cantidad de unidades producidas por día.  Desarrolle un programa, que calcule y 
muestre: 
• Por obrero: 
o Nombre  
o Total, producido en la semana.  
o Porcentaje que representa la producción semanal, respecto al límite 
establecido. 
• En general: 
o Porcentaje de obreros que alcanzaron o superaron el número de unidades 
producidas establecidas. 
o Nombre del obrero que más produjo y cantidad producida. 
o Promedio de producción de la bloquera en la semana. */
import java.util.Scanner;

public class Ejercicio74 {

    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        int cantidadObreros;
        int limiteSemanal;

        String nombre;

        int dia;
        int produccionDia;
        int produccionSemanal;

        int obrerosAlcanzaron = 0;

        int totalProduccion = 0;

        int mayorProduccion = -1;
        String obreroMayor = "";

        double porcentajeProduccion;
        double porcentajeObreros;
        double promedioProduccion;

        System.out.print("Ingrese cantidad de obreros: ");
        cantidadObreros = Lapiz.nextInt();

        System.out.print("Ingrese límite de producción semanal: ");
        limiteSemanal = Lapiz.nextInt();

        int obrero = 1;

        do {

            Lapiz.nextLine();

            System.out.println("\n========== OBRERO " + obrero + " ==========");

            System.out.print("Nombre del obrero: ");
            nombre = Lapiz.nextLine();

            produccionSemanal = 0;

            dia = 1;

            do {

                System.out.print("Producción del día "
                        + dia + ": ");

                produccionDia = Lapiz.nextInt();

                produccionSemanal =
                        produccionSemanal + produccionDia;

                dia++;

            } while (dia <= 7);

            porcentajeProduccion =
                    (produccionSemanal * 100.0)
                    / limiteSemanal;

            System.out.println("\n----- RESULTADO DEL OBRERO -----");

            System.out.println("Nombre: " + nombre);

            System.out.println("Total producido en la semana: "
                    + produccionSemanal);

            System.out.printf(
                    "Porcentaje respecto al límite: %.2f%%%n",
                    porcentajeProduccion);

            if (produccionSemanal >= limiteSemanal) {

                obrerosAlcanzaron++;
            }

            if (produccionSemanal > mayorProduccion) {

                mayorProduccion = produccionSemanal;
                obreroMayor = nombre;
            }

            totalProduccion =
                    totalProduccion + produccionSemanal;

            obrero++;

        } while (obrero <= cantidadObreros);

        porcentajeObreros =
                (obrerosAlcanzaron * 100.0)
                / cantidadObreros;

        promedioProduccion =
                (totalProduccion * 1.0)
                / cantidadObreros;

        System.out.println("\n\n==========================================");
        System.out.println("       RESULTADOS DE LA BLOQUERA");
        System.out.println("==========================================");

        System.out.printf(
                "Porcentaje de obreros que alcanzaron "
                + "o superaron el límite: %.2f%%%n",
                porcentajeObreros);

        System.out.println(
                "Obrero que más produjo: " + obreroMayor);

        System.out.println(
                "Cantidad producida: " + mayorProduccion
                + " bloques");

        System.out.println(
                "Producción total de la bloquera: "
                + totalProduccion + " bloques");

        System.out.printf(
                "Promedio de producción semanal: %.2f bloques%n",
                promedioProduccion);

        System.out.println("==========================================");

        Lapiz.close();
    }
    
}