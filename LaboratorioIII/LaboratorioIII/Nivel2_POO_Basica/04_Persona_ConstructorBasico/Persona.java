/**
 * Ejercicio 04: Crear constructor basico.
 */
public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    public static void main(String[] args) {
        Persona persona = new Persona("Luis", 28);
        System.out.println("Persona creada: " + persona.getNombre() + ", " + persona.getEdad() + " anios.");
    }
}
