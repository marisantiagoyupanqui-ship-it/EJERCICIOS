import java.util.Scanner;

public class ejercicio10{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int num = entrada.nextInt();

        if (num % 3 == 0 && num % 5 == 0) {
            System.out.println("FizzBuzz");
        }
        if (num % 3 == 0 && num % 5 != 0) {
            System.out.println("Fizz");
        }
        if (num % 5 == 0 && num % 3 != 0) {
            System.out.println("Buzz");
        }
    }
}