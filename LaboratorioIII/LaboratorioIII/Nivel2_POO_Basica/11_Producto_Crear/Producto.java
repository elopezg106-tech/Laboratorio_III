/**
 * Ejercicio 11: Crear clase Producto.
 */
public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public static void main(String[] args) {
        Producto producto = new Producto("Teclado", 150.0);
        System.out.println("Producto creado: " + producto.nombre + " - Q" + producto.precio);
    }
}
