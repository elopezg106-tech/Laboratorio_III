/**
 * Ejercicio 13 (Abstraccion): Crear clase Cuadrado.
 */
abstract class Figura {
    protected String nombre;
    public Figura(String nombre) { this.nombre = nombre; }
    public abstract double area();
}

public class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        super("Cuadrado");
        this.lado = lado;
    }

    @Override
    public double area() {
        return 0; // se implementa en el siguiente ejercicio
    }

    public static void main(String[] args) {
        Cuadrado cuadrado = new Cuadrado(5);
        System.out.println("Clase Cuadrado creada con lado: " + cuadrado.lado);
    }
}
