import java.util.ArrayList;
import java.util.List;

/**
 * Ejercicio 17 (Integracion): Calcular areas con polimorfismo.
 */
abstract class Figura {
    protected String nombre;
    public Figura(String nombre) { this.nombre = nombre; }
    public abstract double area();
}

class Cuadrado extends Figura {
    private double lado;
    public Cuadrado(double lado) { super("Cuadrado"); this.lado = lado; }
    @Override
    public double area() { return lado * lado; }
}

class Circulo extends Figura {
    private double radio;
    public Circulo(double radio) { super("Circulo"); this.radio = radio; }
    @Override
    public double area() { return Math.PI * radio * radio; }
}

public class CalcularAreas {
    public static void main(String[] args) {
        List<Figura> figuras = new ArrayList<>();
        figuras.add(new Cuadrado(5));
        figuras.add(new Circulo(2));

        for (Figura f : figuras) {
            System.out.println("Area de " + f.nombre + ": " + f.area());
        }
    }
}
