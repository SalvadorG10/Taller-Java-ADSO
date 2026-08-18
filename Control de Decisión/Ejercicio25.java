/*Escriba un algoritmo, que dado como dato el sueldo de un trabajador, le aplique un aumento del 
15% si su sueldo es inferior a Bs. 40.000 y 12% en caso contrario. Imprima el nuevo sueldo del 
trabajador.  */

public class Ejercicio25 {

    public static void main(String[] arg) {

        double Sueldo;

        System.out.println("Por favor digite el sueldo actual: ");
        Sueldo = Double.parseDouble(System.console().readLine());

        if (Sueldo<40000) {

            Sueldo = Sueldo + (Sueldo*0.15);
            System.out.println("Su nuevo sueldo es de: "+Sueldo+" Bs");
        }

        else {

            Sueldo = Sueldo + (Sueldo*0.12);
            System.out.println("Su nuevo sueldo es de: "+Sueldo+" Bs");
        }
    }
    
}
