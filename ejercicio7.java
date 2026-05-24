import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa contraseña numérica: ");
        int clave = entrada.nextInt();

        if (clave > 1000 && clave < 9999) {
            System.out.println("Contraseña válida");
        }
        if (!(clave > 1000 && clave < 9999)) {
            System.out.println("Contraseña inválida");
        }
    }
}