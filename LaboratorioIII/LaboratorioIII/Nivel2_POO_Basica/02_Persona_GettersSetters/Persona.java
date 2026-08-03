/**
 * Ejercicio 02: Crear getters y setters.
 */
public class Persona {
    private String nombre;
    private int edad;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public static void main(String[] args) {
        Persona persona = new Persona();
        persona.setNombre("Carlos");
        persona.setEdad(25);
        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Edad: " + persona.getEdad());
    }
}
