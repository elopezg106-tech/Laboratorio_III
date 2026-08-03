/**
 * Ejercicio 05 (Herencia): Crear objeto y probar.
 */
class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
    public void sonido() {
        System.out.println(nombre + " hace un sonido generico.");
    }
}

class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }
    @Override
    public void sonido() {
        System.out.println(nombre + " dice: Guau guau!");
    }
}

public class PruebaHerencia {
    public static void main(String[] args) {
        Animal animalGenerico = new Animal("Ser vivo");
        Perro perro = new Perro("Max");

        animalGenerico.sonido();
        perro.sonido();
    }
}
