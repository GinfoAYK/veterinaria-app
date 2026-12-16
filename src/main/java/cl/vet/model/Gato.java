package cl.vet.model;
public class Gato extends Mascota {
    public Gato(int id, String nombre, int edad, Dueno dueno) { super(id, nombre, edad, dueno); }
    @Override public String getTipo() { return "Gato"; }
    @Override public int calcularCostoConsulta() { return getEdad() >= 10 ? 17000 : 14000; }
}
