/**
 * Ejercicio 12: Encapsular precio.
 */
public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public static void main(String[] args) {
        Producto producto = new Producto("Mouse", 80.0);
        producto.setPrecio(95.0);
        System.out.println("Precio actualizado: Q" + producto.getPrecio());
    }
}
