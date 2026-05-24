import java.util.Scanner;
public class ejercicio2{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Usuario: ");
        String usu = entrada.nextLine();
        System.out.print("Contraseña: ");
        String con = entrada.nextLine();

        if (usu.equals("admin") && con.equals("1234")) {
            System.out.println("Acceso correcto");
        } else {
            System.out.println("Acceso denegado");
        }
    }
}