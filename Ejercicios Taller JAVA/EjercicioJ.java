public class EjercicioJ {

    public static void main (String[] args) {

        double ChelinA;
        double Pesetas;
        double DracmasG;
        double FrancosF;
        double Dolares;
        double LirasI;
        double pesetas2;

        System.out.println("**************************************************************************");

        System.out.println("Ingrese la cantidad de chelines a convertir a pesetas: ");
        ChelinA = Double.parseDouble(System.console().readLine());
        Pesetas = ChelinA * 9568.71;
        System.out.println("La cantidad de pesetas es: " + Pesetas);

        System.out.println("Ingrese la cantidad de dracmas griegos a convertir en francos franceses: ");
        DracmasG = Double.parseDouble(System.console().readLine());
        FrancosF = (DracmasG * 886.07)/20110;
        System.out.println("La cantidad de francos franceses es: " + FrancosF);

        System.out.println("Ingrese la cantidad de pesetas a convertir en liras italianas y dolares: ");
        pesetas2 = Double.parseDouble(System.console().readLine());
        LirasI = pesetas2 * 92.89;
        Dolares = pesetas2 * 122499;
        System.out.println("La cantidad de liras italianas es: " + LirasI);
        System.out.println("La cantidad de dolares es: " + Dolares);

        System.out.println("**************************************************************************");
    }
    
}
