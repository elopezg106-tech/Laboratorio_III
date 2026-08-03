/**
 * Ejercicio 14: Crear excepcion personalizada simple.
 */
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

public class ExcepcionPersonalizadaSimple {
    public static void main(String[] args) {
        System.out.println("Clase de excepcion personalizada 'SaldoInsuficienteException' creada correctamente.");
    }
}
