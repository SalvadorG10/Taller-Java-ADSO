/*Un comerciante de computadores ofrece P precio por compra al contado ó 12 cuotas de T Bolívares 
cada una.  Desarrolle un programa para calcular y mostrar cuál es el porcentaje que se cobra por el 
recargo en el pago del computador por cuotas. */

public class EjercicioV {

    public static void main(String[] args) {

        double P;
        double I;
        double PI;
        double F;

        System.out.println("**************************************************************************");

        System.out.println("Digite por favor el precio del producto pagando a contado: ");
        P = Double.parseDouble(System.console().readLine());

        System.out.println("Digite por favor el interes del producto pagando a cuotas: ");
        I = Double.parseDouble(System.console().readLine());

        PI = 12*(P*(I/100));

        F = PI+P;

        System.out.println("El valor a total a pagar con intereses en 12 meses es de: "+F);
        System.out.println("El costo intereses total es de: "+PI);

        System.out.println("**************************************************************************");
    
    }
    
}
