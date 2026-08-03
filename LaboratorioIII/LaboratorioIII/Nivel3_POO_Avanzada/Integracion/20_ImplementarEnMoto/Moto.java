/**
 * Ejercicio 20 (Integracion): Implementar interfaz en Moto.
 */
interface Vehiculo {
    void encender();
    void apagar();
}

class Carro implements Vehiculo {
    private String modelo;
    public Carro(String modelo) { this.modelo = modelo; }
    @Override
    public void encender() { System.out.println("El carro " + modelo + " ha encendido."); }
    @Override
    public void apagar() { System.out.println("El carro " + modelo + " se ha apagado."); }
}

public class Moto implements Vehiculo {
    private String modelo;

    public Moto(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void encender() {
        System.out.println("La moto " + modelo + " ha encendido.");
    }

    @Override
    public void apagar() {
        System.out.println("La moto " + modelo + " se ha apagado.");
    }

    public static void main(String[] args) {
        Vehiculo[] vehiculos = { new Carro("Mazda 3"), new Moto("Yamaha FZ") };
        for (Vehiculo v : vehiculos) {
            v.encender();
            v.apagar();
        }
    }
}
