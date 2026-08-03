/**
 * Ejercicio 12 (Abstraccion): Metodo abstracto area().
 */
public abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double area();

    public static void main(String[] args) {
        System.out.println("Metodo abstracto area() definido en la clase Figura.");
    }
}
