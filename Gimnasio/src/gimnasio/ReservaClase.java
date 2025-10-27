package gimnasio;

public class ReservaClase {
    private int id;
    private Socio socio;
    private Clase clase;
    private String estado; // Confirmada, Cancelada, Asistida

    public ReservaClase(int id, Socio socio, Clase clase, String estado) {
        this.id = id;
        this.socio = socio;
        this.clase = clase;
        this.estado = estado;
    }

    // Getters
    public int getId() { return id; }
    public Socio getSocio() { return socio; }
    public Clase getClase() { return clase; }
    public String getEstado() { return estado; }
}
