/**
 * Ejercicio 15 (Abstraccion): Crear clase Circulo.
 */
abstract class Figura {
    protected String nombre;
    public Figura(String nombre) { this.nombre = nombre; }
    public abstract double area();
}

public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super("Circulo");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }

    public static void main(String[] args) {
        Circulo circulo = new Circulo(4);
        System.out.println("Area del " + circulo.nombre + ": " + circulo.area());
    }
}
