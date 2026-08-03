import java.util.Scanner;

/**
 * Ejercicio 11: Leer arreglo y capturar indice fuera de rango.
 */
public class IndiceFueraDeRango {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30, 40, 50};
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la posicion a consultar: ");
        int posicion = sc.nextInt();

        try {
            System.out.println("Valor en la posicion " + posicion + ": " + numeros[posicion]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: la posicion " + posicion + " esta fuera de rango (0-" + (numeros.length - 1) + ").");
        }
        sc.close();
    }
}
