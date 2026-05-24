import java.util.Scanner;
public class ejercicio4{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Lado 1: ");
        double l1 = entrada.nextDouble();
        System.out.print("Lado 2: ");
        double l2 = entrada.nextDouble();
        System.out.print("Lado 3: ");
        double l3 = entrada.nextDouble();

        // Verificar si es triángulo
        if (l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1) {
            System.out.println("Sí forman triángulo");
            if (l1 == l2 && l2 == l3) {
                System.out.println("Es equilátero");
            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                System.out.println("Es isósceles");
            } else {
                System.out.println("Es escaleno");
            }
        } else {
            System.out.println("No forman triángulo");
        }
    }
}