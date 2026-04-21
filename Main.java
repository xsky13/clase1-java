package clase1;



public class Main {
    public static void main(String[] args) {
        Auto autoRojo = new Auto(100);

        IVehiculo[] vehiculos = { new Avion(900), new Moto(50), new Auto(200) };

        autoRojo.recorrerDistancia(100);
        autoRojo.bocina();

        System.out.println("");

        for (IVehiculo vehiculo : vehiculos) {
            vehiculo.bocina();
        }
    }
}
