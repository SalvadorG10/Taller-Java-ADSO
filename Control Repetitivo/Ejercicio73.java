/* Un banco está interesado en diseñar un software que le permita calcular y generar ciertos listados 
sobre las deudas de sus clientes a créditos. El algoritmo debe procesar para cada estado  y sus 
agencias los clientes con pagarés pendientes a una fecha (dd/mm/aaaa) dad y generar los recibos 
correspondientes para ser enviados a los clientes. Cada estado, agencia y cliente es identificado por 
un código. Los pagarés tienen una fecha de vencimiento (dd/mm/aaaa), un monto a pagar y un 
número que lo identifica; un cliente debe tener más que un pagaré. 
Se quiere un algoritmo o programa que permita: 
• Imprimir un recibo para cada cliente cuyo encabezado es su código, nombre, dirección, 
código de estado y código de agencia. El detalle del recibo contendrá un número del pagaré, 
la fecha de vencimiento y el monto del pagaré. Al final del recibo debe colocar la cantidad  
de pagares pendientes y el monto total pendiente. 
• Imprimir por agencia su código, estado, la cantidad de clientes con pagares pendientes, 
monto total adeudado y el código de cliente con mayor deuda.
• Imprimir por estado su código, el monto total adeudado en el estado y el código de agencia 
con menor y mayor monto adeudado. 
• Calcular e imprimir el monto promedio adeudado en razón de los montos máximos 
adeudados por las agencias a nivel nacional. 
NOTA: Los cálculos se  deben realizar en función de una fecha dada. No se podrán utilizar vectores 
ni matrices.  */
import java.util.Scanner;

public class Ejercicio73 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        int diaCorte;
        int mesCorte;
        int anioCorte;
        int fechaCorte;

        System.out.println("===== FECHA DE CORTE =====");

        System.out.print("Día: ");
        diaCorte = Lapiz.nextInt();

        System.out.print("Mes: ");
        mesCorte = Lapiz.nextInt();

        System.out.print("Año: ");
        anioCorte = Lapiz.nextInt();

        fechaCorte = anioCorte * 10000
                + mesCorte * 100
                + diaCorte;

        int cantidadEstados;

        System.out.print("\nIngrese cantidad de estados: ");
        cantidadEstados = Lapiz.nextInt();

        int estado = 1;

        double sumaMaximosAgencias = 0;
        int cantidadAgencias = 0;


        do {

            int codigoEstado;
            int cantidadAgenciasEstado;

            double montoTotalEstado = 0;

            double menorMontoAgencia = Double.MAX_VALUE;
            double mayorMontoAgencia = -1;

            int codigoAgenciaMenor = 0;
            int codigoAgenciaMayor = 0;

            System.out.println("\n==================================");
            System.out.println("           ESTADO " + estado);
            System.out.println("==================================");

            System.out.print("Código del estado: ");
            codigoEstado = Lapiz.nextInt();

            System.out.print("Cantidad de agencias: ");
            cantidadAgenciasEstado = Lapiz.nextInt();

            int agencia = 1;

            do {

                int codigoAgencia;
                int cantidadClientes;

                double montoTotalAgencia = 0;
                int clientesConPagares = 0;

                double mayorDeudaCliente = -1;
                int codigoClienteMayorDeuda = 0;

                System.out.println("\n---------- AGENCIA " + agencia + " ----------");

                System.out.print("Código de agencia: ");
                codigoAgencia = Lapiz.nextInt();

                System.out.print("Cantidad de clientes: ");
                cantidadClientes = Lapiz.nextInt();

                int cliente = 1;

                do {

                    int codigoCliente;
                    String nombre;
                    String direccion;
                    int cantidadPagares;

                    double montoTotalCliente = 0;
                    int pagaresPendientes = 0;

                    System.out.println("\n----- CLIENTE " + cliente + " -----");

                    System.out.print("Código del cliente: ");
                    codigoCliente = Lapiz.nextInt();

                    Lapiz.nextLine();

                    System.out.print("Nombre: ");
                    nombre = Lapiz.nextLine();

                    System.out.print("Dirección: ");
                    direccion = Lapiz.nextLine();

                    System.out.print("Cantidad de pagarés: ");
                    cantidadPagares = Lapiz.nextInt();

                    int pagare = 1;

                    System.out.println("\n==========================================");
                    System.out.println("              RECIBO DE PAGO");
                    System.out.println("==========================================");
                    System.out.println("Código cliente: " + codigoCliente);
                    System.out.println("Nombre: " + nombre);
                    System.out.println("Dirección: " + direccion);
                    System.out.println("Código estado: " + codigoEstado);
                    System.out.println("Código agencia: " + codigoAgencia);
                    System.out.println("------------------------------------------");

                    do {

                        int numeroPagare;
                        int diaVencimiento;
                        int mesVencimiento;
                        int anioVencimiento;

                        int fechaVencimiento;
                        double montoPagare;

                        System.out.println("\nPagaré " + pagare);

                        System.out.print("Número del pagaré: ");
                        numeroPagare = Lapiz.nextInt();

                        System.out.print("Día de vencimiento: ");
                        diaVencimiento = Lapiz.nextInt();

                        System.out.print("Mes de vencimiento: ");
                        mesVencimiento = Lapiz.nextInt();

                        System.out.print("Año de vencimiento: ");
                        anioVencimiento = Lapiz.nextInt();

                        System.out.print("Monto del pagaré: ");
                        montoPagare = Lapiz.nextDouble();

                        fechaVencimiento =
                                anioVencimiento * 10000
                                + mesVencimiento * 100
                                + diaVencimiento;

                        if (fechaVencimiento <= fechaCorte) {

                            pagaresPendientes++;

                            montoTotalCliente =
                                    montoTotalCliente + montoPagare;

                            System.out.println(
                                    "Pagaré: " + numeroPagare);

                            System.out.printf(
                                    "Vencimiento: %02d/%02d/%04d%n",
                                    diaVencimiento,
                                    mesVencimiento,
                                    anioVencimiento);

                            System.out.printf(
                                    "Monto: Bs. %.2f%n",
                                    montoPagare);
                        }

                        pagare++;

                    } while (pagare <= cantidadPagares);

                    if (pagaresPendientes > 0) {

                        System.out.println("------------------------------------------");

                        System.out.println(
                                "Pagarés pendientes: "
                                + pagaresPendientes);

                        System.out.printf(
                                "Monto total pendiente: Bs. %.2f%n",
                                montoTotalCliente);

                        System.out.println(
                                "==========================================");

                        if (montoTotalCliente > mayorDeudaCliente) {

                            mayorDeudaCliente =
                                    montoTotalCliente;

                            codigoClienteMayorDeuda =
                                    codigoCliente;
                        }

                        clientesConPagares++;

                        montoTotalAgencia =
                                montoTotalAgencia
                                + montoTotalCliente;

                    }

                    cliente++;

                } while (cliente <= cantidadClientes);

                System.out.println("\n==========================================");
                System.out.println("           RESUMEN DE AGENCIA");
                System.out.println("==========================================");

                System.out.println(
                        "Código de agencia: " + codigoAgencia);

                System.out.println(
                        "Código de estado: " + codigoEstado);

                System.out.println(
                        "Clientes con pagarés pendientes: "
                        + clientesConPagares);

                System.out.printf(
                        "Monto total adeudado: Bs. %.2f%n",
                        montoTotalAgencia);

                if (clientesConPagares > 0) {

                    System.out.println(
                            "Cliente con mayor deuda: "
                            + codigoClienteMayorDeuda);
                }

                if (montoTotalAgencia < menorMontoAgencia) {

                    menorMontoAgencia =
                            montoTotalAgencia;

                    codigoAgenciaMenor =
                            codigoAgencia;
                }

                if (montoTotalAgencia > mayorMontoAgencia) {

                    mayorMontoAgencia =
                            montoTotalAgencia;

                    codigoAgenciaMayor =
                            codigoAgencia;
                }

                sumaMaximosAgencias =
                        sumaMaximosAgencias
                        + montoTotalAgencia;

                cantidadAgencias++;

                montoTotalEstado =
                        montoTotalEstado
                        + montoTotalAgencia;

                agencia++;

            } while (agencia <= cantidadAgenciasEstado);

            System.out.println("\n==========================================");
            System.out.println("             RESUMEN DEL ESTADO");
            System.out.println("==========================================");

            System.out.println(
                    "Código de estado: " + codigoEstado);

            System.out.printf(
                    "Monto total adeudado: Bs. %.2f%n",
                    montoTotalEstado);

            System.out.println(
                    "Agencia con menor monto adeudado: "
                    + codigoAgenciaMenor);

            System.out.println(
                    "Agencia con mayor monto adeudado: "
                    + codigoAgenciaMayor);

            estado++;

        } while (estado <= cantidadEstados);

        double promedioMaximosAgencias = 0;

        if (cantidadAgencias > 0) {

            promedioMaximosAgencias =
                    sumaMaximosAgencias / cantidadAgencias;
        }

        System.out.println("\n==========================================");
        System.out.println("          RESULTADO NACIONAL");
        System.out.println("==========================================");

        System.out.printf(
                "Monto promedio adeudado por las agencias: "
                + "Bs. %.2f%n",
                promedioMaximosAgencias);

        Lapiz.close();
    }
    
}
