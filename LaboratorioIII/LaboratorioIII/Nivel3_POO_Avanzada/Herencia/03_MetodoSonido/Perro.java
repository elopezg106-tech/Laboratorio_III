/**
 * Ejercicio 03 (Herencia): Agregar metodo sonido().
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

    public static void main(String[] args) {
        Perro perro = new Perro("Rex");
        perro.sonido();
    }
}
