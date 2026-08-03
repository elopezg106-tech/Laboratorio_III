import java.util.Scanner;

/**
 * Ejercicio 19: Validar numero mayor a 100.
 */
public class ValidarNumeroMayor100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int numero = sc.nextInt();

        try {
            if (numero <= 100) {
                throw new IllegalArgumentException("El numero debe ser mayor a 100.");
            }
            System.out.println("Numero valido: " + numero);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
