/**
 * Ejercicio 10: Mostrar saldo.
 */
public class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual de la cuenta: Q" + saldo);
    }

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(750.50);
        cuenta.mostrarSaldo();
    }
}
