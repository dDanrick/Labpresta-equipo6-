package labpresta;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.util.StringConverter;
import labpresta.datos.PrestamoCSV;
import labpresta.modelo.ArchivoEquipos;
import labpresta.modelo.Equipo;
import labpresta.modelo.Prestamo;
import labpresta.modelo.Usuario;
import labpresta.modelo.ValidadorPrestamo;

public class PrestamoFormularioController {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML private ComboBox<Usuario> cmbUsuario;
    @FXML private ComboBox<Equipo> cmbEquipo;
    @FXML private DatePicker dpFecha;
    @FXML private Label lblMensaje;

    private List<Usuario> usuarios = new ArrayList<>();
    private List<Equipo> equipos = new ArrayList<>();

    public void setDatos(List<Usuario> usuarios, List<Equipo> equipos) {
        this.usuarios = usuarios;
        this.equipos = equipos;
        refrescarListas();
    }

    @FXML
    private void initialize() {

        dpFecha.setValue(LocalDate.now());
        dpFecha.setConverter(new StringConverter<LocalDate>() {
            @Override
            public String toString(LocalDate fecha) {
                return fecha == null ? "" : FORMATO.format(fecha);
            }

            @Override
            public LocalDate fromString(String texto) {
                try {
                    return (texto == null || texto.isBlank()) ? null : LocalDate.parse(texto.trim(), FORMATO);
                } catch (Exception e) {
                    return null;
                }
            }
        });
    }


    private void refrescarListas() {
        cmbUsuario.getItems().setAll(usuarios);
        cmbEquipo.getItems().setAll(equipos);
    }


    @FXML
    private void guardar() {
        Usuario usuario = cmbUsuario.getValue();
        Equipo equipo = cmbEquipo.getValue();
        LocalDate fecha = dpFecha.getConverter().fromString(dpFecha.getEditor().getText());

        // Avisos de datos que faltan: color normal
        if (usuario == null) {
            mostrarAviso("Seleccione el usuario.");
            return;
        }
        if (equipo == null) {
            mostrarAviso("Seleccione un equipo.");
            return;
        }
        if (fecha == null) {
            mostrarAviso("Ingrese una fecha válida (dd/MM/yyyy).");
            return;
        }

        PrestamoCSV archivo = new PrestamoCSV();
        List<Prestamo> prestamos = archivo.cargar();

        // Rechazos por reglas del negocio (equipo no disponible o usuario bloqueado): en rojo
        String error = ValidadorPrestamo.validarPrestamo(usuario, equipo, fecha, prestamos);
        if (error != null) {
            mostrarError(error + " El préstamo no se registró.");
            return;
        }

        LocalDate limite = usuario.esDocente() ? fecha.plusDays(3) : fecha.plusDays(1);
        prestamos.add(new Prestamo(equipo.getCodigo(), usuario.getCedula(), fecha, limite));

        if (!archivo.guardar(prestamos)) {
            mostrarError("No se pudo guardar prestamos.csv. El préstamo no se registró.");
            return;
        }

        equipo.marcarPrestado();
        try {
            ArchivoEquipos.guardar(equipos);
        } catch (IOException e) {
            mostrarAviso("Préstamo guardado, pero no se pudo actualizar equipos.csv.");
            return;
        }

        refrescarListas();
        cmbUsuario.setValue(null);
        cmbEquipo.setValue(null);

        mostrarAviso("Préstamo registrado. Fecha límite: " + FORMATO.format(limite));
    }

    // HU-C3 · Mensaje en rojo cuando el préstamo no se registra
    private void mostrarError(String texto) {
        lblMensaje.setStyle("-fx-text-fill: #c62828; -fx-font-weight: bold;");
        lblMensaje.setText(texto);
    }

    // Mensaje en color normal
    private void mostrarAviso(String texto) {
        lblMensaje.setStyle("");
        lblMensaje.setText(texto);
    }
}