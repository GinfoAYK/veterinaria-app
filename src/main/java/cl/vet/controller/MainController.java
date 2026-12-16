package cl.vet.controller;

import cl.vet.App;
import cl.vet.dao.*;
import cl.vet.model.Mascota;
import cl.vet.repository.MascotaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.*;
import java.util.function.Function;

public class MainController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<Mascota> tabla;
    @FXML private TableColumn<Mascota, String> colNombre, colTipo, colEdad, colDueno, colCosto;

    // Único punto donde se elige la implementación del DAO
    private final MascotaRepository repo = new MascotaRepository(new MascotaDAOImpl());
    private final ObservableList<Mascota> datos = FXCollections.observableArrayList();

    @FXML private void initialize() {
        columna(colNombre, Mascota::getNombre);
        columna(colTipo, Mascota::getTipo);
        columna(colEdad, m -> String.valueOf(m.getEdad()));
        columna(colDueno, m -> m.getDueno().getNombre());
        columna(colCosto, m -> "$" + m.calcularCostoConsulta());
        FilteredList<Mascota> filtrados = new FilteredList<>(datos);
        txtBuscar.textProperty().addListener((obs, antes, texto) -> filtrados.setPredicate(m ->
                (m.getNombre() + " " + m.getTipo() + " " + m.getDueno().getNombre())
                        .toLowerCase().contains(texto.toLowerCase())));
        tabla.setItems(filtrados);
        recargar();
    }

    private void columna(TableColumn<Mascota, String> col, Function<Mascota, String> valor) {
        col.setCellValueFactory(c -> new SimpleStringProperty(valor.apply(c.getValue())));
    }

    private void recargar() {
        try {
            datos.setAll(repo.listar());
        } catch (DaoException e) {
            e.printStackTrace();
            avisar(e.getMessage() + ":\n" + e.getCause().getMessage());
        }
    }

    @FXML private void nuevo() {
        abrirFormulario(null);
    }

    @FXML private void editar() {
        Mascota m = seleccionada();
        if (m != null) abrirFormulario(m);
    }

    @FXML private void eliminar() {
        Mascota m = seleccionada();
        if (m == null) return;
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar a " + m.getNombre() + "?");
        if (a.showAndWait().filter(b -> b == ButtonType.OK).isEmpty()) return;
        try {
            repo.eliminar(m);
            recargar();
        } catch (DaoException e) {
            avisar(e.getMessage());
        }
    }

    private Mascota seleccionada() {
        Mascota m = tabla.getSelectionModel().getSelectedItem();
        if (m == null) avisar("Selecciona una mascota en la tabla");
        return m;
    }

    private void abrirFormulario(Mascota m) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("form.fxml"));
            Stage ventana = new Stage();
            ventana.setScene(new Scene(loader.load()));
            ventana.initModality(Modality.APPLICATION_MODAL);
            loader.<FormController>getController().cargar(repo, m);
            ventana.showAndWait();
            recargar();
        } catch (java.io.IOException e) {
            avisar("No se pudo abrir el formulario");
        } catch (DaoException e) {
            avisar(e.getMessage());
        }
    }

    private void avisar(String texto) {
        new Alert(Alert.AlertType.WARNING, texto).showAndWait();
    }
}