/**
 * Ejercicio 03: Validar edad en setter.
 */
public class Persona {
    private String nombre;
    private int edad;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public static void main(String[] args) {
        Persona persona = new Persona();
        persona.setNombre("Ana");
        try {
            persona.setEdad(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        persona.setEdad(30);
        System.out.println(persona.getNombre() + " tiene " + persona.getEdad() + " anios.");
    }
}
