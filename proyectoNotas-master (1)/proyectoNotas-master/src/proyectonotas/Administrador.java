package proyectonotas;

public class Administrador {
    private String NombreDeUsuario;
    private String Contrasena;

    
    public Administrador() {
    }

    public Administrador(String NombreDeUsuario, String Contrasena) {
        this.NombreDeUsuario = NombreDeUsuario;
        this.Contrasena = Contrasena;
    }

    public String getNombreDeUsuario() { return NombreDeUsuario; }
    public void setNombreDeUsuario(String NombreDeUsuario) { this.NombreDeUsuario = NombreDeUsuario; }

    public String getContrasena() { return Contrasena; }
    public void setContrasena(String Contrasena) { this.Contrasena = Contrasena; }
 
}
