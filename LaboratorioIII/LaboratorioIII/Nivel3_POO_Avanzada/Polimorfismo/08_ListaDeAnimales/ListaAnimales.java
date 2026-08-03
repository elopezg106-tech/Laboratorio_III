import java.util.ArrayList;
import java.util.List;

/**
 * Ejercicio 08 (Polimorfismo): Crear lista de animales.
 */
class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
    public void sonido() { System.out.println(nombre + " hace un sonido generico."); }
}

class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }
    @Override
    public void sonido() { System.out.println(nombre + " dice: Guau guau!"); }
}

class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }
    @Override
    public void sonido() { System.out.println(nombre + " dice: Miau miau!"); }
}

public class ListaAnimales {
    public static void main(String[] args) {
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Rex"));
        animales.add(new Gato("Michi"));
        System.out.println("Lista de " + animales.size() + " animales creada.");
    }
}
