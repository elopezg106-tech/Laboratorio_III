/**
 * Ejercicio 24: Mostrar datos.
 */
public class Empleado {
    private String nombre;
    private double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public void mostrarDatos() {
        System.out.println("Empleado: " + nombre + " | Salario: Q" + salario);
    }

    public static void main(String[] args) {
        Empleado empleado = new Empleado("Patricia", 5200.0);
        empleado.mostrarDatos();
    }
}
