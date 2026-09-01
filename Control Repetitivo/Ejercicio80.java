/*La Oficina Central de Estadística e Informática (OCEI) desea conocer cierta información sobre la 
situación actual del país en cuanto a los niveles actuales de desempleo, analfabetismo y del potencial 
de profesionales existentes en Venezuela.  Los Estados son identificados por un código entero 
positivo de dos (02) dígitos significativos.  Las ciudades mediante un código de cuatro (04) dígitos 
significativos, de los cuales los dos últimos dígitos corresponden al Estado al cual pertenecen.  Los 
municipios se identifican con un código de cuatro (06) dígitos significativos, de los cuales los primeros 
dígitos corresponden al código de Estado y los dos siguientes dígitos a los dos primeros dígitos del 
código de la ciudad en la cual están ubicados.  Los datos fueron tomados de personas mayores de 18 
años y los mismos son los siguientes:  edad; nivel de educación (N: ninguna, B: básica, S: secundaria, 
P: profesional); situación actual (D: desempleado, E: empleado).  Se requiere que desarrolle un 
programa que cumpla con lo siguiente:   
• Determinar e imprimir por municipio el código y la cantidad de personas con las siguientes 
características: desempleado, sin ningún nivel de educación y mayores de 25 años.
• Calcular e imprimir el código de las ciudades cuyas personas establecidas en la parte anterior sean 
más del 50%. 
• Calcular e imprimir el código del Estado con mayor porcentaje de profesionales desempleados. */
import java.util.Scanner;

public class Ejercicio80 {

    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        final int CANTIDAD_ESTADOS = 5;

        int estado = 1;

        int codigoEstado;
        String codigoCiudad;
        int codigoMunicipio;

        int cantidadCiudades;
        int cantidadMunicipios;
        int cantidadPersonas;

        int ciudad;
        int municipio;
        int persona;

        int edad;
        char educacion;
        char situacion;

        int profesionalesDesempleadosEstado;
        int profesionalesEstado;

        double porcentajeProfesionalesDesempleados;

        double mayorPorcentajeProfesionales = -1;
        int estadoMayorProfesionales = 0;

        do {

            System.out.println("\n==========================================");
            System.out.println("              ESTADO " + estado);
            System.out.println("==========================================");

            System.out.print(
                    "Ingrese código del estado (2 dígitos): ");
            codigoEstado = Lapiz.nextInt();

            System.out.print("Cantidad de ciudades: ");
            cantidadCiudades = Lapiz.nextInt();

            profesionalesDesempleadosEstado = 0;
            profesionalesEstado = 0;

            ciudad = 1;

            do {

                System.out.println("\n---------- CIUDAD "
                        + ciudad + " ----------");

                System.out.print(
                        "Ingrese código de ciudad: ");
                codigoCiudad = Lapiz.next();

                System.out.print(
                        "Cantidad de municipios: ");
                cantidadMunicipios = Lapiz.nextInt();

                municipio = 1;

                do {

                    System.out.println(
                            "\n----- MUNICIPIO "
                            + municipio + " -----");

                    System.out.print(
                            "Ingrese código del municipio: ");
                    codigoMunicipio = Lapiz.nextInt();

                    System.out.print(
                            "Cantidad de personas: ");
                    cantidadPersonas = Lapiz.nextInt();

                    int desempleadosSinEducacionMayores25 = 0;


                    persona = 1;

                    do {

                        System.out.println(
                                "\nPersona " + persona);

                        System.out.print("Edad: ");
                        edad = Lapiz.nextInt();

                        System.out.print(
                                "Nivel de educación "
                                + "(N/B/S/P): ");
                        educacion =
                                Character.toUpperCase(
                                        Lapiz.next().charAt(0));

                        System.out.print(
                                "Situación actual "
                                + "(D/E): ");
                        situacion =
                                Character.toUpperCase(
                                        Lapiz.next().charAt(0));

                        if (edad > 25
                                && educacion == 'N'
                                && situacion == 'D') {

                            desempleadosSinEducacionMayores25++;
                        }


                        if (educacion == 'P') {

                            profesionalesEstado++;

                            if (situacion == 'D') {

                                profesionalesDesempleadosEstado++;
                            }
                        }


                        persona++;

                    } while (persona <= cantidadPersonas);

                    System.out.println(
                            "\nCódigo del municipio: "
                            + codigoMunicipio);

                    System.out.println(
                            "Cantidad de desempleados, "
                            + "sin educación y mayores de 25: "
                            + desempleadosSinEducacionMayores25);


                    municipio++;

                } while (municipio <= cantidadMunicipios);

                ciudad++;

            } while (ciudad <= cantidadCiudades);

            if (profesionalesEstado > 0) {

                porcentajeProfesionalesDesempleados =
                        (profesionalesDesempleadosEstado * 100.0)
                        / profesionalesEstado;

            } else {

                porcentajeProfesionalesDesempleados = 0;
            }


            System.out.printf(
                    "\nEstado %d - Porcentaje de "
                    + "profesionales desempleados: %.2f%%%n",
                    codigoEstado,
                    porcentajeProfesionalesDesempleados);

            if (porcentajeProfesionalesDesempleados
                    > mayorPorcentajeProfesionales) {

                mayorPorcentajeProfesionales =
                        porcentajeProfesionalesDesempleados;

                estadoMayorProfesionales =
                        codigoEstado;
            }


            estado++;

        } while (estado <= CANTIDAD_ESTADOS);

        System.out.println("\n==========================================");
        System.out.println("              RESULTADOS");
        System.out.println("==========================================");

        System.out.printf(
                "Estado con mayor porcentaje de "
                + "profesionales desempleados: %d%n",
                estadoMayorProfesionales);

        System.out.printf(
                "Porcentaje: %.2f%%%n",
                mayorPorcentajeProfesionales);

        System.out.println("==========================================");

        Lapiz.close();
    }
    
}
