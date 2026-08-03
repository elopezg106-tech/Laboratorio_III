/**
 * Ejercicio 14 (Abstraccion): Implementar metodo area().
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
        return lado * lado;
    }

    public static void main(String[] args) {
        Cuadrado cuadrado = new Cuadrado(6);
        System.out.println("Area del " + cuadrado.nombre + ": " + cuadrado.area());
    }
}
