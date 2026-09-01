/* Una empresa está interesada en automatizar el proceso anual de cálculo de intereses de mora y de 
descuentos en el cobro de las facturas de los clientes a crédito.  Para ello la empresa utiliza los 
siguientes criterios: 
a. Si la factura se paga se paga 60 días después de haber realizado la compra se cobra un 
interés de mora del 8% sobre el monto de la factura. 
b. Si la factura se paga entre 31 y 59 días después de haber realizado la compra se cobra un 
interés de mora del 6% sobre el monto de la factura. 
c. 
Si la factura se paga antes de los 15 días de haber realizado la compra se hace un descuento 
del 2% sobre el monto de la factura. 
Realice un algoritmo que lea los datos de las facturas por pantalla e imprima para cada factura el 
número, nombre del cliente, el monto a cancelar, el monto a pagar por interés de mora y monto 
descontado por pronto pago. 
Los datos de cada factura son: Número de factura (num-fac), nombre del cliente (num-cli), monto de 
la factura (mon-fac), fecha de compra (fec-com) y fecha de pago (fec-pag).  */

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Ejercicio60 {
        public static void main(String[] args) {

        int cantidadFacturas;
        int factura = 1;

        int numFac;
        String nombreCliente;
        double montoFactura;

        String fechaCompra;
        String fechaPago;

        LocalDate fecCom;
        LocalDate fecPag;

        long dias;

        double interesMora;
        double descuento;
        double montoCancelar;

        System.out.print("Ingrese la cantidad de facturas: ");
        cantidadFacturas = Integer.parseInt(System.console().readLine());

        do {

            System.out.println("\n========== FACTURA " + factura + " ==========");

            System.out.print("Número de factura: ");
            numFac = Integer.parseInt(System.console().readLine());

            System.out.print("Nombre del cliente: ");
            nombreCliente = System.console().readLine();

            System.out.print("Monto de la factura: ");
            montoFactura = Double.parseDouble(System.console().readLine());

            System.out.print("Fecha de compra (AAAA-MM-DD): ");
            fechaCompra = System.console().readLine();

            System.out.print("Fecha de pago (AAAA-MM-DD): ");
            fechaPago = System.console().readLine();

            fecCom = LocalDate.parse(fechaCompra);
            fecPag = LocalDate.parse(fechaPago);

            dias = ChronoUnit.DAYS.between(fecCom, fecPag);

            interesMora = 0;
            descuento = 0;

            if (dias >= 60) {

                interesMora = montoFactura * 0.08;

            } else if (dias >= 31 && dias <= 59) {

                interesMora = montoFactura * 0.06;

            } else if (dias < 15) {

                descuento = montoFactura * 0.02;
            }

            montoCancelar = montoFactura + interesMora - descuento;

            System.out.println("\n---------- RESULTADO ----------");
            System.out.println("Número de factura: " + numFac);
            System.out.println("Nombre del cliente: " + nombreCliente);
            System.out.println("Días transcurridos: " + dias);
            System.out.println("Monto de la factura: $" + montoFactura);
            System.out.println("Interés de mora: $" + interesMora);
            System.out.println("Descuento por pronto pago: $" + descuento);
            System.out.println("Monto a cancelar: $" + montoCancelar);

            factura++;

        } while (factura <= cantidadFacturas);
    }

}