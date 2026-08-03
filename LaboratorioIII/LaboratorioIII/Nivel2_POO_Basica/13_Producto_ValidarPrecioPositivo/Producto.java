/**
 * Ejercicio 13: Validar precio positivo.
 */
public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        setPrecio(precio);
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    public static void main(String[] args) {
        try {
            Producto producto = new Producto("Monitor", -100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        Producto valido = new Producto("Monitor", 900.0);
        System.out.println("Producto valido creado con precio: Q" + valido.getPrecio());
    }
}
