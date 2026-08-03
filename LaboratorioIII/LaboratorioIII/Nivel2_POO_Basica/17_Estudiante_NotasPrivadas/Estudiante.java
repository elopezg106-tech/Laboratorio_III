/**
 * Ejercicio 17: Agregar notas privadas.
 */
public class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public double[] getNotas() { return notas; }

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Sofia", new double[]{80, 90, 75});
        System.out.println("Notas de " + estudiante.nombre + " registradas correctamente.");
    }
}
