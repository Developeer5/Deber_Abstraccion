package TalentoHumano;

public class Docente extends Persona{

    String titulo;
    int aniosServicio;

    public Docente(String apellidos, String nombres, double sueldoBasico, int aniosServicio, String titulo) {
        super(apellidos, nombres, sueldoBasico);
        this.aniosServicio = aniosServicio;
        this.titulo = titulo;
    }

    @Override
    public double getSueldo(){
        return this.sueldoBasico + (this.aniosServicio*50);

    }
}
