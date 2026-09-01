/* Escriba un programa que imprima todos los enteros positivos impares menores que 100 
omitiéndose aquellos que sean divisibles por 7. */

public class Ejercicio47 {

    public static void main (String[] args) {

        int P=1;

        do{
            if ( P % 7 !=0) {
                System.out.println(P);    
            }
            
            P+=2;}
        
        while(P<=100);
    }
        
}
