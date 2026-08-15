/*Un mayorista compra a un agricultor un lote de X naranjas a Bs. Y la docena. Después de vender 
todas las naranjas a los detallistas, obtiene Bs. K. Calcular el porcentaje de ganancia obtenida en la 
inversión.  Pruebe su programa con los siguientes valores: X=48000, Y=6, K=42000 para obtener 75% 
como resultado.  */

public class EjercicioU {

    public static void main(String[] args) {
        
        double X;
        double Y;
        double K;
        double I;
        double P;

        System.out.println("**************************************************************************");

        System.out.println("Digite por favor la cantida de naranjas compradas: ");
        X = Double.parseDouble(System.console().readLine());

        System.out.println("Digite por favor el valor por docena comprada: ");
        Y = Double.parseDouble(System.console().readLine());

        System.out.println("Digite por favor la cantida recolectada al vender el total de las naranjas: ");
        K = Double.parseDouble(System.console().readLine());

        I = X/12 * Y;
        P = ((K-I)/I)*100;

        System.out.println("El porcentaje de ganancia es de: "+P+"%");

        System.out.println("**************************************************************************");

    }
    
}
