/*Un investigador acaba de aplicar 64 cuestionarios de 23 preguntas cada uno; donde cada pregunta 
permite escoger entre 1 y 5, a un grupo de personas que constituyen su población.  Se desea que 
elabore un Programa, para ayudar al Investigador a procesar toda la información recopilada, para 
ello tome en cuenta lo siguiente:  necesita calcular el promedio de cada instrumento o escala para lo 
cual es necesaria la fórmula: PT/NT, donde PT representa el total de puntos de cada cuestionario que resulta de sumar los valores que el encuestado, encerró entre un círculo y NT es el total de preguntas 
del instrumento.  Estos valores se deben acumular, para al final calcular y mostrar lo siguiente: 
a. La media o promedio de todos los cuestionarios (promedio general). 
b. El promedio más alto obtenido y número de instrumento a que corresponde. 
c. 
El promedio más bajo obtenido y número de instrumento a que corresponde. 
d. Porcentaje de cuestionarios que obtuvieron un promedio inferior a 3, respecto a los que tuvieron un 
promedio superior a 4. 
e. Porcentaje de cuestionarios que obtuvieron un promedio entre 4.5 y 5 respecto al total procesado.  */

public class Ejercicio54 {
    public static void main(String[] args) {

        int cuestionario = 1;
        int pregunta;
        int respuesta;
        int PT;

        double promedio;
        double sumaPromedios = 0;
        double promedioAlto = 0;
        double promedioBajo = 5;

        int instrumentoAlto = 0;
        int instrumentoBajo = 0;

        int menores3 = 0;
        int mayores4 = 0;
        int entre45y5 = 0;

        do {

            PT = 0;
            pregunta = 1;

            System.out.println("\nCuestionario " + cuestionario);

            do {
                System.out.print("Ingrese respuesta de la pregunta "
                        + pregunta + " (1-5): ");

                respuesta = Integer.parseInt(System.console().readLine());

                if (respuesta >= 1 && respuesta <= 5) {
                    PT = PT + respuesta;
                    pregunta++;
                } else {
                    System.out.println("Error: ingrese un valor entre 1 y 5.");
                }

            } while (pregunta <= 23);

            promedio = (double) PT / 23;

            System.out.println("Promedio del cuestionario: " + promedio);

            sumaPromedios = sumaPromedios + promedio;

            if (promedio > promedioAlto) {
                promedioAlto = promedio;
                instrumentoAlto = cuestionario;
            }

            if (promedio < promedioBajo) {
                promedioBajo = promedio;
                instrumentoBajo = cuestionario;
            }

            if (promedio < 3) {
                menores3++;
            }

            if (promedio > 4) {
                mayores4++;
            }

            if (promedio >= 4.5 && promedio <= 5) {
                entre45y5++;
            }

            cuestionario++;

        } while (cuestionario <= 64);


        double promedioGeneral = sumaPromedios / 64;

        double porcentajeD = 0;

        if (mayores4 > 0) {
            porcentajeD = ((double) menores3 / mayores4) * 100;
        }

        double porcentajeE = ((double) entre45y5 / 64) * 100;


        System.out.println("\n========== RESULTADOS ==========");

        System.out.println("a. Promedio general: " + promedioGeneral);

        System.out.println("b. Promedio más alto: " + promedioAlto);
        System.out.println("   Instrumento: " + instrumentoAlto);

        System.out.println("c. Promedio más bajo: " + promedioBajo);
        System.out.println("   Instrumento: " + instrumentoBajo);

        System.out.println("d. Porcentaje de cuestionarios con promedio "
                + "inferior a 3 respecto a los superiores a 4: "
                + porcentajeD + "%");

        System.out.println("e. Porcentaje de cuestionarios con promedio "
                + "entre 4.5 y 5: " + porcentajeE + "%");
    }
}
