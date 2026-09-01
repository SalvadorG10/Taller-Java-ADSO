/* Escriba un algoritmo para producir una tabla de conversión de temperatura para convertir valores 
en grados Fahrenheit a su equivalente en grados Celsius, grados Kelvin y grados Rankine. 
Las ecuaciones de conversión son:  
C = 5(F-32) / 9 
R = F + 459.67 
K = C + 273.15 
Donde F = temperatura en grados Fahrenheit 
    C = temperatura en grados Celsius 
    R = temperatura en grados Rankine 
    K = temperatura en grados Kelvin 
Haga que el programa imprima encabezados para cada columna en la tabla.  
Datos muestra:  
de 28 a 54 ºF en intervalos de 1 ºF  
de 450 a 950 ºF en intervalos de 50 ºF 
de –50 a 250 ºF en intervalos de 10 ºF  */


public class Ejercicio48 {

    public static void main(String[] args) {
        
        double F,C,R,K;

        System.out.println("TABLA 1");
        System.out.println("Fahrenheit\tCelsius\t\tKelvin\t\tRankine");

        F = 28;

        do {
            C = 5*(F-32) / 9; 
            R = F + 459.67; 
            K = C + 273.15;
            System.out.println(F + "\t\t" + C + "\t\t" + K + "\t\t" + R);

            F++;
        } while (F <= 54);

        System.out.println("TABLA 2");
        System.out.println("Fahrenheit\tCelsius\t\tKelvin\t\tRankine");

        F = 450;

        do {
            C = 5*(F-32) / 9; 
            R = F + 459.67; 
            K = C + 273.15;
            System.out.println(F + "\t\t" + C + "\t\t" + K + "\t\t" + R);

            F+=50;
        } while (F <= 950);

        System.out.println("TABLA 3");
        System.out.println("Fahrenheit\tCelsius\t\tKelvin\t\tRankine");

        F = -50;

        do {
            C = 5*(F-32) / 9; 
            R = F + 459.67; 
            K = C + 273.15;
            System.out.println(F + "\t\t" + C + "\t\t" + K + "\t\t" + R);

            F+=10;
        } while (F <= 250);
    }
    
}