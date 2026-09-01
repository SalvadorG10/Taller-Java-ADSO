/* Dada la siguiente serie: 1 + ½ + ¼ + 1/8 + 1/16 + 1/32 + ...  Desarrolle un algoritmo o programa que 
determine el número de términos necesarios para obtener la suma que más se aproxime al valor de 
1.99.  Se debe imprimir el número de términos y el valor de la suma cuando cumpla la condición 
mencionada antes.  */

public class Ejercicio64 {

    public static void main(String[] args) {

        double suma = 0;
        double termino = 1;
        double objetivo = 1.99;

        double diferenciaActual;
        double diferenciaAnterior = Double.MAX_VALUE;

        int numeroTerminos = 0;

        do {
            suma = suma + termino;
            numeroTerminos++;

            diferenciaActual = Math.abs(objetivo - suma);

            termino = termino / 2;

        } while (diferenciaActual < diferenciaAnterior);

        numeroTerminos--;
        suma = suma - termino * 2;

        System.out.println("Número de términos: " + numeroTerminos);
        System.out.println("Valor de la suma: " + suma);
    }
    
}
