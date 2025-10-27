package gimnasio;

public class Socio {
    private int id;
    private String nombre;
    private String apellidos;
    private int edad;
    private String email;

    public Socio(int id, String nombre, String apellidos, int edad, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.email = email;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public int getEdad() { return edad; }
    public String getEmail() { return email; }
}
