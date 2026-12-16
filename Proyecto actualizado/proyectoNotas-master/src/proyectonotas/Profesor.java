// Ashley Carrillo C

package proyectonotas;

public class Profesor {
    private int Cedula;
    private String Nombre;
    private String Especialidad;

    public Profesor() {
    }

    public Profesor(int Cedula, String Nombre, String Especialidad) {
        this.Cedula = Cedula;
        this.Nombre = Nombre;
        this.Especialidad = Especialidad;
    }

    public int getCedula() {
        return Cedula;
    }

    public void setCedula(int Cedula) {
        this.Cedula = Cedula;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getEspecialidad() {
        return Especialidad;
    }

    public void setEspecialidad(String Especialidad) {
        this.Especialidad = Especialidad;
    }
    
    @Override
    public String toString() {
        return Cedula + " - " + Nombre + " (" + Especialidad + ")";
    }
}
