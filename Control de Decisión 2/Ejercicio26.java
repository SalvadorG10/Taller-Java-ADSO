/*Dados los datos A, B, C y D que representan números enteros; escriba un algoritmo que calcule el 
resultado de las siguientes expresiones: 
Si D=0 (A-C)2 
Si D>0  (A-B )3 / D  */

public class Ejercicio26 {
    
    public static void main(String[] args) {

        int A,B,C,D;
        double X;

        System.out.println("Por favor Digite el valor de A,B,C y D");
        A = Integer.parseInt(System.console().readLine());
        B = Integer.parseInt(System.console().readLine());
        C = Integer.parseInt(System.console().readLine());
        D = Integer.parseInt(System.console().readLine());

        if(D == 0) {

            X = Math.pow((A-C), 2);
        }

        else {

            X = Math.pow((A-B), 3)/D;
        }

        System.out.println("Total: "+X);
        
    }
}
