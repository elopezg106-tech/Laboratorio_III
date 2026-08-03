import java.util.Scanner;

/**
 * Ejercicio 21: Crear metodo que valide email simple.
 */
public class ValidarEmailSimple {

    static void validarEmail(String email) {
        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("El email '" + email + "' no tiene un formato valido.");
        }
        System.out.println("Email valido: " + email);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un email: ");
        String email = sc.nextLine();
        try {
            validarEmail(email);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
