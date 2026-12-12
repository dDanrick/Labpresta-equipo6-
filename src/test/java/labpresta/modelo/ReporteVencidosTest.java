package labpresta.modelo;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReporteVencidosTest {

    @Test
    public void prestamoVencidoConDiasDeAtraso() {
        //Entrada 1: lista de préstamos
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 10)); 
        List<Prestamo> prestamos = List.of(p1);

        //Entrada 2: lista de usuarios
        Usuario ana = new Usuario("1712345678", "Ana Pérez", "Estudiante", "0991112233");
        List<Usuario> usuarios = List.of(ana);

        //Entrada 3: fecha de hoy
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        //Ejecutar
        ReporteVencidos reporte = new ReporteVencidos();
        List<FilaVencido> vencidos = reporte.obtenerVencidos(prestamos, usuarios, hoy);

        //Resultado esperado
        assertEquals(1, vencidos.size());
        FilaVencido fila = vencidos.get(0);
        assertEquals("LAP-01", fila.getCodigoEquipo());
        assertEquals("Ana Pérez", fila.getNombreUsuario());
        assertEquals("0991112233", fila.getTelefono());
        assertEquals(2, fila.getDiasAtraso());
    }
    
    @Test
    public void fechaLimiteEsHoyNoEstaVencido() {
        //Entrada 1: lista de préstamos
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 11), LocalDate.of(2026, 12, 12));
        List<Prestamo> prestamos = List.of(p1);

        //Entrada 2: lista de usuarios
        Usuario ana = new Usuario("1712345678", "Ana Pérez", "Estudiante", "0991112233");
        List<Usuario> usuarios = List.of(ana);

        //Entrada 3: fecha de hoy
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        //Ejecutar
        ReporteVencidos reporte = new ReporteVencidos();
        List<FilaVencido> vencidos = reporte.obtenerVencidos(prestamos, usuarios, hoy);

        //Resultado esperado
        assertEquals(0, vencidos.size());
    }
    
        @Test
    public void prestamoDevueltoTardeNoApareceEnVencidos() {
        //Entrada 1: lista de préstamos
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 10));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 11));
        List<Prestamo> prestamos = List.of(p1);

        //Entrada 2: lista de usuarios
        Usuario ana = new Usuario("1712345678", "Ana Pérez", "Estudiante", "0991112233");
        List<Usuario> usuarios = List.of(ana);

        //Entrada 3: fecha de hoy
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        //Ejecutar
        ReporteVencidos reporte = new ReporteVencidos();
        List<FilaVencido> vencidos = reporte.obtenerVencidos(prestamos, usuarios, hoy);

        //Resultado esperado
        assertEquals(0, vencidos.size());
    }
    
    @Test
    public void prestamoDevueltoATiempoNoApareceEnVencidos() {
        //Arrage - Entrada 1: lista de préstamos
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 10));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 9));
        List<Prestamo> prestamos = List.of(p1);

        //Entrada 2: lista de usuarios
        Usuario ana = new Usuario("1712345678", "Ana Pérez", "Estudiante", "0991112233");
        List<Usuario> usuarios = List.of(ana);

        //Entrada 3: fecha de hoy
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        //Act - Ejecutar
        ReporteVencidos reporte = new ReporteVencidos();
        List<FilaVencido> vencidos = reporte.obtenerVencidos(prestamos, usuarios, hoy);

        //Assert - Resultado esperado
        assertEquals(0, vencidos.size());
    }
}