package cl.vet.dao;
import cl.vet.model.*;
import java.util.List;
public interface MascotaDAO {
    List<Mascota> listar();
    List<Dueno> listarDuenos();
    void insertar(Mascota m);
    void actualizar(Mascota m);
    void eliminar(int id);
}
