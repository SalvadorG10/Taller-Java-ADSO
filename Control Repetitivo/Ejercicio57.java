/*Para calcular la raíz cuadrada de un número N positivo, Herón de Alejandría ideó la siguiente fórmula:   
RN = (X + N / X) /2, donde RN es la raíz de N y se calcula hasta cuando la diferencia entre X y RN es 
menor que 0.000001; tomando X el valor de RN en cada iteración. Se debe leer el número y asegurar 
que es positivo. Se puede iniciar el cálculo dándole a X el valor 0.1.   */

public class Ejercicio57 {

     public static void main(String[] args) {

        double N;
        double X = 0.1;
        double RN;

        do {
            System.out.print("Ingrese un número positivo: ");
            N = Double.parseDouble(System.console().readLine());

            if (N <= 0) {
                System.out.println("Error: el número debe ser positivo.");
            }

        } while (N <= 0);

        do {
            RN = (X + N / X) / 2;

            if (Math.abs(X - RN) >= 0.000001) {
                X = RN;
            }

        } while (Math.abs(X - RN) >= 0.000001);

        System.out.println("La raíz cuadrada de " + N + " es: " + RN);
    }
    
}
