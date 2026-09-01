/* Calcule e imprima el número de términos necesarios para que el valor de la siguiente sumatoria se 
aproxime los más cercanamente a 1000 sin que lo exceda: ∑((k∧2+1)/k), donde k=1,2,3,4,...  */

public class Ejercicio55 {

    public static void main(String[] args) {

        int k = 1;
        double suma = 0;
        double termino;

        do {
            termino = (Math.pow(k, 2) + 1) / k;

            if (suma + termino <= 1000) {
                suma = suma + termino;
                k++;
            }

        } while (suma + ((Math.pow(k, 2) + 1) / k) <= 1000);

        System.out.println("Número de términos: " + (k - 1));
        System.out.println("Valor de la sumatoria: " + suma);
    }
    
}
