/**
 * Ejercicio 13: Usar throw manualmente.
 */
public class ThrowManual {

    static void verificarStock(int stock) {
        if (stock == 0) {
            throw new RuntimeException("No hay stock disponible.");
        }
        System.out.println("Stock disponible: " + stock);
    }

    public static void main(String[] args) {
        try {
            verificarStock(0);
        } catch (RuntimeException e) {
            System.out.println("Excepcion lanzada manualmente: " + e.getMessage());
        }
    }
}
