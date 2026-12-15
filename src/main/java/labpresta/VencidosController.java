
package labpresta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import labpresta.modelo.FilaVencido;
import labpresta.modelo.Prestamo;
import labpresta.modelo.ReporteVencidos;
import labpresta.modelo.Usuario;
import javafx.scene.control.TableCell;

public class VencidosController {
    @FXML private DatePicker dpHoy;
    @FXML private Label lblMensaje;
    @FXML private TableView<FilaVencido> tblVencidos;
    @FXML private TableColumn<FilaVencido, String> colEquipo;
    @FXML private TableColumn<FilaVencido, String> colUsuario;
    @FXML private TableColumn<FilaVencido, String> colTelefono;
    @FXML private TableColumn<FilaVencido, Integer> colDias;

    private final ReporteVencidos reporte = new ReporteVencidos();
    private List<Prestamo> prestamos = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();

    @FXML
    private void initialize() {
        colEquipo.setCellValueFactory(new PropertyValueFactory<>("codigoEquipo"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("nombreUsuario"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colDias.setCellValueFactory(new PropertyValueFactory<>("diasAtraso"));
        colDias.setCellFactory(columna -> new TableCell<FilaVencido, Integer>() {
            @Override
            protected void updateItem(Integer dias, boolean vacio) {
                super.updateItem(dias, vacio);
                if (vacio || dias == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(String.valueOf(dias));
                    setStyle("-fx-text-fill: #C62828; -fx-font-weight: bold;");
                }
            }
        });
        dpHoy.setValue(LocalDate.now()); // por defecto, la fecha de hoy; se puede cambiar
    }

    // PrimaryController entrega los datos al abrir la pantalla.
    public void setDatos(List<Prestamo> prestamos, List<Usuario> usuarios) {
        this.prestamos = prestamos;
        this.usuarios = usuarios;
        actualizar();
    }

    @FXML
    private void actualizar() {
        LocalDate hoy = dpHoy.getValue();
        if (hoy == null) {
            tblVencidos.getItems().clear();
            lblMensaje.setText("Seleccione la fecha de hoy.");
            return;
        }

        List<FilaVencido> vencidos = reporte.obtenerVencidos(prestamos, usuarios, hoy);
        tblVencidos.setItems(FXCollections.observableArrayList(vencidos));

        if (vencidos.isEmpty()) {
            lblMensaje.setText("No hay préstamos vencidos en la fecha seleccionada.");
        } else {
            lblMensaje.setText(vencidos.size() + " préstamo(s) vencido(s).");
        }
    }
}
