import java.util.Scanner;

/**
 * Ejercicio 22: Validar longitud de texto con excepcion.
 */
public class ValidarLongitudTexto {

    static final int LONGITUD_MAXIMA = 20;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un texto (maximo " + LONGITUD_MAXIMA + " caracteres): ");
        String texto = sc.nextLine();

        try {
            if (texto.length() > LONGITUD_MAXIMA) {
                throw new IllegalArgumentException("El texto excede los " + LONGITUD_MAXIMA + " caracteres permitidos.");
            }
            System.out.println("Texto valido, longitud: " + texto.length());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
