/**
 * Ejercicio 21: Crear clase Empleado.
 */
public class Empleado {
    private String nombre;
    private String puesto;

    public Empleado(String nombre, String puesto) {
        this.nombre = nombre;
        this.puesto = puesto;
    }

    public static void main(String[] args) {
        Empleado empleado = new Empleado("Fernando", "Analista");
        System.out.println("Empleado creado: " + empleado.nombre + " - " + empleado.puesto);
    }
}
