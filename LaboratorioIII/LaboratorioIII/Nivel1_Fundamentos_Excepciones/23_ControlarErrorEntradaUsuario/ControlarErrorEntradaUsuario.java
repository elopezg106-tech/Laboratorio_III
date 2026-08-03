import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Ejercicio 23: Controlar error en entrada de usuario.
 */
public class ControlarErrorEntradaUsuario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su edad (numero entero): ");

        try {
            int edad = sc.nextInt();
            System.out.println("Edad ingresada correctamente: " + edad);
        } catch (InputMismatchException e) {
            System.out.println("Error: debe ingresar un valor numerico entero.");
        }
        sc.close();
    }
}
