/**
 * Ejercicio 04 (Herencia): Sobrescribir metodo.
 */
class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
    public void sonido() {
        System.out.println(nombre + " hace un sonido generico.");
    }
}

public class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void sonido() {
        System.out.println(nombre + " dice: Guau guau!");
    }

    public static void main(String[] args) {
        Perro perro = new Perro("Toby");
        perro.sonido();
    }
}
