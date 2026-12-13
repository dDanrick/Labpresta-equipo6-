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
}
