/**
 * Ejercicio 08: Crear metodo retirar con validacion.
 */
public class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void retirar(double monto) {
        if (monto > saldo) {
            throw new IllegalArgumentException("Fondos insuficientes.");
        }
        saldo -= monto;
        System.out.println("Retiro exitoso: " + monto + " | Saldo actual: " + saldo);
    }

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(200.0);
        try {
            cuenta.retirar(500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        cuenta.retirar(100.0);
    }
}
