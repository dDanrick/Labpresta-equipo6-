package labpresta.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ReporteVencidos {

    public List<FilaVencido> obtenerVencidos(List<Prestamo> prestamos, List<Usuario> usuarios, LocalDate hoy) {
        List<FilaVencido> vencidos = new ArrayList<>();
        for (Prestamo prestamo : prestamos) {
            Usuario usuario = buscarUsuario(usuarios, prestamo.getCedulaUsuario());
            int dias = (int) ChronoUnit.DAYS.between(prestamo.getFechaLimite(), hoy);
            if (estaVencido(prestamo, dias)) {
                vencidos.add(new FilaVencido(prestamo.getCodigoEquipo(),
                        usuario.getNombre(), usuario.getTelefono(), dias));
            }
        }
        vencidos.sort(Comparator.comparingInt(FilaVencido::getDiasAtraso).reversed());
        return vencidos;
    }

    public String obtenerMensaje(List<FilaVencido> vencidos) {
        if (vencidos.isEmpty()) {
            return "No hay préstamos vencidos";
        }
        return "";
    }

    private boolean estaVencido(Prestamo prestamo, int dias) {
        return dias > 0 && prestamo.getFechaDevolucion() == null;
    }

    private Usuario buscarUsuario(List<Usuario> usuarios, String cedula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCedula().equals(cedula)) {
                return usuario;
            }
        }
        return null;
    }
}