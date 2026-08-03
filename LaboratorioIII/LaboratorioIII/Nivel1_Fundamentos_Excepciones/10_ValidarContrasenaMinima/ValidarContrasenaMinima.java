import java.util.Scanner;

/**
 * Ejercicio 10: Validar contrasena minima (usar excepcion).
 */
public class ValidarContrasenaMinima {

    static final int LONGITUD_MINIMA = 8;

    static void validarContrasena(String contrasena) {
        if (contrasena.length() < LONGITUD_MINIMA) {
            throw new IllegalArgumentException("La contrasena debe tener al menos " + LONGITUD_MINIMA + " caracteres.");
        }
        System.out.println("Contrasena valida.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una contrasena: ");
        String contrasena = sc.nextLine();
        try {
            validarContrasena(contrasena);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
