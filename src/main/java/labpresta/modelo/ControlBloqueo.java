package labpresta.modelo;

import java.time.LocalDate;
import java.util.List;

public class ControlBloqueo {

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
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public LocalDate fechaDesbloqueo(List<Prestamo> prestamos, String cedula) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}