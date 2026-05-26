package modelos;

public class Usuario extends Persona {
    private String username;
    private String passwordHash;
    private Rol rolAsignado; 
    private boolean activo;

    public Usuario(int id, String identificacion, String nombreCompleto, String username, String passwordHash, Rol rolAsignado, boolean activo) {
        super(id, identificacion, nombreCompleto); 
        this.username = username;
        this.passwordHash = passwordHash;
        this.rolAsignado = rolAsignado;
        this.activo = activo;
    }

    public Usuario(String identificacion, String nombreCompleto, String username, String passwordHash, Rol rolAsignado) {
        super(0, identificacion, nombreCompleto);
        this.username = username;
        this.passwordHash = passwordHash;
        this.rolAsignado = rolAsignado;
        this.activo = true;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Rol getRolAsignado() { return rolAsignado; }
    public void setRolAsignado(Rol rolAsignado) { this.rolAsignado = rolAsignado; }
    
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}