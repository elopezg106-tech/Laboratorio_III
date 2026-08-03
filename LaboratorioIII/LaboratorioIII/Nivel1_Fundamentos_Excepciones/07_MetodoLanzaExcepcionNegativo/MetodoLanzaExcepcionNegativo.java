/**
 * Ejercicio 07: Crear metodo que lance excepcion si el numero es negativo.
 */
public class MetodoLanzaExcepcionNegativo {

    static void validarPositivo(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El numero " + numero + " es negativo.");
        }
        System.out.println("El numero " + numero + " es valido.");
    }

    public static void main(String[] args) {
        validarPositivo(-5);
    }
}
