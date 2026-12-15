package proyectonotas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Evaluacion {
    private int IDEvaluacion;
    private String Nombre;
    private String Tipo;
    private double Ponderacion;
    private LocalDate Fecha;
    private boolean Obligatoria;
    private Grupo grupo;

    public Evaluacion() {
    }

    public Evaluacion(int IDEvaluacion, String Nombre, String Tipo, double Ponderacion,
            LocalDate Fecha, boolean Obligatoria, Grupo grupo) {
        this.IDEvaluacion = IDEvaluacion;
        this.Nombre = Nombre;
        this.Tipo = Tipo;
        this.Ponderacion = Ponderacion;
        this.Fecha = Fecha;
        this.Obligatoria = Obligatoria;
        this.grupo = grupo;
    }

    public int getIDEvaluacion() { return IDEvaluacion; }
    public void setIDEvaluacion(int IDEvaluacion) { this.IDEvaluacion = IDEvaluacion; }

    public String getNombre() { return Nombre; }
    public void setNombre(String Nombre) { this.Nombre = Nombre; }

    public String getTipo() { return Tipo; }
    public void setTipo(String Tipo) { this.Tipo = Tipo; }

    public double getPonderacion() { return Ponderacion; }
    public void setPonderacion(double Ponderacion) { this.Ponderacion = Ponderacion; }

    public LocalDate getFecha() { return Fecha; }
    public void setFecha(LocalDate Fecha) { this.Fecha = Fecha; }

    public boolean isObligatoria() { return Obligatoria; }
    public void setObligatoria(boolean Obligatoria) { this.Obligatoria = Obligatoria; }

    public Grupo getGrupo() { return grupo; }
    public void setGrupo(Grupo grupo) { this.grupo = grupo; }

    public String mostrarDatos() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "ID Evaluación: " + IDEvaluacion
                + "\nNombre: " + Nombre
                + "\nTipo: " + Tipo
                + "\nPonderación: " + Ponderacion + "%"
                + "\nFecha: " + (Fecha != null ? Fecha.format(formato) : "Sin fecha")
                + "\nObligatoria: " + (Obligatoria ? "Sí" : "No")
                + "\nGrupo: " + (grupo != null ? grupo.getNumerodeGrupo() : "Sin grupo");
    }
}
