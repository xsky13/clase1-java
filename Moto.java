package clase1;

public class Moto extends Vehiculo{
    public Moto(int velocidad) {
        super(velocidad);
    }

    @Override
    public void bocina() {
        System.out.println("bonk");
    }

}