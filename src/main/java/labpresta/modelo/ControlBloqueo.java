package labpresta.modelo;

import java.time.LocalDate;
import java.util.List;

public class ControlBloqueo {

    private static final int TARDIAS_PARA_BLOQUEAR = 2;
    private static final int DIAS_DE_BLOQUEO = 7;

    public int contarDevolucionesTardias(List<Prestamo> prestamos, String cedula) {
        int tardias = 0;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getCedulaUsuario().equals(cedula)
                    && esDevolucionTardia(prestamo)) {
                tardias++;
            }
        }
        return tardias;
    }

    private boolean esDevolucionTardia(Prestamo prestamo) {
        LocalDate devolucion = prestamo.getFechaDevolucion();
        return devolucion != null && devolucion.isAfter(prestamo.getFechaLimite());
    }

    public boolean estaBloqueado(List<Prestamo> prestamos, String cedula, LocalDate fecha) {
        return contarDevolucionesTardias(prestamos, cedula) >= TARDIAS_PARA_BLOQUEAR
                && fecha.isBefore(fechaDesbloqueo(prestamos, cedula));
    }

    public LocalDate fechaDesbloqueo(List<Prestamo> prestamos, String cedula) {
        LocalDate ultimaTardia = null;
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getCedulaUsuario().equals(cedula) && esDevolucionTardia(prestamo)) {
                LocalDate devolucion = prestamo.getFechaDevolucion();
                if (ultimaTardia == null || devolucion.isAfter(ultimaTardia)) {
                    ultimaTardia = devolucion;
                }
            }
        }
        return ultimaTardia.plusDays(DIAS_DE_BLOQUEO);
    }

    // Método vacío para que el proyecto compile.
    // La lógica la escribe Génesis en la tarjeta HU-C5 · CP-06 · Código.
    public String mensajeBloqueo(List<Prestamo> prestamos, String cedula, LocalDate fecha) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}