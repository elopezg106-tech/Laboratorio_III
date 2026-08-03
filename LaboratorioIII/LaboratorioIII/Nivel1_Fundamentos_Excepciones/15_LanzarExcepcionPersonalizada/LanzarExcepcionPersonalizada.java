/**
 * Ejercicio 15: Lanzar excepcion personalizada.
 */
class FondosInsuficientesException extends Exception {
    public FondosInsuficientesException(String mensaje) {
        super(mensaje);
    }
}

public class LanzarExcepcionPersonalizada {

    static void retirar(double saldo, double monto) throws FondosInsuficientesException {
        if (monto > saldo) {
            throw new FondosInsuficientesException("Fondos insuficientes: saldo=" + saldo + ", solicitado=" + monto);
        }
        System.out.println("Retiro exitoso de: " + monto);
    }

    public static void main(String[] args) {
        try {
            retirar(100.0, 150.0);
        } catch (FondosInsuficientesException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
