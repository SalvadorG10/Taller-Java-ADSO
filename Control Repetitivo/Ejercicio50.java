/* Desarrolle un algoritmo o programa que permita calcular y mostrar la suma de todos los números 
pares comprendidos entre 97 y 1003.   Respuesta: 249150  */

public class Ejercicio50 {

    public static void main (String[] args) {

        int Par=98;
        int Total=0;

        do { Total=Par+Total;
            Par+=2;
        } while (Par<=1003);

        System.out.print(Total);
    }
    
}
