import java.util.Scanner;
public class ejercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int num = entrada.nextInt();

        // Positivo, negativo o cero
        if (num > 0) {
            System.out.println("Es positivo");
        }
        if (num < 0) {
            System.out.println("Es negativo");
        }
        if (num == 0) {
            System.out.println("Es cero");
        }

        // Par o impar
        if (num != 0) {
            if (num % 2 == 0) {
                System.out.println("Es par");
            } else {
                System.out.println("Es impar");
            }
        }
    }
}