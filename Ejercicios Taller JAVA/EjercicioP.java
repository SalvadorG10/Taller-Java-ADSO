public class EjercicioP {

    public static void main (String[] args) {

        double largo=4;
        double ancho=1.5;
        double area;
        double consumo=0.5;
        double piezasTotal;

        System.out.println("**************************************************************************");

        area = largo*ancho;
        piezasTotal = area/consumo;

        System.out.println("El total de piezas a fabricar por lamina es: "+piezasTotal+" piezas");

        System.out.println("**************************************************************************");
    }
    
}
