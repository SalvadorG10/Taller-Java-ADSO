public class EjercicioD {

    public static void main(String[] args) {

        int descuento;
        int valorCompra;
        int total;

        System.out.println("**************************************************************************");

        System.out.println("Vamos a calcular el total de la compra con el descuento aplicado");
        System.out.println("Digite por favor el valor de la compra en numeros enteros: ");
        
        valorCompra=Integer.parseInt(System.console().readLine());
        descuento= valorCompra*15/100;
        total= valorCompra-descuento;

        System.out.println("El valor del descuento es: "+ descuento);
        System.out.println("El total de la compra con el descuento aplicado es: " + total);

        System.out.println("**************************************************************************");

    }
    
}
