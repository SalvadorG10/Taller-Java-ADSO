/* Una persona debe realizar un muestreo con 100 personas para determinar el promedio de peso de 
los niños, jóvenes, adultos y viejos que existen en su zona habitacional.  Para ello, conforme 
encuentra a las personas introduce los datos a su computadora, la cual mediante un programa las 
clasifica y despliega los cuatro promedios que la persona requiere.  Las categorías se trabajan de 
acuerdo a la siguiente tabla: 
Categoria       Edad
Niños           0-12
Jovenes         13-29
Adultos         30-59
Viejos          60 en adelante */

import java.util.Scanner;

public class Ejercicio52 {

    public static void main(String[] args) {

        Scanner Lapiz = new Scanner(System.in);
        
        int Personas = 1;
        int Edad=0;
        double Peso=0;
        double PesoN=0;
        double CN=0;
        double PesoJ=0;
        double CJ=0;
        double PesoA=0;
        double CA=0;
        double PesoV=0;
        double CV=0;
        double PN=0;
        double PJ=0;
        double PA=0;
        double PV=0;

        do{
        
            System.out.println("Digite la edad: ");
            Edad = Lapiz.nextInt();
            System.out.println("Digite el peso: ");
            Peso = Lapiz.nextDouble();

            if (Edad <= 12) { 
                PesoN = PesoN + Peso;
                CN++; 
            }

            if (Edad >= 13 && Edad <= 29) { 
                PesoJ = PesoJ + Peso;
                CJ++; 
            }

            if (Edad >= 30 && Edad <= 59) { 
                PesoA = PesoA + Peso;
                CA++; 
            }

            if (Edad >= 60) { 
                PesoV = PesoV + Peso;
                CV++;
            }

            Personas++;
        
        }

        while(Personas<=100);

        PN = PesoN/CN;
        PJ = PesoJ/CJ;
        PA = PesoA/CA;
        PV = PesoV/CV;

        System.out.println("El promedio de peso para los niños es de: "+PN);
        System.out.println("El promedio de peso para los jovenes es de: "+PJ);
        System.out.println("El promedio de peso para los adultos es de: "+PA);
        System.out.println("El promedio de peso para los viejos es de: "+PV);
    
}
}