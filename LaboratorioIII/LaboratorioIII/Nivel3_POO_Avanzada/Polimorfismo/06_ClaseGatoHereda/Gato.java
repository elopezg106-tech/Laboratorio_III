/**
 * Ejercicio 06 (Polimorfismo): Crear clase Gato que herede de Animal.
 */
class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
    public void sonido() {
        System.out.println(nombre + " hace un sonido generico.");
    }
}

public class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }

    public static void main(String[] args) {
        Gato gato = new Gato("Michi");
        System.out.println("Gato creado (hereda de Animal): " + gato.nombre);
    }
}
