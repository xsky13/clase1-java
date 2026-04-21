package clase1;

public class Auto extends Vehiculo{
    public Auto(int velocidad) {
        super(velocidad);
    }

    @Override
    public void bocina() {
        System.out.println("Boink boink");
    }

}