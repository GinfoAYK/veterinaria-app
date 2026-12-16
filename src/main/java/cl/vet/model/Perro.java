package cl.vet.model;
public class Perro extends Mascota {
    public Perro(int id, String nombre, int edad, Dueno dueno) { super(id, nombre, edad, dueno); }
    @Override public String getTipo() { return "Perro"; }
    @Override public int calcularCostoConsulta() { return getEdad() >= 8 ? 18000 : 15000; }
}
