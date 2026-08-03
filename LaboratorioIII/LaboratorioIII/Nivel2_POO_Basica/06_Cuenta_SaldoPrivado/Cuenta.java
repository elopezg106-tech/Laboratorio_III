/**
 * Ejercicio 06: Crear clase Cuenta con saldo privado.
 */
public class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() { return saldo; }

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(500.0);
        System.out.println("Cuenta creada con saldo: " + cuenta.getSaldo());
    }
}
