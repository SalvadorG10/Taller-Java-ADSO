public class EjercicioI {

    public static void main (String[] args) {

        double Horas;
        double ValorHora;
        double Descuento;
        double SalarioFinal;

        System.out.println("**************************************************************************");

        System.out.println("Ingrese el número de horas trabajadas: ");
        Horas = Double.parseDouble(System.console().readLine());

        System.out.println("Ingrese el valor de la hora trabajada: ");
        ValorHora = Double.parseDouble(System.console().readLine());

        Descuento = (Horas * ValorHora) * 0.2;
        SalarioFinal= (Horas * ValorHora) - Descuento;

        System.out.println("El salario final es: " + SalarioFinal);

        System.out.println("**************************************************************************");

    }
    
}
