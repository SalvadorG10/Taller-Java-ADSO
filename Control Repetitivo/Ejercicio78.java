/* Una empresa comercializadora de productos cerámicos con sucursales y puntos de venta a nivel 
nacional está interesada en desarrollar un software que le permita controlar sus ventas.  Cada 
sucursal posee un monto de venta esperado el cual debe cubrir y tiene asignados varios puntos de 
venta, los cuales debe controlar. La sucursal es identificada con un código entero positivo de dos 
dígitos y los puntos de venta por un código entero positivo de cuatro dígitos, en el cual los dos 
primeros dígitos corresponden al código de la sucursal a la cual reporta.  Los productos 
comercializados por la empresa son identificados por un código que va del 1 al 3, el PVP de cada uno 
es dado como constante y todos los puntos de venta, venden los 3 tipos de productos.  El 10% de las 
ventas brutas de cada punto de venta es repartido entre los vendedores de la misma en forma 
equitativa como comisión de venta.  Se requiere que desarrolle un programa que responda a lo 
siguiente: 
• Imprimir por punto de venta: su código, las unidades vendidas, el monto neto de la venta, 
el monto pagado por comisión a los vendedores y el código del producto con menor número 
de unidades vendidas. 
• Calcular y mostrar por sucursal su código, descripción, el monto total vendido, el porcentaje 
de venta alcanzado en función de lo esperado y el código y monto del punto de venta que 
más pagó por comisión de venta. 
• Calcular y mostrar el porcentaje de las sucursales que alcanzaron el monto de venta 
esperado. */
import java.util.Scanner;

public class Ejercicio78 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        final double PVP1 = 100.00;
        final double PVP2 = 150.00;
        final double PVP3 = 200.00;

        final double PORCENTAJE_COMISION = 0.10;

        int cantidadSucursales;
        int sucursal = 1;

        int sucursalesAlcanzaron = 0;

        System.out.print("Ingrese cantidad de sucursales: ");
        cantidadSucursales = Lapiz.nextInt();

        do {

            int codigoSucursal;
            String descripcionSucursal;
            double montoEsperado;
            int cantidadPuntosVenta;

            double totalVendidoSucursal = 0;

            double mayorComisionSucursal = -1;
            int codigoPuntoMayorComision = 0;

            System.out.println("\n==========================================");
            System.out.println("             SUCURSAL " + sucursal);
            System.out.println("==========================================");

            System.out.print("Código de sucursal (2 dígitos): ");
            codigoSucursal = Lapiz.nextInt();

            Lapiz.nextLine();

            System.out.print("Descripción de la sucursal: ");
            descripcionSucursal = Lapiz.nextLine();

            System.out.print("Monto de venta esperado: ");
            montoEsperado = Lapiz.nextDouble();

            System.out.print("Cantidad de puntos de venta: ");
            cantidadPuntosVenta = Lapiz.nextInt();

            int punto = 1;

            do {

                int codigoPuntoVenta;
                int cantidadVendedores;

                int unidadesProducto1;
                int unidadesProducto2;
                int unidadesProducto3;

                int totalUnidades;

                double ventaProducto1;
                double ventaProducto2;
                double ventaProducto3;

                double ventaBruta;
                double comision;
                double ventaNeta;

                int productoMenor;


                System.out.println("\n---------- PUNTO DE VENTA "
                        + punto + " ----------");

                System.out.print("Código del punto de venta: ");
                codigoPuntoVenta = Lapiz.nextInt();

                if (codigoPuntoVenta / 100 != codigoSucursal) {

                    System.out.println(
                            "ADVERTENCIA: El código del punto "
                            + "no corresponde a la sucursal.");
                }

                System.out.print("Cantidad de vendedores: ");
                cantidadVendedores = Lapiz.nextInt();

                System.out.print(
                        "Unidades vendidas del producto 1: ");

                unidadesProducto1 = Lapiz.nextInt();

                System.out.print(
                        "Unidades vendidas del producto 2: ");

                unidadesProducto2 = Lapiz.nextInt();

                System.out.print(
                        "Unidades vendidas del producto 3: ");

                unidadesProducto3 = Lapiz.nextInt();

                ventaProducto1 =
                        unidadesProducto1 * PVP1;

                ventaProducto2 =
                        unidadesProducto2 * PVP2;

                ventaProducto3 =
                        unidadesProducto3 * PVP3;

                ventaBruta =
                        ventaProducto1
                        + ventaProducto2
                        + ventaProducto3;

                comision =
                        ventaBruta * PORCENTAJE_COMISION;

                ventaNeta =
                        ventaBruta - comision;

                totalUnidades =
                        unidadesProducto1
                        + unidadesProducto2
                        + unidadesProducto3;

                if (unidadesProducto1 <= unidadesProducto2
                        && unidadesProducto1 <= unidadesProducto3) {

                    productoMenor = 1;

                } else if (unidadesProducto2 <= unidadesProducto1
                        && unidadesProducto2 <= unidadesProducto3) {

                    productoMenor = 2;

                } else {

                    productoMenor = 3;
                }

                System.out.println("\n------------------------------------------");
                System.out.println("      INFORMACIÓN DEL PUNTO DE VENTA");
                System.out.println("------------------------------------------");

                System.out.println(
                        "Código: " + codigoPuntoVenta);

                System.out.println(
                        "Unidades vendidas: " + totalUnidades);

                System.out.printf(
                        "Monto neto de venta: Bs. %.2f%n",
                        ventaNeta);

                System.out.printf(
                        "Monto pagado por comisión: Bs. %.2f%n",
                        comision);

                System.out.println(
                        "Producto con menor unidades vendidas: "
                        + productoMenor);

                totalVendidoSucursal =
                        totalVendidoSucursal + ventaNeta;

                if (comision > mayorComisionSucursal) {

                    mayorComisionSucursal = comision;

                    codigoPuntoMayorComision =
                            codigoPuntoVenta;
                }


                punto++;

            } while (punto <= cantidadPuntosVenta);

            double porcentajeAlcanzado;

            porcentajeAlcanzado =
                    (totalVendidoSucursal * 100.0)
                    / montoEsperado;

            if (totalVendidoSucursal >= montoEsperado) {

                sucursalesAlcanzaron++;
            }

            System.out.println("\n==========================================");
            System.out.println("          RESUMEN DE SUCURSAL");
            System.out.println("==========================================");

            System.out.println(
                    "Código: " + codigoSucursal);

            System.out.println(
                    "Descripción: " + descripcionSucursal);

            System.out.printf(
                    "Monto total vendido: Bs. %.2f%n",
                    totalVendidoSucursal);

            System.out.printf(
                    "Porcentaje alcanzado: %.2f%%%n",
                    porcentajeAlcanzado);

            System.out.println(
                    "Punto de venta que más pagó "
                    + "por comisión: "
                    + codigoPuntoMayorComision);

            System.out.printf(
                    "Monto de comisión: Bs. %.2f%n",
                    mayorComisionSucursal);

            sucursal++;

        } while (sucursal <= cantidadSucursales);

        double porcentajeSucursales;

        porcentajeSucursales =
                (sucursalesAlcanzaron * 100.0)
                / cantidadSucursales;

        System.out.println("\n==========================================");
        System.out.println("          RESULTADO GENERAL");
        System.out.println("==========================================");

        System.out.printf(
                "Porcentaje de sucursales que alcanzaron "
                + "el monto esperado: %.2f%%%n",
                porcentajeSucursales);

        System.out.println("==========================================");

        Lapiz.close();
    }
    
}
