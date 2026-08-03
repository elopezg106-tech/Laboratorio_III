/**
 * Ejercicio 04: Mostrar mensaje personalizado en excepcion.
 */
public class MensajePersonalizado {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        try {
            System.out.println(numeros[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ocurrio un error personalizado: intentaste acceder a una posicion que no existe en el arreglo.");
        }
    }
}
