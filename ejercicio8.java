import java.util.Scanner;

public class ejercicio8{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Salario: ");
        double salario = entrada.nextDouble();
        System.out.print("Años de trabajo: ");
        int anos = entrada.nextInt();

        if (anos > 5 && salario < 2000) {
            System.out.println("Recibe bono completo");
        }
        if ((anos > 5 && salario >= 2000) || (anos <= 5 && salario < 2000)) {
            System.out.println("Recibe bono menor");
        }
        if (anos <= 5 && salario >= 2000) {
            System.out.println("Sin bono");
        }
    }
}