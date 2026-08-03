import java.util.Scanner;

/**
 * Ejercicio 17: Manejar error al acceder a charAt.
 */
public class ErrorCharAt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un texto: ");
        String texto = sc.nextLine();
        System.out.print("Ingrese la posicion del caracter a obtener: ");
        int posicion = sc.nextInt();

        try {
            char caracter = texto.charAt(posicion);
            System.out.println("Caracter en la posicion " + posicion + ": " + caracter);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: la posicion " + posicion + " no existe en el texto ingresado.");
        }
        sc.close();
    }
}
