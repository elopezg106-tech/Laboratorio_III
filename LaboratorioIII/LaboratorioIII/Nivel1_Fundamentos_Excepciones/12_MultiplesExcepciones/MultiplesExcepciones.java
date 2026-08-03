import java.util.Scanner;

/**
 * Ejercicio 12: Manejar multiples excepciones (catch multiples).
 */
public class MultiplesExcepciones {
    public static void main(String[] args) {
        int[] numeros = {5, 10, 0};
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una posicion del arreglo: ");

        try {
            int posicion = Integer.parseInt(sc.nextLine());
            int resultado = 100 / numeros[posicion];
            System.out.println("Resultado: " + resultado);
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un numero entero valido.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: la posicion ingresada no existe en el arreglo.");
        } catch (ArithmeticException e) {
            System.out.println("Error: division entre cero detectada.");
        }
        sc.close();
    }
}
