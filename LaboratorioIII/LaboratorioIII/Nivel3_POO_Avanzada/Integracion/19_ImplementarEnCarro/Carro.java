/**
 * Ejercicio 19 (Integracion): Implementar interfaz en Carro.
 */
interface Vehiculo {
    void encender();
    void apagar();
}

public class Carro implements Vehiculo {
    private String modelo;

    public Carro(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void encender() {
        System.out.println("El carro " + modelo + " ha encendido.");
    }

    @Override
    public void apagar() {
        System.out.println("El carro " + modelo + " se ha apagado.");
    }

    public static void main(String[] args) {
        Carro carro = new Carro("Toyota Corolla");
        carro.encender();
        carro.apagar();
    }
}
