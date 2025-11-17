package TalentoHumano;

public abstract class Persona {
    String apellidos;
    String nombres;
    double sueldoBasico;

    public Persona(String apellidos, String nombres, double sueldoBasico) {
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.sueldoBasico = sueldoBasico;
    }

    public abstract double getSueldo();

    public void imprime(){
        System.out.printf("\nApellidos: %s", apellidos);
        System.out.printf("\nNombres: %s", this.nombres);
        System.out.printf("\nSueldo básico: %.2f", this.sueldoBasico);

    }
}
