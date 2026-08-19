import java.util.Scanner;

public class Ejercicio42 {

    public static void main(String[] args) {

        Scanner lapiz = new Scanner(System.in);

        double edad;
        double hemoglobina;
        double limiteInferior;
        String sexo;

        System.out.print("Ingrese la edad en años: ");
        edad = lapiz.nextDouble();

        System.out.print("Ingrese el nivel de hemoglobina (g%): ");
        hemoglobina = lapiz.nextDouble();

        if (edad < 1) {

            System.out.print("Ingrese la edad en meses: ");
            int meses = lapiz.nextInt();

            if (meses <= 1) {
                limiteInferior = 13;

            } else if (meses <= 6) {
                limiteInferior = 10;

            } else {
                limiteInferior = 11;
            }

        } else if (edad <= 5) {

            limiteInferior = 11.5;

        } else if (edad <= 10) {

            limiteInferior = 12.6;

        } else if (edad <= 15) {

            limiteInferior = 13;

        } else {

            System.out.print("Ingrese el sexo (M = Mujer, H = Hombre): ");
            sexo = lapiz.next();

            if (sexo.equalsIgnoreCase("M")) {
                limiteInferior = 12;

            } else {
                limiteInferior = 14;
            }
        }

        System.out.println("\n--- RESULTADO ---");

        if (hemoglobina < limiteInferior) {
            System.out.println("Resultado: POSITIVO");
            System.out.println("La persona tiene ANEMIA.");
        } else {
            System.out.println("Resultado: NEGATIVO");
            System.out.println("La persona NO tiene anemia.");
        }

        lapiz.close();
    
}
}