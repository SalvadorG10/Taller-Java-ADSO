/* Calcular el sueldo neto de los trabajadores de una compañía sabiendo que este depende de los 
siguientes datos: 
• sueldo básico mensual 100000 si es obrero 
• sueldo básico mensual 165500 si es administrativo 
• sueldo básico mensual 250000 si es ejecutivo Las asignaciones y deducciones son: 
• aporte por cada hijo hasta 5 hijos 10% del sueldo básico 
• aporte por asistencia superior al 95% de los 30 días del mes 5% del sueldo básico. 
• Deducción del 10% del sueldo básico para la caja de ahorros. 
• Deducción para el seguro social 2% del sueldo básico 
Por cada empleado debe salir un registro con el nombre y cédula, sueldo básico, aporte a la Caja de 
Ahorros, seguro social y sueldo neto.  */

import java.util.Scanner;

public class Ejercicio65 {
    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);

        String nombre, cedula;
        int tipo, hijos, diasAsistidos;
        double sueldoBasico = 0;
        double aporteHijos;
        double aporteAsistencia;
        double cajaAhorros;
        double seguroSocial;
        double sueldoNeto;

        int Continuar=0;

        do {

            System.out.println("\n===== DATOS DEL TRABAJADOR =====");

            System.out.print("Nombre: ");
            nombre = Lapiz.nextLine();

            System.out.print("Cédula: ");
            cedula = Lapiz.nextLine();

            System.out.println("\nTipo de trabajador:");
            System.out.println("1. Obrero");
            System.out.println("2. Administrativo");
            System.out.println("3. Ejecutivo");
            System.out.print("Seleccione una opción: ");
            tipo = Lapiz.nextInt();

            switch (tipo) {
                case 1:
                    sueldoBasico = 100000;
                    break;

                case 2:
                    sueldoBasico = 165500;
                    break;

                case 3:
                    sueldoBasico = 250000;
                    break;

                default:
                    System.out.println("Tipo de trabajador inválido.");
                    continue;
            }

            System.out.print("Número de hijos: ");
            hijos = Lapiz.nextInt();

            if (hijos > 5) {
                hijos = 5;
            }

            System.out.print("Días asistidos durante el mes: ");
            diasAsistidos = Lapiz.nextInt();

            aporteHijos = hijos * (sueldoBasico * 0.10);

            if (diasAsistidos > 30 * 0.95) {
                aporteAsistencia = sueldoBasico * 0.05;
            } else {
                aporteAsistencia = 0;
            }

            cajaAhorros = sueldoBasico * 0.10;
            seguroSocial = sueldoBasico * 0.02;

            sueldoNeto = sueldoBasico
                       + aporteHijos
                       + aporteAsistencia
                       - cajaAhorros
                       - seguroSocial;

            System.out.println("\n========== REGISTRO ==========");
            System.out.println("Nombre: " + nombre);
            System.out.println("Cédula: " + cedula);
            System.out.println("Sueldo básico: $" + sueldoBasico);
            System.out.println("Aporte por hijos: $" + aporteHijos);
            System.out.println("Aporte por asistencia: $" + aporteAsistencia);
            System.out.println("Caja de Ahorros: $" + cajaAhorros);
            System.out.println("Seguro Social: $" + seguroSocial);
            System.out.println("Sueldo neto: $" + sueldoNeto);
            System.out.println("==============================");

            Lapiz.nextLine();

            System.out.print("\n¿Desea registrar otro trabajador? (Si =1/No =0): ");
            Continuar = Lapiz.nextInt();

        } while (Continuar == 1 );

        Lapiz.close();
    }
}