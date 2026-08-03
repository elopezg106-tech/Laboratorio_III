/**
 * Ejercicio 20: Validar notas entre 0 y 100.
 */
public class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        for (double nota : notas) {
            if (nota < 0 || nota > 100) {
                throw new IllegalArgumentException("La nota " + nota + " esta fuera del rango 0-100.");
            }
        }
        this.notas = notas;
    }

    public static void main(String[] args) {
        try {
            Estudiante estudiante = new Estudiante("Mario", new double[]{80, 120, 60});
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        Estudiante valido = new Estudiante("Karla", new double[]{80, 90, 70});
        System.out.println("Estudiante " + valido.nombre + " creado con notas validas.");
    }
}
