import java.util.ArrayList;
import java.util.List;

/**
 * Ejercicio 09 (Polimorfismo): Recorrer lista y ejecutar metodos.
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

public class RecorrerAnimales {
    public static void main(String[] args) {
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Firulais"));
        animales.add(new Gato("Whiskers"));
        animales.add(new Animal("Ser vivo"));

        for (Animal a : animales) {
            a.sonido();
        }
    }
}
