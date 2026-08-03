import java.util.Scanner;

/**
 * Ejercicio 03: Manejar error al convertir texto a numero.
 */
public class ConvertirTextoANumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un texto para convertir a numero: ");
        String texto = sc.nextLine();

        try {
            double valor = Double.parseDouble(texto);
            System.out.println("Conversion exitosa: " + valor);
        } catch (NumberFormatException e) {
            System.out.println("No se pudo convertir \"" + texto + "\" a numero.");
        }
        sc.close();
    }
}
