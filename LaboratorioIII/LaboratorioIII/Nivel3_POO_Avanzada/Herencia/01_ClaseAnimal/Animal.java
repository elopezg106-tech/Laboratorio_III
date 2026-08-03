/**
 * Ejercicio 01 (Herencia): Crear clase Animal.
 */
public class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public static void main(String[] args) {
        Animal animal = new Animal("Animal generico");
        System.out.println("Clase Animal creada: " + animal.nombre);
    }
}
