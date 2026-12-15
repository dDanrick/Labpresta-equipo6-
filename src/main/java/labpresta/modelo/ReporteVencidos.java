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
             if (estaVencido(prestamo, hoy)) {
                vencidos.add(crearFila(prestamo, usuarios, hoy));
            }
        }
        vencidos.sort(Comparator.comparingInt(FilaVencido::getDiasAtraso).reversed());
        return vencidos;
    }

    public String obtenerMensaje(List<FilaVencido> vencidos) {
        return vencidos.isEmpty() ? "No hay préstamos vencidos" : "";
    }

    private boolean estaVencido(Prestamo prestamo, LocalDate hoy) {
        return prestamo.estaActivo() && prestamo.getFechaLimite().isBefore(hoy);
    }
    
    /* este de aqui no dejaba ver los vencidos no resgitrados
    private FilaVencido crearFila(Prestamo prestamo, List<Usuario> usuarios, LocalDate hoy) {
        Usuario usuario = buscarUsuario(usuarios, prestamo.getCedulaUsuario());
        int diasAtraso = (int) ChronoUnit.DAYS.between(prestamo.getFechaLimite(), hoy);
        return new FilaVencido(prestamo.getCodigoEquipo(),
                usuario.getNombre(), usuario.getTelefono(), diasAtraso);
    }
    Inserte este nuevo para que valga*/
    private FilaVencido crearFila(Prestamo prestamo, List<Usuario> usuarios, LocalDate hoy) {
        Usuario usuario = buscarUsuario(usuarios, prestamo.getCedulaUsuario());
        int diasAtraso = (int) ChronoUnit.DAYS.between(prestamo.getFechaLimite(), hoy);
        String nombre = usuario != null ? usuario.getNombre() : "Usuario no registrado";
        String telefono = usuario != null ? usuario.getTelefono() : "-";
        return new FilaVencido(prestamo.getCodigoEquipo(), nombre, telefono, diasAtraso);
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