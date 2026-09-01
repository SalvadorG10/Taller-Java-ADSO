/*  Una pequeña Librería de la Ciudad desea controlar los datos de los diferentes autores cuyos libros 
están a la venta. Cada autor ha escrito diversos libros, pudiendo estos ser clasificados de acuerdo al 
género: ciencia ficción, romance, acción, terror, novela, autoayuda y académico.  Para cada texto se 
conoce: código, género y número de páginas.  Escriba un programa, que permita calcular y mostrar: 
• Por autor: 
 
Apellido 
 
Total, de páginas escritas o Código del libro con mayor número de páginas y 
cantidad de páginas. 
• En General:  
 Porcentaje de libros de ciencia ficción, respecto al total de libros.  
 
Cantidad de libros de ciencia ficción y romance que hay en existencia. 
 Apellido del autor con mayor cantidad de libros escritos y cantidad de libros 
escritos. */
import java.util.Scanner;

public class Ejercicio79 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidadAutores;
        int autor = 1;

        String apellido;

        int cantidadLibros;
        int libro;

        int codigoLibro;
        int genero;
        int paginas;

        int totalPaginasAutor;
        int mayorPaginas;
        int codigoLibroMayor;
        int cantidadLibrosAutor;

        int totalLibros = 0;
        int librosCienciaFiccion = 0;
        int librosRomance = 0;

        int mayorCantidadLibros = -1;
        String autorMayorCantidad = "";

        double porcentajeCienciaFiccion;

        System.out.print("Ingrese cantidad de autores: ");
        cantidadAutores = entrada.nextInt();

        do {

            System.out.println("\n==================================");
            System.out.println("           AUTOR " + autor);
            System.out.println("==================================");

            entrada.nextLine();

            System.out.print("Ingrese apellido del autor: ");
            apellido = entrada.nextLine();

            System.out.print("Ingrese cantidad de libros: ");
            cantidadLibros = entrada.nextInt();

            totalPaginasAutor = 0;
            mayorPaginas = -1;
            codigoLibroMayor = 0;

            libro = 1;

            do {

                System.out.println("\n----- LIBRO " + libro + " -----");

                System.out.print("Código del libro: ");
                codigoLibro = entrada.nextInt();

                System.out.println("Género:");
                System.out.println("1. Ciencia ficción");
                System.out.println("2. Romance");
                System.out.println("3. Acción");
                System.out.println("4. Terror");
                System.out.println("5. Novela");
                System.out.println("6. Autoayuda");
                System.out.println("7. Académico");

                System.out.print("Seleccione el género: ");
                genero = entrada.nextInt();

                System.out.print("Número de páginas: ");
                paginas = entrada.nextInt();


                totalPaginasAutor =
                        totalPaginasAutor + paginas;

                if (paginas > mayorPaginas) {

                    mayorPaginas = paginas;
                    codigoLibroMayor = codigoLibro;
                }


                switch (genero) {

                    case 1:
                        librosCienciaFiccion++;
                        break;

                    case 2:
                        librosRomance++;
                        break;

                    case 3:
                        // Acción
                        break;

                    case 4:
                        // Terror
                        break;

                    case 5:
                        // Novela
                        break;

                    case 6:
                        // Autoayuda
                        break;

                    case 7:
                        // Académico
                        break;

                    default:
                        System.out.println(
                                "Género inválido.");
                }


                totalLibros++;

                libro++;

            } while (libro <= cantidadLibros);


            System.out.println("\n----------------------------------");
            System.out.println("       INFORMACIÓN DEL AUTOR");
            System.out.println("----------------------------------");

            System.out.println("Apellido: " + apellido);

            System.out.println(
                    "Total de páginas escritas: "
                    + totalPaginasAutor);

            System.out.println(
                    "Código del libro con mayor cantidad "
                    + "de páginas: "
                    + codigoLibroMayor);

            System.out.println(
                    "Cantidad de páginas: "
                    + mayorPaginas);

            if (cantidadLibros > mayorCantidadLibros) {

                mayorCantidadLibros = cantidadLibros;

                autorMayorCantidad = apellido;
            }


            autor++;

        } while (autor <= cantidadAutores);

        porcentajeCienciaFiccion =
                (librosCienciaFiccion * 100.0)
                / totalLibros;

        System.out.println("\n\n==========================================");
        System.out.println("          RESULTADOS GENERALES");
        System.out.println("==========================================");

        System.out.println(
                "Total de libros: " + totalLibros);

        System.out.println(
                "Cantidad de libros de ciencia ficción: "
                + librosCienciaFiccion);

        System.out.println(
                "Cantidad de libros de romance: "
                + librosRomance);

        System.out.printf(
                "Porcentaje de libros de ciencia ficción: "
                + "%.2f%%%n",
                porcentajeCienciaFiccion);

        System.out.println(
                "Autor con mayor cantidad de libros: "
                + autorMayorCantidad);

        System.out.println(
                "Cantidad de libros escritos: "
                + mayorCantidadLibros);

        System.out.println("==========================================");

        entrada.close();
    }
    
}
