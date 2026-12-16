package cl.vet.model;
public class Exotico extends Mascota {
    public Exotico(int id, String nombre, int edad, Dueno dueno) { super(id, nombre, edad, dueno); }
    @Override public String getTipo() { return "Exotico"; }
    @Override public int calcularCostoConsulta() { return 25000; }
}
