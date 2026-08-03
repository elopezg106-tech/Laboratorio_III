/**
 * Ejercicio 08: Manejar excepcion lanzada dentro de un metodo.
 */
public class ManejarExcepcionEnMetodo {

    static void validarPositivo(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El numero " + numero + " es negativo.");
        }
        System.out.println("El numero " + numero + " es valido.");
    }

    public static void main(String[] args) {
        try {
            validarPositivo(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion manejada en main: " + e.getMessage());
        }
    }
}
