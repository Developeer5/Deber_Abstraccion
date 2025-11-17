import Operaciones.Matematica;
import TalentoHumano.Docente;
import TalentoHumano.Pasantes;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Ejemplo de Abstracción"));

    Docente homero = new Docente("Valastegui","Homero",1500,10,"ING.Sistemas");
    System.out.println("Rol del Docente");
    homero.imprime();
    System.out.printf("\nEl a recibir es %.2f", homero.getSueldo());

    Pasantes ana = new Pasantes("Andrade", "Ana",500, "TI");
    System.out.println();
    ana.imprime();
    System.out.printf("\nEl a recibir es %.2f", ana.getSueldo());

    System.out.println();
    System.out.println("Operaciones fundamentales");
    Matematica operacion = new Matematica(22,12.22);
    operacion.Resultados();

    //Calcular las operaciones con los valores 34 y 14.12
    //Conservando el mismo objeto

    operacion.setNum1(34);
    operacion.setNum2(14.12);
    System.out.println();
    operacion.Resultados();

}
