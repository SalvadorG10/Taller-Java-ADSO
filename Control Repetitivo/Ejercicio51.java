/* Calcular el término doceavo y la suma de los doce primeros términos de la sucesión: 6, 11, 16, 21.  
Respuesta: a12=61, suma=402.  */

public class Ejercicio51 {

    public static void main(String[] args) {
        
    int T=6;
    int S=0;
    int C=1;

    do{
        S=T+S;
        T+=5;
        C++;
     } 
     
     while(C<=12);

     T-=5;

     System.out.println("Doceavo termino: "+T);
     System.out.println("Suma: "+S);

    }
}
