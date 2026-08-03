/**
 * Ejercicio 19: Mostrar resultado.
 */
public class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (double nota : notas) suma += nota;
        return suma / notas.length;
    }

    public void mostrarResultado() {
        double promedio = calcularPromedio();
        String estado = promedio >= 61 ? "APROBADO" : "REPROBADO";
        System.out.println(nombre + " | Promedio: " + promedio + " | Estado: " + estado);
    }

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Diana", new double[]{55, 60, 65});
        estudiante.mostrarResultado();
    }
}
