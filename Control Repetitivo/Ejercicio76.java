/* Se desea obtener el promedio de g grupos que están en un mismo año escolar, siendo que cada 
grupo puede tener n alumnos que cada alumno puede llevar m materias y que en todas las materias 
se promedian tres calificaciones para obtener el promedio de la materia.  Lo que se desea es mostrar 
el promedio de los grupos, el promedio de cada grupo y el promedio de cada alumno.  */
import java.util.Scanner;

public class Ejercicio76 { 

    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        int cantidadGrupos;
        int cantidadAlumnos;
        int cantidadMaterias;

        int grupo = 1;
        int alumno;
        int materia;
        int calificacion;

        double nota;
        double sumaCalificaciones;
        double promedioMateria;

        double sumaPromediosAlumno;
        double promedioAlumno;

        double sumaPromediosGrupo;
        double promedioGrupo;

        double sumaPromediosGrupos;
        double promedioGeneral;

        System.out.print("Ingrese cantidad de grupos: ");
        cantidadGrupos = Lapiz.nextInt();

        sumaPromediosGrupos = 0;

        do {

            System.out.println("\n========== GRUPO " + grupo + " ==========");

            System.out.print("Ingrese cantidad de alumnos: ");
            cantidadAlumnos = Lapiz.nextInt();

            alumno = 1;
            sumaPromediosGrupo = 0;

            do {

                System.out.println("\n----- ALUMNO " + alumno + " -----");

                System.out.print("Ingrese cantidad de materias: ");
                cantidadMaterias = Lapiz.nextInt();

                materia = 1;
                sumaPromediosAlumno = 0;

                do {

                    System.out.println(
                            "\nMateria " + materia);

                    sumaCalificaciones = 0;
                    calificacion = 1;

                    do {

                        System.out.print(
                                "Ingrese calificación "
                                + calificacion + ": ");

                        nota = Lapiz.nextDouble();

                        sumaCalificaciones =
                                sumaCalificaciones + nota;

                        calificacion++;

                    } while (calificacion <= 3);

                    promedioMateria =
                            sumaCalificaciones / 3;

                    System.out.printf(
                            "Promedio de la materia: %.2f%n",
                            promedioMateria);

                    sumaPromediosAlumno =
                            sumaPromediosAlumno
                            + promedioMateria;

                    materia++;

                } while (materia <= cantidadMaterias);

                promedioAlumno =
                        sumaPromediosAlumno
                        / cantidadMaterias;

                System.out.printf(
                        "Promedio del alumno %d: %.2f%n",
                        alumno,
                        promedioAlumno);


                sumaPromediosGrupo =
                        sumaPromediosGrupo
                        + promedioAlumno;

                alumno++;

            } while (alumno <= cantidadAlumnos);

            promedioGrupo =
                    sumaPromediosGrupo
                    / cantidadAlumnos;

            System.out.printf(
                    "\nPromedio del grupo %d: %.2f%n",
                    grupo,
                    promedioGrupo);


            sumaPromediosGrupos =
                    sumaPromediosGrupos
                    + promedioGrupo;

            grupo++;

        } while (grupo <= cantidadGrupos);

        promedioGeneral =
                sumaPromediosGrupos
                / cantidadGrupos;


        System.out.println("\n==========================================");
        System.out.println("          RESULTADO GENERAL");
        System.out.println("==========================================");

        System.out.printf(
                "Promedio general de los grupos: %.2f%n",
                promedioGeneral);

        System.out.println("==========================================");

        Lapiz.close();
    }
    
}
