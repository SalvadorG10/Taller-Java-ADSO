/*Suponga que a partir de una Tonelada de maíz una planta productora obtiene M kilogramos de 
harina y N litros de aceite.  La planta vende cada bulto de 24 paquetes de un kilogramo de harina en 
Bs. B1 y cada caja de 15 envases de aceite en Bs. B2.  Suponiendo que la planta vende todo lo que 
produce, calcular el ingreso total por la venta de cada tonelada de maíz, sabiendo además que cada 
kilogramo de harina y cada litro de aceite que restan del embalaje se venden al detal a los precios de 
Bs. B3 y Bs. B4 respectivamente.  Pruebe su algoritmo o programa con los sig. Valores: M=452, 
N=197, B1=132, B2= 180, B3= 7,50 y B4= 14,50. Respuesta: 4895  */

public class EjercicioW {

    public static void main(String[] args) {
        
        int M;
        int N;
        int BM;       /*Bultos de harina */
        int RM;         /*Harina restante */
        int BN;         /*Caja de aceite */
        int RN;         /*Aceite restante */
        double B1;
        double B2;
        double B3;
        double B4;
        double GM;      /*Ganancia total harina */
        double GN;      /*Ganancia total aceite */
        double GT;       /*Ganancia total */

        System.out.println("**************************************************************************");

        System.out.println("Digite por favor la catidad de kilogramos de harina producidos: ");
        M = Integer.parseInt(System.console().readLine());

        System.out.println("Digite por favor la catidad de litros de aceite producidos: ");
        N = Integer.parseInt(System.console().readLine());

        System.out.print("Ingrese el precio del bulto de harina: ");
        B1 = Double.parseDouble(System.console().readLine());

        System.out.print("Ingrese el precio de la caja de aceite: ");
        B2 = Double.parseDouble(System.console().readLine());

        System.out.print("Ingrese el precio del kg de harina al detal: ");
        B3 = Double.parseDouble(System.console().readLine());

        System.out.print("Ingrese el precio del litro de aceite al detal: ");
        B4 = Double.parseDouble(System.console().readLine());

        BM = M/24;
        RM = M%24;
        GM = (BM*B1)+(RM*B3);

        BN = N/15;
        RN = N%15;
        GN = (BN*B2)+(RN*B4);

        GT = GN+GM;

        System.out.println("El ingreso total por tonelada es de: "+GT);

        System.out.println("**************************************************************************");

    }
    
}
