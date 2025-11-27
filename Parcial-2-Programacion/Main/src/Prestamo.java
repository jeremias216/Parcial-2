public class Prestamo {
    private String usuario;
    private String libro;
    private String fecha;

    public Prestamo(String usuario, String libro, String fecha) {
        this.usuario = usuario;
        this.libro = libro;
        this.fecha = fecha;
    }

    public String getUsuario() { return usuario; }
    public String getLibro() { return libro; }
    public String getFecha() { return fecha; }

    public String toString() { return usuario + " - " + libro + " (" + fecha + ")"; }
}
