/**
 * Ejercicio 07 (Polimorfismo): Sobrescribir metodo sonido().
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

    @Override
    public void sonido() {
        System.out.println(nombre + " dice: Miau miau!");
    }

    public static void main(String[] args) {
        Gato gato = new Gato("Whiskers");
        gato.sonido();
    }
}
