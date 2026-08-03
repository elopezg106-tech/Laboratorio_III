/**
 * Ejercicio 05: Mostrar datos con metodo.
 */
public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + " | Edad: " + edad);
    }

    public static void main(String[] args) {
        Persona persona = new Persona("Maria", 22);
        persona.mostrarDatos();
    }
}
