
package labpresta.modelo;

import java.time.LocalDate;
import java.util.List;

public class ControlBloqueo {
    public int contarDevolucionesTardias(List<Prestamo> prestamos, String cedula) {
        if (prestamos == null || cedula == null) {
            return 0;
        }
        String cedulaLimpia = cedula.trim();
        int tardias = 0;
        for (Prestamo prestamo : prestamos) {
            if (prestamo != null
                    && prestamo.getCedulaUsuario().equals(cedulaLimpia)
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
}
