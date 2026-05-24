import java.util.Scanner;

public class ejercicio9{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Nota 1: ");
        double n1 = entrada.nextDouble();
        System.out.print("Nota 2: ");
        double n2 = entrada.nextDouble();
        System.out.print("Nota 3: ");
        double n3 = entrada.nextDouble();

        double promedio = (n1 + n2 + n3) / 3;

        if (promedio >= 11) {
            System.out.println("Promedio: " + promedio + " → Aprobado");
        }
        if (promedio > 8 && promedio < 11) {
            System.out.println("Promedio: " + promedio + " → Recuperación");
        }
        if (promedio <= 8) {
            System.out.println("Promedio: " + promedio + " → Desaprobado");
        }
    }
}