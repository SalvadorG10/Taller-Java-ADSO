public class EjercicioH {

    public static void main (String[] args) {

        double lado1;
        double lado2;
        double lado3;
        double p;
        double area;

        System.out.println("**************************************************************************");

        System.out.println("Digite la medida del lado del triángulo: ");
        lado1 = Double.parseDouble(System.console().readLine());

        System.out.println("Digite la medida del segundo lado del triángulo: ");   
        lado2 = Double.parseDouble(System.console().readLine());

        System.out.println("Digite la medida del tercer lado del triángulo: ");
        lado3 = Double.parseDouble(System.console().readLine());

        p=(lado1+lado2+lado3)/2;

        area=Math.sqrt(p*(p-lado1)*(p-lado2)*(p-lado3));
        System.out.println("El área del triángulo es: " + area);

        System.out.println("**************************************************************************");
        
    }
    
}
