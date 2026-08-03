/**
 * Ejercicio 09: Evitar saldo negativo.
 */
public class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.saldo = saldoInicial;
    }

    public void retirar(double monto) {
        if (monto > saldo) {
            throw new IllegalArgumentException("Operacion invalida: el saldo no puede quedar negativo.");
        }
        saldo -= monto;
    }

    public double getSaldo() { return saldo; }

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(100.0);
        try {
            cuenta.retirar(300.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Saldo final: " + cuenta.getSaldo());
    }
}
