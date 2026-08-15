public class EjercicioC{

    public static void main (String[] args) {

        int sueldo;
        int comision;
        int total;
        int ventas;
        int totalVentas;

        System.out.println("**************************************************************************");

        System.out.println("Vamos a calcular el total del sueldo más las comisiones");
        System.out.println("Ingerese el valor del sueldo en numeros enteros: ");
        sueldo=Integer.parseInt(System.console().readLine());

        System.out.println("Ingerese la cantidad de ventas realizadas: ");
        ventas=Integer.parseInt(System.console().readLine());
        
        comision= sueldo*10/100;
        total= sueldo+(comision*ventas);
        totalVentas= ventas*comision;

        System.out.println("la comision por venta es: "+ comision);
        System.out.println("El total de ganancias por comisiones es: "+ totalVentas);
        System.out.println("El total del sueldo más las comisiones es: " + total);

        System.out.println("**************************************************************************");

    }


}
