

//Ashley Carrillo C.

package proyectonotas;

import java.util.Date;

public class Estudiante {
    private int Carnet;
    private int Cedula;
    private String Nombre;
    private String Correo;
    private String Telefono;
    private Date FechadeNacimiento;
    
    private Carrera carreras;

    public Estudiante() {
    }

    public Estudiante(int Carnet, int Cedula, String Nombre, String Correo, String Telefono, Date FechadeNacimiento, Carrera carreras) {
        this.Carnet = Carnet;
        this.Cedula = Cedula;
        this.Nombre = Nombre;
        this.Correo = Correo;
        this.Telefono = Telefono;
        this.FechadeNacimiento = FechadeNacimiento;
        this.carreras = carreras;
    }
    //------------------------ GETTER & SETTERS -------------------------------//
    
    public int getCarnet() {
        return Carnet;
    }

    public void setCarnet(int Carnet) {
        this.Carnet = Carnet;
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

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public Date getFechadeNacimiento() {
        return FechadeNacimiento;
    }

    public void setFechadeNacimiento(Date FechadeNacimiento) {
        this.FechadeNacimiento = FechadeNacimiento;
    }

    public Carrera getCarreras() {
        return carreras;
    }

    public void setCarreras(Carrera carreras) {
        this.carreras = carreras;
    }
    
    @Override
    public String toString() {
        return "Carné: " + Carnet + " | Nombre: " + Nombre + " | Carrera: " + (carreras != null ? carreras.getNombre() : "Sin asignar");
    }

    
}
