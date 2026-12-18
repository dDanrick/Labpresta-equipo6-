package labpresta.modelo;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ControlBloqueoTest {

    @Test
    public void devolucionDespuesDeLaFechaLimite() {
        //Entrada 1: lista de préstamos del usuario
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 10));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 11));
        List<Prestamo> prestamos = List.of(p1);

        //Entrada 2: usuario (Ana Pérez)
        String cedula = "1712345678";

        //Ejecutar
        ControlBloqueo control = new ControlBloqueo();
        int tardias = control.contarDevolucionesTardias(prestamos, cedula);

        //Resultado esperado
        assertEquals(1, tardias);
    }

    @Test
    public void devolucionEnLaFechaLimiteNoEsTardia() {
        //Entrada 1: lista de préstamos del usuario
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 10));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 10));
        List<Prestamo> prestamos = List.of(p1);

        //Entrada 2: usuario (Ana Pérez)
        String cedula = "1712345678";

        //Ejecutar
        ControlBloqueo control = new ControlBloqueo();
        int tardias = control.contarDevolucionesTardias(prestamos, cedula);

        //Resultado esperado
        assertEquals(0, tardias);
    }

    @Test
    public void dosDevolucionesTardiasQuedaBloqueado() {
        //Entrada 1: lista de préstamos del usuario
        Prestamo p1 = new Prestamo("LAP-01", "1723456789",
                LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 4));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 5));
        Prestamo p2 = new Prestamo("LAP-02", "1723456789",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8));
        p2.setFechaDevolucion(LocalDate.of(2026, 12, 10));
        List<Prestamo> prestamos = List.of(p1, p2);

        //Entrada 2: usuario (Carlos Mena)
        String cedula = "1723456789";

        //Entrada 3: fecha del nuevo préstamo
        LocalDate fecha = LocalDate.of(2026, 12, 16);

        //Ejecutar
        ControlBloqueo control = new ControlBloqueo();
        boolean bloqueado = control.estaBloqueado(prestamos, cedula, fecha);
        LocalDate desbloqueo = control.fechaDesbloqueo(prestamos, cedula);

        //Resultado esperado: bloqueado, puede volver a pedir desde el 17/12/2026
        assertTrue(bloqueado);
        assertEquals(LocalDate.of(2026, 12, 17), desbloqueo);
    }
    
        @Test
    public void terminaElBloqueo() {
        //Entrada 1: lista de préstamos del usuario
        Prestamo p1 = new Prestamo("LAP-01", "1723456789",
                LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 4));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 5));
        Prestamo p2 = new Prestamo("LAP-02", "1723456789",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8));
        p2.setFechaDevolucion(LocalDate.of(2026, 12, 10));
        List<Prestamo> prestamos = List.of(p1, p2);

        //Entrada 2: usuario (Carlos Mena)
        String cedula = "1723456789";

        //Entrada 3: fecha del nuevo préstamo
        LocalDate fecha = LocalDate.of(2026, 12, 17);

        //Ejecutar
        ControlBloqueo control = new ControlBloqueo();
        boolean bloqueado = control.estaBloqueado(prestamos, cedula, fecha);

        //Resultado esperado: no bloqueado, el bloqueo terminó el 17/12/2026
        assertFalse(bloqueado);
    }
    
    @Test
    public void unaSolaDevolucionTardiaNoBloquea() {
        //Entrada 1: lista de préstamos del usuario
        Prestamo p1 = new Prestamo("LAP-01", "1712345678",
                LocalDate.of(2026, 12, 5), LocalDate.of(2026, 12, 6));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 7));
        Prestamo p2 = new Prestamo("PRO-01", "1712345678",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8));
        p2.setFechaDevolucion(LocalDate.of(2026, 12, 8));
        List<Prestamo> prestamos = List.of(p1, p2);

        //Entrada 2: usuario (Ana Pérez)
        String cedula = "1712345678";

        //Entrada 3: fecha del préstamo
        LocalDate fechaPrestamo = LocalDate.of(2026, 12, 9);

        //Ejecutar
        ControlBloqueo control = new ControlBloqueo();
        boolean bloqueado = control.estaBloqueado(prestamos, cedula, fechaPrestamo);

        //Resultado esperado: no bloqueado, el préstamo se registra
        assertFalse(bloqueado);
    }
    @Test
    public void intentoDePrestamoAUnUsuarioBloqueado() {
        //Entrada 1: lista de préstamos del usuario
        Prestamo p1 = new Prestamo("LAP-01", "1723456789",
                LocalDate.of(2026, 12, 3), LocalDate.of(2026, 12, 4));
        p1.setFechaDevolucion(LocalDate.of(2026, 12, 5));
        Prestamo p2 = new Prestamo("LAP-02", "1723456789",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8));
        p2.setFechaDevolucion(LocalDate.of(2026, 12, 10));
        List<Prestamo> prestamos = List.of(p1, p2);

        //Entrada 2: usuario (Carlos Mena)
        String cedula = "1723456789";

        //Entrada 3: fecha del nuevo préstamo
        LocalDate fecha = LocalDate.of(2026, 12, 16);

        //Ejecutar
        ControlBloqueo control = new ControlBloqueo();
        String mensaje = control.mensajeBloqueo(prestamos, cedula, fecha);

        //Resultado esperado: motivo y fecha desde la que puede volver a pedir
        assertEquals("Tiene 2 devoluciones tardías. Podrá volver a pedir desde el 17/12/2026", mensaje);
    }
    
        @Test
    public void usuarioSinAtrasos() {
        //Entrada 1: lista de préstamos del usuario
        List<Prestamo> prestamos = List.of();

        //Entrada 2: usuario (Lucía Andrade) y equipo (PRO-01, Disponible)
        Usuario lucia = new Usuario("1745678901", "Lucía Andrade", "Estudiante", "0993334455");
        Equipo equipo = new Equipo("PRO-01", "Proyector", "Proyector del laboratorio");

        //Entrada 3: fecha del préstamo
        LocalDate fecha = LocalDate.of(2026, 12, 16);

        //Ejecutar
        ControlBloqueo control = new ControlBloqueo();
        Prestamo prestamo = control.registrarPrestamo(prestamos, lucia, equipo, fecha);

        //Resultado esperado: se registra, límite 17/12/2026 y PRO-01 pasa a Prestado
        assertNotNull(prestamo);
        assertEquals(LocalDate.of(2026, 12, 17), prestamo.getFechaLimite());
        assertEquals("Prestado", equipo.getEstado());
    }
}
