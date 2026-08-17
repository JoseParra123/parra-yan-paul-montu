import java.util.Scanner;

public class programa {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== CALCULADORA =====");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");

        System.out.print("Elige una operación: ");
        int opcion = scanner.nextInt();

        System.out.print("Ingresa el primer número: ");
        double numero1 = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double numero2 = scanner.nextDouble();

        scanner.close();
    }
}


