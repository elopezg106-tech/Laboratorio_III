import java.util.Scanner;

/**
 * Ejercicio 02: Validar entrada numerica con try-catch.
 */
public class ValidarEntradaNumerica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un numero entero: ");
        String entrada = sc.nextLine();

        try {
            int numero = Integer.parseInt(entrada);
            System.out.println("Numero valido ingresado: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Entrada invalida, no es un numero entero: " + entrada);
        }
        sc.close();
    }
}
