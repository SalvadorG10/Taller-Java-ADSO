/* Una empresa requiere realizar el cálculo de la nómina semanal de un conjunto M de empleados; para 
ello dispone que los datos de entrada son: nombre, nacionalidad (V o E), edad, tipo de empleado 
(1,2,3) y número de horas trabajadas.  Con esta información se desea calcular e imprimir: 
a. Sueldo básico o bruto.  Considere para ello que el pago por hora depende del tipo de 
empleado, según la siguiente distribución:  
• Si el tipo empleado es 1       Bs. 5000
• Si el tipo empleado es 2       Bs. 10000 
• Si el tipo empleado es 3       Bs. 15000 
b. Seguro Social, que corresponde al 3% del Sueldo Básico, si éste último es mayor a 100000. 
c. Total, de venezolanos por tipo de empleado. 
d. Total, de Extranjeros cuya edad es impar. 
e. Promedio de edad de todos los empleados. 
f. Total, general a pagar en sueldos.  */
import java.util.Scanner;

public class Ejercicio53 {

    public static void main (String[] args) { 

        Scanner Lapiz = new Scanner (System.in);

        int Personas=0;
        int M;
        String Nombre;
        char Nacionalidad;
        int V;
        int E;
        int Edad;
        int TEdad;
        int PEdad;
        int Tipo;
        int Horas;

        System.out.println("Cantidad de empleados: ");
        M = Lapiz.nextInt();

        do { 

            System.out.println("Nombre: ");
            Nombre = Lapiz.nextLine();

            System.out.println("Nacionalidad: ");
            Nacionalidad = Lapiz.next().charAt(0);

            System.out.println("Edad: ");
            Edad = Lapiz.nextInt();

            System.out.println("Tipo de empleado: ");
            Tipo = Lapiz.nextInt();

            System.out.println("Horas trabajadas: ");
            Horas = Lapiz.nextInt();

            if (Tipo == 1){

            }

        } while (true);

    }
    
}
