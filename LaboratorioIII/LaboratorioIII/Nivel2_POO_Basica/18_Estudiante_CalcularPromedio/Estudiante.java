/**
 * Ejercicio 18: Calcular promedio.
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
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("Jose", new double[]{70, 85, 90, 60});
        System.out.println("Promedio de " + estudiante.nombre + ": " + estudiante.calcularPromedio());
    }
}
