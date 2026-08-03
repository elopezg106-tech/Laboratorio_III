/**
 * Ejercicio 05: Usar finally para mostrar mensaje final.
 */
public class UsarFinally {
    public static void main(String[] args) {
        try {
            int resultado = 10 / 0;
            System.out.println(resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error capturado: " + e.getMessage());
        } finally {
            System.out.println("Este mensaje se muestra siempre, haya o no error.");
        }
    }
}
