import java.util.ArrayList;
import java.util.List;

/**
 * Ejercicio 25: Crear varios objetos.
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
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Ricardo", 4800.0));
        empleados.add(new Empleado("Valeria", 5300.0));
        empleados.add(new Empleado("Andres", 4100.0));

        for (Empleado e : empleados) {
            e.mostrarDatos();
        }
    }
}
