package cl.vet.model;
public abstract class Mascota {
    private final int id;
    private final String nombre;
    private final int edad;
    private final Dueno dueno;
    protected Mascota(int id, String nombre, int edad, Dueno dueno) {
        this.id = id; this.nombre = nombre; this.edad = edad; this.dueno = dueno;
    }
    public abstract String getTipo();
    public abstract int calcularCostoConsulta();
    /** Sobrecarga: la urgencia tiene 50% de recargo. */
    public int calcularCostoConsulta(boolean urgencia) {
        int base = calcularCostoConsulta();
        return urgencia ? base + base / 2 : base;
    }
    public static Mascota crear(String tipo, int id, String nombre, int edad, Dueno dueno) {
        switch (tipo) {
            case "Perro": return new Perro(id, nombre, edad, dueno);
            case "Gato": return new Gato(id, nombre, edad, dueno);
            case "Exotico": return new Exotico(id, nombre, edad, dueno);
            default: throw new IllegalArgumentException("Tipo desconocido: " + tipo);
        }
    }
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public Dueno getDueno() { return dueno; }
}
