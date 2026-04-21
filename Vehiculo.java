package clase1;

public class Vehiculo implements IVehiculo {
    int velocidad;

    public Vehiculo(int velocidad) {
        this.velocidad = velocidad;
    }

    public void recorrerDistancia(int distancia) {
        int tiempo = distancia/velocidad;
        System.out.println(String.format("Se recorrio %d distancia en %d tiempo", distancia, tiempo));
    }

    @Override
    public void bocina() {
        System.out.println("placholder");
    }
}
