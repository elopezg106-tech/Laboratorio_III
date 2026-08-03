/**
 * Ejercicio 23: Validar salario positivo.
 */
public class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        setSalario(salario);
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) {
        if (salario < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo.");
        }
        this.salario = salario;
    }

    public static void main(String[] args) {
        try {
            Empleado empleado = new Empleado("Oscar", -3000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        Empleado valido = new Empleado("Oscar", 6000.0);
        System.out.println("Empleado creado con salario: Q" + valido.getSalario());
    }
}
