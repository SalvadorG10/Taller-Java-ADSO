/* Una empresa quiere hacer una compra de varias piezas de la misma clase a un fabricante de 
refacciones.  La empresa dependiendo del monto total de la compra, decidirá qué hacer para pagar 
al fabricante.  Si el monto total de la compra excede de $500000 la empresa tendrá la capacidad 
de invertir de su propio dinero un 55% del monto de la compra, pedir presta al banco un 30% y el 
resto lo pagará solicitando un crédito al fabricante.  Si el monto total de la compra no excede de 
$500000 la empresa tendrá capacidad de invertir de su propio dinero un 70% y el restante 30% lo 
pagará solicitando crédito al fabricante.  El fabricante cobra por concepto de intereses un 20% 
sobre la cantidad que se le pague a crédito.  Calcule y muestre la cantidad a invertir de los fondos 
de la empresa, la cantidad a pagar a crédito, el monto a pagar por intereses y si es necesario, la 
cantidad prestada al banco.   */

public class Ejercicio28 {

    public static void main(String[] args) {

        double Compra;
        double Efectivo;
        double Banco;
        double CFabricante;
        double IFabricante;

        System.out.println("Ingrese el valor de la compra: ");
        Compra = Double.parseDouble(System.console().readLine());

        if (Compra>500000) {

            Efectivo = Compra*0.55;
            Banco = Compra*0.3;
            CFabricante = Compra*0.15;
            IFabricante = CFabricante*0.2;

            System.out.println("El valor a pagar en efectivo es: "+Efectivo+"\nEl valor a solicitar en el banco es: "+Banco+"\nEl valor a solicitar al fabricante es de: "+CFabricante+"\nEl total de interes a pagar al fabricante es: "+IFabricante);
        }

        else {

            Efectivo = Compra*0.7;
            CFabricante = Compra*0.3;
            IFabricante = CFabricante*0.2;

            System.out.println("El valor a pagar en efectivo es: "+Efectivo+"\nEl valor a solicitar al fabricante es de: "+CFabricante+"\nEl total de interes a pagar al fabricante es: "+IFabricante);
        }

    }
    
}
