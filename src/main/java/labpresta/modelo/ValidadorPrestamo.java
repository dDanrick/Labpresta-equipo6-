package labpresta.modelo;

import java.time.LocalDate;
import java.util.List;

public class ValidadorPrestamo {
    
    private static final ControlBloqueo CONTROL_BLOQUEO = new ControlBloqueo();
    
    public static String validarPrestamo(Usuario usuario, Equipo equipo,LocalDate fecha, List<Prestamo> prestamos) {
        if (usuario == null) {
            return "Seleccione el usuario";
        }
        String errorEquipo = validarEquipoDisponible(equipo);
        if (errorEquipo != null) {
            return errorEquipo;
        }
        if (fecha == null) {
            return "Ingrese una fecha valida (dd/MM/yyyy)";
        }
        if (CONTROL_BLOQUEO.estaBloqueado(prestamos, usuario.getCedula(), fecha)) {
            return CONTROL_BLOQUEO.mensajeBloqueo(prestamos, usuario.getCedula(), fecha);
        }
        return null;
    }
    
    public static String validarEquipoDisponible(Equipo equipo) {
        if (equipo == null) {
            return "Seleccione un equipo.";
        }
        if (Equipo.ESTADO_PRESTADO.equalsIgnoreCase(equipo.getEstado())) {
            return "El equipo " + equipo.getCodigo() + " está Prestado. Seleccione otro equipo.";
        }
        if (Equipo.ESTADO_MANTENIMIENTO.equalsIgnoreCase(equipo.getEstado())) {
            return "El equipo " + equipo.getCodigo() + " está En mantenimiento. Seleccione otro equipo.";
        }
        if (!equipo.estaDisponible()) {
            return "El equipo " + equipo.getCodigo() + " no esta disponible.";
        }
        return null;
    }
}