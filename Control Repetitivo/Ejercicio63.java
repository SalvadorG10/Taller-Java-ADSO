/* En una encuesta de alumnos se tomaron los siguientes datos: edad, sexo, estado civil, y especialidad 
que cursa.  La empresa encuestadora, desea generar las siguientes estadísticas: 
a. Promedio de edad de las mujeres. 
b. Promedio de edad de los hombres. 
c. Cantidad de hombres y de mujeres encuestados. 
d. Porcentaje de personas para cada uno de los tipos de estado civil, respecto al total. 
e. Cantidad de alumnos por especialidad y porcentaje que representan. 
f. Porcentaje de mujeres adultas, tomando en cuenta que los adultos son los que tienen más 
de 21 años. 
g. Porcentaje de hombres jóvenes, tomando en cuenta que estos son los que tienen menos 
de 21 años, pero más de 17. 
h. Cantidad de hombres solteros y cantidad de mujeres solteras.  */

public class Ejercicio63 {

    public static void main(String[] args) {

        int edad;
        int sexo;
        int estadoCivil;
        int especialidad;
        int continuar;

        int total = 0;

        int hombres = 0;
        int mujeres = 0;

        int sumaEdadHombres = 0;
        int sumaEdadMujeres = 0;

        int solteros = 0;
        int casados = 0;
        int unionLibre = 0;
        int divorciados = 0;
        int viudos = 0;

        int software = 0;
        int sistemas = 0;
        int electronica = 0;
        int contabilidad = 0;
        int otraEspecialidad = 0;

        int mujeresAdultas = 0;

        int hombresJovenes = 0;

        int hombresSolteros = 0;
        int mujeresSolteras = 0;

        do {

            System.out.println("\n========== DATOS DEL ALUMNO ==========");

            System.out.print("Ingrese la edad: ");
            edad = Integer.parseInt(System.console().readLine());

            System.out.print("Sexo (1=Mujer, 2=Hombre): ");
            sexo = Integer.parseInt(System.console().readLine());

            System.out.println("Estado civil:");
            System.out.println("1 = Soltero");
            System.out.println("2 = Casado");
            System.out.println("3 = Unión libre");
            System.out.println("4 = Divorciado");
            System.out.println("5 = Viudo");

            System.out.print("Seleccione: ");
            estadoCivil = Integer.parseInt(System.console().readLine());

            System.out.println("\nEspecialidad:");
            System.out.println("1 = Análisis y Desarrollo de Software");
            System.out.println("2 = Sistemas");
            System.out.println("3 = Electrónica");
            System.out.println("4 = Contabilidad");
            System.out.println("5 = Otra");

            System.out.print("Seleccione: ");
            especialidad = Integer.parseInt(System.console().readLine());

            total++;

            if (sexo == 1) {

                mujeres++;
                sumaEdadMujeres += edad;

                if (edad > 21) {
                    mujeresAdultas++;
                }

            } else if (sexo == 2) {

                hombres++;
                sumaEdadHombres += edad;

                if (edad < 21 && edad > 17) {
                    hombresJovenes++;
                }
            }

            if (estadoCivil == 1) {

                solteros++;

                if (sexo == 1) {
                    mujeresSolteras++;
                } else if (sexo == 2) {
                    hombresSolteros++;
                }

            } else if (estadoCivil == 2) {

                casados++;

            } else if (estadoCivil == 3) {

                unionLibre++;

            } else if (estadoCivil == 4) {

                divorciados++;

            } else if (estadoCivil == 5) {

                viudos++;
            }

            if (especialidad == 1) {

                software++;

            } else if (especialidad == 2) {

                sistemas++;

            } else if (especialidad == 3) {

                electronica++;

            } else if (especialidad == 4) {

                contabilidad++;

            } else if (especialidad == 5) {

                otraEspecialidad++;
            }


            System.out.print("\n¿Desea ingresar otro alumno? (1=Sí, 0=No): ");
            continuar = Integer.parseInt(System.console().readLine());

        } while (continuar == 1);

        double promedioMujeres = 0;

        if (mujeres > 0) {
            promedioMujeres =
                    (double) sumaEdadMujeres / mujeres;
        }

        double promedioHombres = 0;

        if (hombres > 0) {
            promedioHombres =
                    (double) sumaEdadHombres / hombres;
        }

        double porcentajeSolteros =
                ((double) solteros / total) * 100;

        double porcentajeCasados =
                ((double) casados / total) * 100;

        double porcentajeUnionLibre =
                ((double) unionLibre / total) * 100;

        double porcentajeDivorciados =
                ((double) divorciados / total) * 100;

        double porcentajeViudos =
                ((double) viudos / total) * 100;

        double porcentajeMujeresAdultas = 0;

        if (mujeres > 0) {
            porcentajeMujeresAdultas =
                    ((double) mujeresAdultas / mujeres) * 100;
        }

        double porcentajeHombresJovenes = 0;

        if (hombres > 0) {
            porcentajeHombresJovenes =
                    ((double) hombresJovenes / hombres) * 100;
        }

        System.out.println("\n\n========== RESULTADOS ==========");

        System.out.println("\na. Promedio de edad de las mujeres: "
                + promedioMujeres);

        System.out.println("b. Promedio de edad de los hombres: "
                + promedioHombres);

        System.out.println("c. Cantidad de mujeres: " + mujeres);
        System.out.println("   Cantidad de hombres: " + hombres);

        System.out.println("\nd. Porcentaje por estado civil:");

        System.out.println("   Solteros: "
                + porcentajeSolteros + "%");

        System.out.println("   Casados: "
                + porcentajeCasados + "%");

        System.out.println("   Unión libre: "
                + porcentajeUnionLibre + "%");

        System.out.println("   Divorciados: "
                + porcentajeDivorciados + "%");

        System.out.println("   Viudos: "
                + porcentajeViudos + "%");

        System.out.println("\ne. Cantidad y porcentaje por especialidad:");

        System.out.println("   Análisis y Desarrollo de Software: "
                + software + " alumnos - "
                + ((double) software / total) * 100 + "%");

        System.out.println("   Sistemas: "
                + sistemas + " alumnos - "
                + ((double) sistemas / total) * 100 + "%");

        System.out.println("   Electrónica: "
                + electronica + " alumnos - "
                + ((double) electronica / total) * 100 + "%");

        System.out.println("   Contabilidad: "
                + contabilidad + " alumnos - "
                + ((double) contabilidad / total) * 100 + "%");

        System.out.println("   Otra: "
                + otraEspecialidad + " alumnos - "
                + ((double) otraEspecialidad / total) * 100 + "%");

        System.out.println("\nf. Porcentaje de mujeres adultas: "
                + porcentajeMujeresAdultas + "%");

        System.out.println("g. Porcentaje de hombres jóvenes: "
                + porcentajeHombresJovenes + "%");

        System.out.println("h. Hombres solteros: "
                + hombresSolteros);

        System.out.println("   Mujeres solteras: "
                + mujeresSolteras);
    }
    
}
