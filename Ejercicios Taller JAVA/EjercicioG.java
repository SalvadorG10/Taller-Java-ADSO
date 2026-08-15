public class EjercicioG {

    public static void main(String[] args) {

        double metros;
        double pies;
        double pulgadas;

        System.out.println("**************************************************************************");
        
        pies = 32808399/10000000;
        pulgadas = 3927/100;

        System.out.println("Escriba la cantidad de metros que desea convertir a pies y pulgadas: ");
        metros = Double.parseDouble(System.console().readLine());

        System.out.println(metros + " metros son: " + (metros * pies) + " pies y " + (metros * pulgadas) + " pulgadas.");

        System.out.println("**************************************************************************");
    
    }
    
}
