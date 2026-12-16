package cl.vet.controller;
import cl.vet.dao.DaoException;
import cl.vet.model.*;
import cl.vet.repository.MascotaRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
public class FormController {
    @FXML private TextField txtNombre, txtEdad;
    @FXML private ComboBox<String> cbTipo;
    @FXML private ComboBox<Dueno> cbDueno;
    @FXML private Label lblError;
    private MascotaRepository repo;
    private int id;
    public void cargar(MascotaRepository repo, Mascota m) {
        this.repo = repo;
        cbTipo.getItems().setAll("Perro", "Gato", "Exotico");
        cbDueno.getItems().setAll(repo.listarDuenos());
        if (m == null) return;
        id = m.getId();
        txtNombre.setText(m.getNombre());
        txtEdad.setText(String.valueOf(m.getEdad()));
        cbTipo.setValue(m.getTipo());
        cbDueno.getItems().stream().filter(d -> d.getId() == m.getDueno().getId()).findFirst().ifPresent(cbDueno::setValue);
    }
    @FXML private void guardar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty() || nombre.length() > 50) { lblError.setText("Nombre: entre 1 y 50 caracteres"); return; }
        if (cbTipo.getValue() == null || cbDueno.getValue() == null) { lblError.setText("Elige tipo y dueño"); return; }
        try {
            int edad = Integer.parseInt(txtEdad.getText().trim());
            if (edad < 0 || edad > 100) { lblError.setText("Edad: entre 0 y 100"); return; }
            repo.guardar(Mascota.crear(cbTipo.getValue(), id, nombre, edad, cbDueno.getValue()));
            txtNombre.getScene().getWindow().hide();
        } catch (NumberFormatException e) { lblError.setText("La edad debe ser un número entero"); }
        catch (DaoException e) { lblError.setText(e.getMessage()); }
    }
}
