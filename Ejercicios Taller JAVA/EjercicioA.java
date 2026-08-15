public class EjercicioA {

    public static void main (String[] args) {

        System.out.println("**************************************************************************");

        int edad1;
        int edad2;
        int edad3;
        int promedio;

        System.out.println("Digite por favor la primera edad:");
        edad1=Integer.parseInt(System.console().readLine());
        System.out.println("Digite por favor la segunda edad:");
        edad2=Integer.parseInt(System.console().readLine());
        System.out.println("Digite por favor la tercera edad:");
        edad3=Integer.parseInt(System.console().readLine());

        promedio=((edad1+edad2+edad3)/3);
        System.out.println("El promedio de las edades es: "+promedio);

        System.out.println("**************************************************************************");
    }

}