/**
 * Ejercicio 02 (Herencia): Crear clase Perro que herede de Animal.
 */
class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
}

public class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }

    public static void main(String[] args) {
        Perro perro = new Perro("Firulais");
        System.out.println("Perro creado (hereda de Animal): " + perro.nombre);
    }
}
