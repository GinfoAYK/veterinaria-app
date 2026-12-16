package cl.vet.repository;
import cl.vet.dao.MascotaDAO;
import cl.vet.model.*;
import java.util.List;
public class MascotaRepository {
    private final MascotaDAO dao;
    public MascotaRepository(MascotaDAO dao) { this.dao = dao; }
    public List<Mascota> listar() { return dao.listar(); }
    public List<Dueno> listarDuenos() { return dao.listarDuenos(); }
    public void guardar(Mascota m) { if (m.getId() == 0) dao.insertar(m); else dao.actualizar(m); }
    public void eliminar(Mascota m) { dao.eliminar(m.getId()); }
}
