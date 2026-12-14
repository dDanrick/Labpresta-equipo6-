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
    
    @Test
    public void listaOrdenadaConEquipoUsuarioTelefonoYDias() {
        //Entrada 1: lista de préstamos
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 11));
        Prestamo p2 = new Prestamo("LAP-02", "1723456789",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5));
        Prestamo p3 = new Prestamo("PRO-01", "1734567890",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 9));
        Prestamo p4 = new Prestamo("PRO-02", "1745678901",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 8));
        p4.setFechaDevolucion(LocalDate.of(2026, 12, 8));
        List<Prestamo> prestamos = List.of(p1, p2, p3, p4);

        //Entrada 2: lista de usuarios
        Usuario ana = new Usuario("1712345678", "Ana Pérez", "Estudiante", "0991112233");
        Usuario carlos = new Usuario("1723456789", "Carlos Mena", "Estudiante", "0992223344");
        Usuario luis = new Usuario("1734567890", "Luis Torres", "Docente", "0994445566");
        Usuario lucia = new Usuario("1745678901", "Lucía Andrade", "Estudiante", "0993334455");
        List<Usuario> usuarios = List.of(ana, carlos, luis, lucia);

        //Entrada 3: fecha de hoy
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        //Ejecutar
        ReporteVencidos reporte = new ReporteVencidos();
        List<FilaVencido> vencidos = reporte.obtenerVencidos(prestamos, usuarios, hoy);

        //Resultado esperado: del más al menos atrasado, sin PRO-02 (ya devuelto)
        assertEquals(3, vencidos.size());

        FilaVencido primera = vencidos.get(0);
        assertEquals("LAP-02", primera.getCodigoEquipo());
        assertEquals("Carlos Mena", primera.getNombreUsuario());
        assertEquals("0992223344", primera.getTelefono());
        assertEquals(7, primera.getDiasAtraso());

        FilaVencido segunda = vencidos.get(1);
        assertEquals("PRO-01", segunda.getCodigoEquipo());
        assertEquals("Luis Torres", segunda.getNombreUsuario());
        assertEquals("0994445566", segunda.getTelefono());
        assertEquals(3, segunda.getDiasAtraso());

        FilaVencido tercera = vencidos.get(2);
        assertEquals("LAP-01", tercera.getCodigoEquipo());
        assertEquals("Ana Pérez", tercera.getNombreUsuario());
        assertEquals("0991112233", tercera.getTelefono());
        assertEquals(1, tercera.getDiasAtraso());
    }
    
    @Test
    public void noHayPrestamosVencidos() {
        //Arrange - Entrada 1: lista de préstamos
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 10));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 9));
        Prestamo p2 = new Prestamo("PRO-01", "1734567890",
                LocalDate.of(2026, 12, 11), LocalDate.of(2026, 12, 14));
        List<Prestamo> prestamos = List.of(p1, p2);

        //Arrange - Entrada 2: lista de usuarios
        Usuario ana = new Usuario("1712345678", "Ana Pérez", "Estudiante", "0991112233");
        Usuario luis = new Usuario("1734567890", "Luis Torres", "Docente", "0994445566");
        List<Usuario> usuarios = List.of(ana, luis);

        //Arrange - Entrada 3: fecha de hoy
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        //Act - Ejecutar
        ReporteVencidos reporte = new ReporteVencidos();
        List<FilaVencido> vencidos = reporte.obtenerVencidos(prestamos, usuarios, hoy);
        String mensaje = reporte.obtenerMensaje(vencidos);

        //Assert - Resultado esperado: lista vacía y mensaje
        assertTrue(vencidos.isEmpty());
        assertEquals("No hay préstamos vencidos", mensaje);
    }
}