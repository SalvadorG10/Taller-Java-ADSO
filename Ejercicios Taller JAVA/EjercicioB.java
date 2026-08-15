public class EjercicioB {
    public static void main (String[] args) {

        int capital;
        int interes;
        int total;

        System.out.println("**************************************************************************");

        System.out.println("La siguiente será la ganacia del primer mes de inversion");
        System.out.println("Ingrese el capital inicial: ");

        capital=Integer.parseInt(System.console().readLine());
        interes= capital*2/100;

        total= capital+interes;

        System.out.println("La ganancia del primer mes es: " + interes);
        System.out.println("El total es: " + total);

        System.out.println("**************************************************************************");

    }
    
}
