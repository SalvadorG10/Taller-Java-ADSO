/* Una empresa que comercializa cosméticos tiene organizados a sus vendedores en tres 
departamentos y ha establecido un programa de incentivos para incrementar su productividad.  El 
gerente, al final del mes, pide el importe global de las ventas de los tres departamentos y aquellos 
que excedan el 33% de las ventas totales se les paga una cantidad extra equivalente al 20% de su 
salario mensual.  Si todos los vendedores ganan lo mismo, determinar cuánto recibirán los 
vendedores de los tres departamentos al finalizar el mes.  */

public class Ejercicio29 {

    public static void main (String[] args) {

        double Salario, D1,D2,D3,Promedio,SalarioF; /*D1,D2,D3 Es el importe de ventas de cada departamento,PP = Porcentaje del promedio */

        System.out.println("Ingrese el valor del salario: ");
        Salario = Double.parseDouble(System.console().readLine());

        System.out.println("Ingrese el valor de ventas del primer departamento: ");
        D1 = Double.parseDouble(System.console().readLine());

        System.out.println("Ingrese el valor de ventas del segundo departamento: ");
        D2 = Double.parseDouble(System.console().readLine());

        System.out.println("Ingrese el valor de ventas del tercer departamento: ");
        D3 = Double.parseDouble(System.console().readLine());

        Promedio = (D1+D2+D3)/3;
        SalarioF = Salario + (Salario*0.2);

        if (D1 > Promedio) {

            System.out.println("El salarios del primer departamento es de: "+SalarioF);
        }

        else {

            System.out.println("El salarios del primer departamento es de: "+Salario);
        }

        if (D2 > Promedio) {

            System.out.println("El salarios del segundo departamento es de: "+SalarioF);
        }

        else {

            System.out.println("El salarios del segundo departamento es de: "+Salario);
        }

        if (D3 > Promedio) {

            System.out.println("El salarios del tercer departamento es de: "+SalarioF);
        }

        else {

            System.out.println("El salarios del tercer departamento es de: "+Salario);
        }

    }
    
}
