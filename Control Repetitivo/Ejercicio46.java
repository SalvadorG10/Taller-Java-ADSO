/* Sea N y K dos enteros positivos, con K < N. Se desea escribir un programa que escriba el valor de 
N,N-1,N-2,..., y así sucesivamente hasta llegar al valor de K.  */

import java.util.Scanner;

public class Ejercicio46 {

    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        int N,K;

        System.out.println("Ingresar el valor de N");
        N = Lapiz.nextInt();
        System.out.println("Ingresar un valor para K menor que el valor de N");
        K = Lapiz.nextInt();

        do {
            System.out.println("Valor de N: "+N+" Valor de K: "+K);
            N--;
        }

        while (K<=N);

        Lapiz.close();

    }
}