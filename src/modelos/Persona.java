package modelos;

public abstract class Persona {
    
    private int id;
    private String identificacion;
    private String nombreCompleto;

    public Persona(int id, String identificacion, String nombreCompleto) {
        this.id = id;
        this.identificacion = identificacion;
        this.nombreCompleto = nombreCompleto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }
    
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
}