/*Muchos bancos y cajas de ahorro calculan los intereses de las cantidades depositadas por los clientes 
diariamente con base en las siguientes premisas:  un capital de $1000, con una tasa de interés del 
6%, renta un interés en un día de 0.06 multiplicado por 1000 y dividido por 365.  Esta operación 
producirá $0.16 de interés y el capital acumulado será 1000,16.  El interés para el segundo día se 
calculará multiplicando 0.06 por 1000 y dividiendo el resultado por 365.  Diseñar un programa que 
reciba tres entradas:  el capital a depositar, la tasa de interés y la duración del depósito en semanas 
y calcule el capital total acumulado al final del período de tiempo especificado.  */

public class Ejercicio58 {

    public static void main(String[] args) {

        double capital;
        double tasa;
        int semanas;
        int dias;
        int dia = 1;
        double interes;

        System.out.print("Ingrese el capital a depositar: ");
        capital = Double.parseDouble(System.console().readLine());

        System.out.print("Ingrese la tasa de interés (%): ");
        tasa = Double.parseDouble(System.console().readLine());

        System.out.print("Ingrese la duración del depósito en semanas: ");
        semanas = Integer.parseInt(System.console().readLine());

        dias = semanas * 7;

        do {
            interes = (tasa / 100 * capital) / 365;

            capital = capital + interes;

            dia++;

        } while (dia <= dias);

        System.out.println("Capital acumulado: $" + capital);
    }
    
}
