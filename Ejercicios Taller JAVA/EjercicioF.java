public class EjercicioF {
    
    public static void main (String [] args) {

        float hombres;
        float mujeres;
        float porcentajeH;
        float porcentajeM;

        System.out.println("**************************************************************************");

        System.out.println("Ingrese el total de hombres: ");
        hombres = Integer.parseInt(System.console().readLine());

        System.out.println("Ingrese el total de mujeres: ");
        mujeres = Integer.parseInt(System.console().readLine());

        porcentajeH = (hombres*100)/(hombres + mujeres);
        porcentajeM = (mujeres*100)/(hombres + mujeres); 

        System.out.println("El porcentaje de hombres es: " + porcentajeH + "%");
        System.out.println("El porcentaje de mujeres es: " + porcentajeM + "%");

        System.out.println("**************************************************************************");

    }
}
