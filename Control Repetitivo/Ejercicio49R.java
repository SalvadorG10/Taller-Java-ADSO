import java.util.Random;

public class Ejercicio49R {
    public static void main (String[] args) {

        Random random = new Random();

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
            A = random.nextInt(2);

            System.out.print("¿Respondió correctamente la pregunta 2? (1=Si, 0=No): ");
            B = random.nextInt(2);

            System.out.print("¿Respondió correctamente la pregunta 3? (1=Si, 0=No): ");
            C = random.nextInt(2);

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

    }
    
}
