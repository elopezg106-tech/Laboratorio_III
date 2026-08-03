/**
 * Ejercicio 20: Simular error controlado con throw.
 */
public class SimularErrorControlado {

    static void procesarPedido(int cantidadDisponible, int cantidadSolicitada) {
        if (cantidadSolicitada > cantidadDisponible) {
            throw new RuntimeException("Pedido no puede completarse: stock insuficiente.");
        }
        System.out.println("Pedido procesado correctamente.");
    }

    public static void main(String[] args) {
        try {
            procesarPedido(3, 10);
        } catch (RuntimeException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
}
