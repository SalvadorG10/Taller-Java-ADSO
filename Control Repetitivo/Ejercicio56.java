/*  Efectuar la división de dos números enteros, utilizando el método de las restas sucesivas.  Observe 
el siguiente ejemplo: 
a. Dividir 8 entre 2 
b. 8 – 2 = 6 
c. 6 – 2 = 4 número de restas efectuadas es igual al cociente =4 
d. 4 – 2 = 2 
e. 2 – 2 = 0   resto de la división */

public class Ejercicio56 {

    public static void main(String[] args) {

        int dividendo;
        int divisor;
        int cociente = 0;
        int residuo;

        System.out.print("Ingrese el dividendo: ");
        dividendo = Integer.parseInt(System.console().readLine());

        System.out.print("Ingrese el divisor: ");
        divisor = Integer.parseInt(System.console().readLine());

        residuo = dividendo;

        if (divisor > 0) {

            do {
                residuo = residuo - divisor;
                cociente++;

            } while (residuo >= divisor);

            System.out.println("Cociente: " + cociente);
            System.out.println("Residuo: " + residuo);

        } else {
            System.out.println("El divisor debe ser mayor que 0.");
        }
    }
    
}
