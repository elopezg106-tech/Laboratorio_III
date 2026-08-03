/**
 * Ejercicio 18: Validar division segura con metodo.
 */
public class DivisionSeguraMetodo {

    static double dividirSeguro(double dividendo, double divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("No se puede dividir entre cero.");
        }
        return dividendo / divisor;
    }

    public static void main(String[] args) {
        try {
            System.out.println("Resultado: " + dividirSeguro(10, 0));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
