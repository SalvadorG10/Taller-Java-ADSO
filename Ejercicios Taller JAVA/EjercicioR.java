/*Resuelva el problema que tienen en una gasolinera.  Los surtidores de la misma registran lo que 
surten en galones, pero el precio de la gasolina está fijado en litros.  Se requiere que calcule y muestre 
lo que hay que cobrarle a un cliente, considerando que: (a) cada galón tiene 3.785 litros; (b) el precio 
del litro es de 100 Bolívares. */

public class EjercicioR {

    public static void main(String[] args) {
        
        double Galon;
        double ValorF;

         System.out.println("**************************************************************************");

        System.out.println("Cantidad de galones registrados");
        Galon = Double.parseDouble(System.console().readLine());

        ValorF = (Galon*3.785)*100;

        System.out.println("El valor total a pagar es de: "+ValorF+ "Bolivares");

         System.out.println("**************************************************************************");

    }

}