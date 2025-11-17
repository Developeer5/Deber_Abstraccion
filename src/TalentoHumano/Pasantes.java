package TalentoHumano;

public class Pasantes extends Persona{
    String carrera;

    public Pasantes(String apellidos, String nombres, double sueldoBasico, String carrera) {
        super(apellidos, nombres, sueldoBasico);
        this.carrera = carrera;
    }

    @Override
    public double getSueldo(){
        return this.sueldoBasico - (this.sueldoBasico*0.1);
    }
}
