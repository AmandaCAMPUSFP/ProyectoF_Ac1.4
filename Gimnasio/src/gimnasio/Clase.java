package gimnasio;

public class Clase {
    private int id;
    private String nombre;
    private String instructor;
    private String diaSemana;
    private int duracionMinutos;
    private int capacidadMaxima;

    public Clase(int id, String nombre, String instructor, String diaSemana, int duracionMinutos, int capacidadMaxima) {
        this.id = id;
        this.nombre = nombre;
        this.instructor = instructor;
        this.diaSemana = diaSemana;
        this.duracionMinutos = duracionMinutos;
        this.capacidadMaxima = capacidadMaxima;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getInstructor() { return instructor; }
    public String getDiaSemana() { return diaSemana; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
}
