import java.util.Scanner;
public class ejercicio3{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Monto de compra: ");
        double monto = entrada.nextDouble();
        entrada.nextLine(); // limpiar
        System.out.print("Tipo de cliente (VIP/otro): ");
        String tipo = entrada.nextLine();

        if (monto > 500 && tipo.equalsIgnoreCase("VIP")) {
            System.out.println("Descuento 20%");
        } else if (monto > 500) {
            System.out.println("Descuento 10%");
        } else {
            System.out.println("Sin descuento");
        }
    }
}