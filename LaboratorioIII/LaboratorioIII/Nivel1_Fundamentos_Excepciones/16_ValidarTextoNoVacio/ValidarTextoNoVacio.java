import java.util.Scanner;

/**
 * Ejercicio 16: Validar que texto no este vacio.
 */
public class ValidarTextoNoVacio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un texto: ");
        String texto = sc.nextLine();

        try {
            if (texto.trim().isEmpty()) {
                throw new IllegalArgumentException("El texto no puede estar vacio.");
            }
            System.out.println("Texto valido: " + texto);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
