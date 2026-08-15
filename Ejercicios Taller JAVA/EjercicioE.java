public class EjercicioE {

    public static void main (String[] args) {

        float nota1;
        float nota2;
        float nota3;
        float promedio;
        float examen;
        float trabajo;
        float calificacion;

        System.out.println("**************************************************************************");
        
        System.out.println("Ingrese las tres notas del estudiante para conocer su calificación final: ");

        System.out.println("Ingrese la primera nota de parcial: ");
        nota1 = Integer.parseInt(System.console().readLine());

        System.out.println("Ingrese la segunda nota de parcial: ");
        nota2 = Integer.parseInt(System.console().readLine());

        System.out.println("Ingrese la tercera nota de parcial: ");
        nota3 = Integer.parseInt(System.console().readLine());

        promedio = (nota1 + nota2 + nota3) / 3;

        System.out.println("Ingrese la nota del examen final: ");
        examen = Integer.parseInt(System.console().readLine());

        System.out.println("Ingrese la nota del trabajo final: ");
        trabajo = Integer.parseInt(System.console().readLine());

        calificacion = ((promedio*55/100)+(examen*30/100)+(trabajo*15/100));

        System.out.println("La calificación final del estudiante es: " + calificacion);

        System.out.println("**************************************************************************");
    }
}
