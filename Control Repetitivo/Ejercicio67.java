/* Una persona adquiere una deuda  de Bs. 12775, la cual cancela mediante pagos de montos crecientes 
de los cuales el primero es por Bs. 100 y además la diferencia de dos pagos consecutivos es Bs. 125.  
Determinar el número de pagos que realiza la persona así como el monto del último pago.  Muestre 
en pantalla una tabla con el monto de cada pago y el monto pendiente por cancelar. Respuesta: 
número pagos = 14, monto del último = 1725.  */

public class Ejercicio67 {
    public static void main(String[] args) {

        double deuda = 12775;
        double pago = 100;
        double incremento = 125;
        double pendiente = deuda;

        int numeroPago = 0;

        System.out.println("==============================================");
        System.out.println("          TABLA DE PAGOS");
        System.out.println("==============================================");
        System.out.printf("%-10s %-15s %-20s%n",
                "Pago", "Monto", "Pendiente");
        System.out.println("----------------------------------------------");

        do {

            numeroPago++;

            if (pago > pendiente) {
                pago = pendiente;
            }

            pendiente = pendiente - pago;

            System.out.printf("%-10d %-15.2f %-20.2f%n",
                    numeroPago, pago, pendiente);

            pago = pago + incremento;

        } while (pendiente > 0);

        System.out.println("==============================================");
        System.out.println("Número de pagos: " + numeroPago);
        System.out.printf("Monto del último pago: Bs. %.2f%n",
                pago - incremento);
    }
    
}