package cl.vet.dao;
import cl.vet.db.Conexion;
import cl.vet.model.*;
import java.sql.*;
import java.util.*;
public class MascotaDAOImpl implements MascotaDAO {
    @Override public List<Mascota> listar() {
        String sql = "SELECT m.id, m.tipo, m.nombre, m.edad, d.id, d.nombre FROM mascota m JOIN dueno d ON d.id = m.dueno_id ORDER BY m.id";
        try (Connection c = Conexion.obtener(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            List<Mascota> lista = new ArrayList<>();
            while (rs.next()) {
                Dueno d = new Dueno(rs.getInt(5), rs.getString(6));
                lista.add(Mascota.crear(rs.getString(2), rs.getInt(1), rs.getString(3), rs.getInt(4), d));
            }
            return lista;
        } catch (SQLException e) { throw new DaoException("No se pudieron listar las mascotas", e); }
    }
    @Override public List<Dueno> listarDuenos() {
        try (Connection c = Conexion.obtener(); PreparedStatement ps = c.prepareStatement("SELECT id, nombre FROM dueno ORDER BY nombre"); ResultSet rs = ps.executeQuery()) {
            List<Dueno> lista = new ArrayList<>();
            while (rs.next()) lista.add(new Dueno(rs.getInt(1), rs.getString(2)));
            return lista;
        } catch (SQLException e) { throw new DaoException("No se pudieron listar los dueños", e); }
    }
    @Override public void insertar(Mascota m) {
        escribir("INSERT INTO mascota (tipo, nombre, edad, dueno_id) VALUES (?, ?, ?, ?)",
                m.getTipo(), m.getNombre(), m.getEdad(), m.getDueno().getId());
    }
    @Override public void actualizar(Mascota m) {
        escribir("UPDATE mascota SET tipo = ?, nombre = ?, edad = ?, dueno_id = ? WHERE id = ?",
                m.getTipo(), m.getNombre(), m.getEdad(), m.getDueno().getId(), m.getId());
    }
    @Override public void eliminar(int id) { escribir("DELETE FROM mascota WHERE id = ?", id); }
    private void escribir(String sql, Object... valores) {
        try (Connection c = Conexion.obtener(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < valores.length; i++) ps.setObject(i + 1, valores[i]);
            if (ps.executeUpdate() == 0) throw new SQLException("Ninguna fila afectada");
        } catch (SQLException e) { throw new DaoException("No se pudo guardar el cambio", e); }
    }
}
