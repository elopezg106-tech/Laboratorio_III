/**
 * Ejercicio 07: Crear metodo depositar.
 */
public class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Deposito realizado: " + monto + " | Nuevo saldo: " + saldo);
    }

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(100.0);
        cuenta.depositar(50.0);
    }
}
