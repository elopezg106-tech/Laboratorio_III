import java.util.Scanner;

/**
 * Ejercicio 01: Capturar excepcion al dividir entre cero.
 */
public class DivisionEntreCero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el dividendo: ");
        int dividendo = sc.nextInt();
        System.out.print("Ingrese el divisor: ");
        int divisor = sc.nextInt();

        try {
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero -> " + e.getMessage());
        }
        sc.close();
    }
}
