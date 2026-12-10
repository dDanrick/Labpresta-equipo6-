package labpresta.modelo;

public class FilaVencido {

    private final String codigoEquipo;
    private final String nombreUsuario;
    private final String telefono;
    private final int diasAtraso;

    public FilaVencido(String codigoEquipo, String nombreUsuario, String telefono, int diasAtraso) {
        this.codigoEquipo = codigoEquipo;
        this.nombreUsuario = nombreUsuario;
        this.telefono = telefono;
        this.diasAtraso = diasAtraso;
    }

    public String getCodigoEquipo() { return codigoEquipo; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getTelefono() { return telefono; }
    public int getDiasAtraso() { return diasAtraso; }
}