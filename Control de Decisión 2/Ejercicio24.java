/*Un hombre desea saber cuánto dinero se generará por concepto de intereses sobre la cantidad 
que tiene en inversión en el banco.  El decidirá reinvertir los intereses siempre y cuando éstos 
excedan a $7000 y en ese caso, desea saber cuánto dinero tendrá finalmente en su cuenta. */

public class Ejercicio24 {

    public static void main(String[] args) {

        double Inversion;
        double PInteres; /*Porcentaje de Interes */
        double Interes;
        double Total;

        System.out.println("Inserte el valor de la inversión inicial: ");
        Inversion = Double.parseDouble(System.console().readLine());

        System.out.println("Inserte el porcentaje ofrecido por el banco: ");
        PInteres = Double.parseDouble(System.console().readLine());

        Interes = Inversion* (PInteres/100);
        Total = Interes + Inversion;

        if (Interes>7000){

            System.out.println("Los interes generados fueron : "+Interes);
            System.out.println("Sus interes fueron reinvertidos \nEl total en su cuenta actualmente es : "+Total);
            Interes = Total* (PInteres/100);
            System.out.println("El proximo valor de intereses generados sera de : "+Interes);
        }

        else{

            System.out.println("Los interes generados fueron : "+Interes);
            System.out.println("El total en su cuenta actualmente es : "+Total);

        }
        
    }


}