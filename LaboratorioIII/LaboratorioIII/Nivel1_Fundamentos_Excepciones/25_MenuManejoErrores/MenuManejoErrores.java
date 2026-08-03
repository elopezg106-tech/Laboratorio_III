import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Ejercicio 25: Crear pequeno menu con manejo de errores.
 */
public class MenuManejoErrores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== MENU ===");
        System.out.println("1. Sumar dos numeros");
        System.out.println("2. Dividir dos numeros");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opcion: ");

        try {
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.print("Numero 1: ");
                    int a = sc.nextInt();
                    System.out.print("Numero 2: ");
                    int b = sc.nextInt();
                    System.out.println("Resultado: " + (a + b));
                    break;
                case 2:
                    System.out.print("Numero 1: ");
                    int c = sc.nextInt();
                    System.out.print("Numero 2: ");
                    int d = sc.nextInt();
                    System.out.println("Resultado: " + (c / d));
                    break;
                case 3:
                    System.out.println("Saliendo del menu...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: debe ingresar valores numericos.");
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero.");
        }
        sc.close();
    }
}
