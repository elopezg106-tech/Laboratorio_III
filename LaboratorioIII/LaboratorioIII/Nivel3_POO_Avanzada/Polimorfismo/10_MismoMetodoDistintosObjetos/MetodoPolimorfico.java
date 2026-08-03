/**
 * Ejercicio 10 (Polimorfismo): Ejecutar un mismo metodo en distintos objetos.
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

public class MetodoPolimorfico {
    static void ejecutarSonido(Animal animal) {
        animal.sonido();
    }

    public static void main(String[] args) {
        ejecutarSonido(new Perro("Toby"));
        ejecutarSonido(new Gato("Michi"));
        ejecutarSonido(new Animal("Generico"));
    }
}
