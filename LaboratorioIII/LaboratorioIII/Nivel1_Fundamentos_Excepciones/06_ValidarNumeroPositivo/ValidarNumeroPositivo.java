import java.util.Scanner;

/**
 * Ejercicio 06: Pedir numero y validar que sea positivo (con excepcion).
 */
public class ValidarNumeroPositivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int numero = sc.nextInt();

        try {
            if (numero < 0) {
                throw new IllegalArgumentException("El numero no puede ser negativo.");
            }
            System.out.println("Numero valido: " + numero);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
