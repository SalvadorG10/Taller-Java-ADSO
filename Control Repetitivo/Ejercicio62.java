/* Para cada una de las empresas del País se tienen como datos: actividad, localización y número de 
trabajadores.  La actividad y la localización, se codifican de la siguiente forma: 
 Desarrolle un algoritmo / programa que calcule y muestre: 
i. 
Porcentaje de empresas agrícolas del País. 
ii. 
iii. 
Porcentaje de empresas mineras del sur respecto al total de empresas que realizan 
esa actividad. 
Promedio de trabajadores de las empresas de cada tipo de actividad. iv. 
Localización con mayor número de empresas industriales.  */

public class Ejercicio62 {

    public static void main(String[] args) {

        int actividad;
        int localizacion;
        int trabajadores;
        int continuar;

        int empresas = 0;

        int agricola = 0;
        int industrial = 0;
        int minera = 0;
        int pesquera = 0;
        int otra = 0;

        int minerasSur = 0;

        int trabajadoresAgricola = 0;
        int trabajadoresIndustrial = 0;
        int trabajadoresMinera = 0;
        int trabajadoresPesquera = 0;
        int trabajadoresOtra = 0;

        int industrialNorte = 0;
        int industrialSur = 0;
        int industrialEste = 0;
        int industrialOeste = 0;


        do {

            System.out.println("\n===== DATOS DE LA EMPRESA =====");

            System.out.print("Actividad (1=Agrícola, 2=Industrial, "
                    + "3=Minera, 4=Pesquera, 5=Otra): ");
            actividad = Integer.parseInt(System.console().readLine());

            System.out.print("Localización (1=Norte, 2=Sur, "
                    + "3=Este, 4=Oeste): ");
            localizacion = Integer.parseInt(System.console().readLine());

            System.out.print("Número de trabajadores: ");
            trabajadores = Integer.parseInt(System.console().readLine());

            empresas++;

            if (actividad == 1) {

                agricola++;
                trabajadoresAgricola += trabajadores;

            } else if (actividad == 2) {

                industrial++;
                trabajadoresIndustrial += trabajadores;

                if (localizacion == 1) {
                    industrialNorte++;
                } else if (localizacion == 2) {
                    industrialSur++;
                } else if (localizacion == 3) {
                    industrialEste++;
                } else if (localizacion == 4) {
                    industrialOeste++;
                }

            } else if (actividad == 3) {

                minera++;
                trabajadoresMinera += trabajadores;

                if (localizacion == 2) {
                    minerasSur++;
                }

            } else if (actividad == 4) {

                pesquera++;
                trabajadoresPesquera += trabajadores;

            } else if (actividad == 5) {

                otra++;
                trabajadoresOtra += trabajadores;
            }


            System.out.print("\n¿Desea ingresar otra empresa? "
                    + "(1=Sí, 0=No): ");
            continuar = Integer.parseInt(System.console().readLine());

        } while (continuar == 1);

        double porcentajeAgricola =
                ((double) agricola / empresas) * 100;

        double porcentajeMinerasSur = 0;

        if (minera > 0) {
            porcentajeMinerasSur =
                    ((double) minerasSur / minera) * 100;
        }

        double promedioAgricola = 0;
        double promedioIndustrial = 0;
        double promedioMinera = 0;
        double promedioPesquera = 0;
        double promedioOtra = 0;

        if (agricola > 0) {
            promedioAgricola =
                    (double) trabajadoresAgricola / agricola;
        }

        if (industrial > 0) {
            promedioIndustrial =
                    (double) trabajadoresIndustrial / industrial;
        }

        if (minera > 0) {
            promedioMinera =
                    (double) trabajadoresMinera / minera;
        }

        if (pesquera > 0) {
            promedioPesquera =
                    (double) trabajadoresPesquera / pesquera;
        }

        if (otra > 0) {
            promedioOtra =
                    (double) trabajadoresOtra / otra;
        }

        int mayorIndustrial = industrialNorte;
        String localizacionMayor = "Norte";

        if (industrialSur > mayorIndustrial) {
            mayorIndustrial = industrialSur;
            localizacionMayor = "Sur";
        }

        if (industrialEste > mayorIndustrial) {
            mayorIndustrial = industrialEste;
            localizacionMayor = "Este";
        }

        if (industrialOeste > mayorIndustrial) {
            mayorIndustrial = industrialOeste;
            localizacionMayor = "Oeste";
        }

        System.out.println("\n========== RESULTADOS ==========");

        System.out.println("i. Porcentaje de empresas agrícolas: "
                + porcentajeAgricola + "%");

        System.out.println("ii. Porcentaje de empresas mineras del sur: "
                + porcentajeMinerasSur + "%");

        System.out.println("\niii. Promedio de trabajadores:");

        System.out.println("   Agrícolas: " + promedioAgricola);
        System.out.println("   Industriales: " + promedioIndustrial);
        System.out.println("   Mineras: " + promedioMinera);
        System.out.println("   Pesqueras: " + promedioPesquera);
        System.out.println("   Otras: " + promedioOtra);

        System.out.println("\niv. Localización con mayor número "
                + "de empresas industriales: " + localizacionMayor);

        System.out.println("    Número de empresas industriales: "
                + mayorIndustrial);
    }
    
}
