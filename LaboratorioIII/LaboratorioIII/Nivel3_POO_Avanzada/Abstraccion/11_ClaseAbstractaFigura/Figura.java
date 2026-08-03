/**
 * Ejercicio 11 (Abstraccion): Crear clase abstracta Figura.
 */
public abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public static void main(String[] args) {
        System.out.println("Clase abstracta Figura creada correctamente (no se puede instanciar directamente).");
    }
}
