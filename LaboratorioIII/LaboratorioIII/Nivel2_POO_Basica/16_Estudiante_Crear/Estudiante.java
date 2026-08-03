/**
 * Ejercicio 16: Crear clase Estudiante.
 */
public class Estudiante {
    private String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Pedro");
        System.out.println("Estudiante creado: " + estudiante.nombre);
    }
}
