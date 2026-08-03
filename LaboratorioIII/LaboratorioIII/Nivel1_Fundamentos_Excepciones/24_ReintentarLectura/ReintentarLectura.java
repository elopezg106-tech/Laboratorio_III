import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Ejercicio 24: Reintentar lectura si ocurre error.
 */
public class ReintentarLectura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        boolean entradaValida = false;
        int intentos = 0;
        final int MAX_INTENTOS = 3;

        while (!entradaValida && intentos < MAX_INTENTOS) {
            try {
                System.out.print("Ingrese un numero entero (intento " + (intentos + 1) + "/" + MAX_INTENTOS + "): ");
                numero = sc.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, intente de nuevo.");
                sc.nextLine();
                intentos++;
            }
        }

        if (entradaValida) {
            System.out.println("Numero ingresado correctamente: " + numero);
        } else {
            System.out.println("Se alcanzo el maximo de intentos.");
        }
        sc.close();
    }
}
