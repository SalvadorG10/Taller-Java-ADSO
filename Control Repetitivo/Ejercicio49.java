/* 100 personas presentaron una prueba constituida por 3 preguntas.  Se requiere desarrollar un 
algoritmo o programa que permita determinar la cantidad de personas que respondieron: 
a. correctamente las tres preguntas. 
b. Correctamente solamente la primera y la segunda pregunta. 
c. Correctamente solamente la primera y la tercera pregunta. 
d. Correctamente solamente la segunda y la tercera pregunta.  
e. Correctamente la primera pregunta por lo menos. 
f. Correctamente la segunda pregunta por lo menos. 
g. Correctamente la tercera pregunta por lo menos. 
h. Además, cuántos no respondieron correctamente ninguna pregunta.  */

import java.util.Scanner;

public class Ejercicio49 {
    public static void main (String[] args) {

        Scanner Lapiz= new Scanner(System.in);

        int Persona=1;
        int A,B,C;

        int Tres = 0;
        int UnoyDos = 0;
        int UnoyTres = 0;
        int DosyTres = 0;

        int Uno = 0;
        int Dos = 0;
        int SoloTres = 0;
        int Ninguna = 0;

        do{
            System.out.println("Persona Número: "+Persona);

            System.out.print("¿Respondió correctamente la pregunta 1? (1=Si, 0=No): ");
            A = Lapiz.nextInt();

            System.out.print("¿Respondió correctamente la pregunta 2? (1=Si, 0=No): ");
            B = Lapiz.nextInt();

            System.out.print("¿Respondió correctamente la pregunta 3? (1=Si, 0=No): ");
            C = Lapiz.nextInt();

            if (A == 1 && B == 1 && C ==1){
                Tres++;
            }

            if (A == 1 && B == 1 && C ==0){
                UnoyDos++;
            }

            if (A == 1 && B == 0 && C ==1){
                UnoyTres++;
            }

            if (A == 0 && B == 1 && C ==1){
                DosyTres++;
            }

            if (A == 1 && B == 0 && C ==0){
                Uno++;
            }

            if (A == 0 && B == 1 && C ==0){
                Dos++;
            }

            if (A == 0 && B == 0 && C ==1){
                SoloTres++;
            }

            if (A == 0 && B == 0 && C ==0){
                Ninguna++;
            }
            
            Persona++;
        } while(Persona<=100);

        System.out.println("\n========== RESULTADOS ==========");
        System.out.println("a. Correctamente las tres preguntas: " + Tres);
        System.out.println("b. Solamente la primera y segunda: " + UnoyDos);
        System.out.println("c. Solamente la primera y tercera: " + UnoyTres);
        System.out.println("d. Solamente la segunda y tercera: " + DosyTres);
        System.out.println("e. Primera pregunta por lo menos: " + Uno);
        System.out.println("f. Segunda pregunta por lo menos: " + Dos);
        System.out.println("g. Tercera pregunta por lo menos: " + SoloTres);
        System.out.println("h. Ninguna pregunta correcta: " + Ninguna);

        Lapiz.close();
    }
    
}
