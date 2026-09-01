/*  Desarrolle un programa que capture las notas del primer parcial de Matemática, Programación   
e inglés de un grupo indeterminado de alumnos y calcule e imprima: 
a. Nota menor de Programación. 
b. Porcentaje de alumnos que no presentaron el examen de inglés, respecto a los que sí 
presentaron. 
c. Número de alumnos que aprobaron todas las materias. 
d. Promedio general en Programación. 
e. Porcentaje de alumnos que reprobaron Matemática, respecto al total de alumnos que 
presentaron el examen de matemática. */

public class Ejercicio59 {

    public class Main {
    public static void main(String[] args) {

        int alumnos;
        int alumno = 1;

        double matematica;
        double programacion;
        double ingles;

        double menorProgramacion = 5;
        double sumaProgramacion = 0;

        int noPresentaronIngles = 0;
        int presentaronIngles = 0;

        int aprobaronTodas = 0;

        int reprobaronMatematica = 0;
        int presentaronMatematica = 0;

        System.out.print("Ingrese el número de alumnos: ");
        alumnos = Integer.parseInt(System.console().readLine());

        do {

            System.out.println("\nAlumno " + alumno);

            System.out.print("Nota de Matemática (0 si no presentó): ");
            matematica = Double.parseDouble(System.console().readLine());

            System.out.print("Nota de Programación (0 si no presentó): ");
            programacion = Double.parseDouble(System.console().readLine());

            System.out.print("Nota de Inglés (0 si no presentó): ");
            ingles = Double.parseDouble(System.console().readLine());

            if (programacion < menorProgramacion) {
                menorProgramacion = programacion;
            }

            if (ingles == 0) {
                noPresentaronIngles++;
            } else {
                presentaronIngles++;
            }

            if (matematica >= 3 &&
                programacion >= 3 &&
                ingles >= 3) {

                aprobaronTodas++;
            }

            sumaProgramacion = sumaProgramacion + programacion;

            if (matematica > 0) {
                presentaronMatematica++;

                if (matematica < 3) {
                    reprobaronMatematica++;
                }
            }

            alumno++;

        } while (alumno <= alumnos);


        double promedioProgramacion =
                sumaProgramacion / alumnos;

        double porcentajeIngles = 0;

        if (presentaronIngles > 0) {
            porcentajeIngles =
                    ((double) noPresentaronIngles / presentaronIngles) * 100;
        }

        double porcentajeMatematica = 0;

        if (presentaronMatematica > 0) {
            porcentajeMatematica =
                    ((double) reprobaronMatematica / presentaronMatematica) * 100;
        }

        System.out.println("\n========== RESULTADOS ==========");

        System.out.println("a. Nota menor de Programación: "
                + menorProgramacion);

        System.out.println("b. Porcentaje de alumnos que no presentaron "
                + "Inglés respecto a los que sí presentaron: "
                + porcentajeIngles + "%");

        System.out.println("c. Número de alumnos que aprobaron todas "
                + "las materias: " + aprobaronTodas);

        System.out.println("d. Promedio general en Programación: "
                + promedioProgramacion);

        System.out.println("e. Porcentaje de alumnos que reprobaron "
                + "Matemática respecto a los que presentaron: "
                + porcentajeMatematica + "%");
    }
}
    
}
