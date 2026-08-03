/**
 * Ejercicio 22: Encapsular salario.
 */
public class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public static void main(String[] args) {
        Empleado empleado = new Empleado("Gabriela", 4500.0);
        empleado.setSalario(5000.0);
        System.out.println("Salario actualizado: Q" + empleado.getSalario());
    }
}
