package proyectonotas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Matrícula de un estudiante en un grupo.
 * Asociaciones del UML (multiplicidad * a 1 -> referencias):
 *  - Estudiante (1) realiza Matrícula (*)
 *  - Grupo (1) contiene Matrícula (*)
 *  - Ciclo Lectivo (1) corresponde a Matrícula (*)
 */
public class Matricula {
    private int IDMatricula;
    private String Estado;
    private LocalDate Fecha;

    private Estudiante estudiante;
    private Grupo grupo;
    private CicloLectivo cicloLectivo;

    public Matricula() {
    }

    public Matricula(int IDMatricula, String Estado, LocalDate Fecha,
            Estudiante estudiante, Grupo grupo, CicloLectivo cicloLectivo) {
        this.IDMatricula = IDMatricula;
        this.Estado = Estado;
        this.Fecha = Fecha;
        this.estudiante = estudiante;
        this.grupo = grupo;
        this.cicloLectivo = cicloLectivo;
    }

    public int getIDMatricula() {
        return IDMatricula;
    }

    public void setIDMatricula(int IDMatricula) {
        this.IDMatricula = IDMatricula;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String Estado) {
        this.Estado = Estado;
    }

    public LocalDate getFecha() {
        return Fecha;
    }

    public void setFecha(LocalDate Fecha) {
        this.Fecha = Fecha;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public Grupo getGrupo() {
        return grupo;
    }

    public void setGrupo(Grupo grupo) {
        this.grupo = grupo;
    }

    public CicloLectivo getCicloLectivo() {
        return cicloLectivo;
    }

    public void setCicloLectivo(CicloLectivo cicloLectivo) {
        this.cicloLectivo = cicloLectivo;
    }

    public String mostrarDatos() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "ID de matrícula: " + IDMatricula
                + "\nEstado: " + Estado
                + "\nFecha: " + Fecha.format(formato)
                + "\nEstudiante: " + estudiante.getCarnet() + " - " + estudiante.getNombre()
                + "\nGrupo: " + grupo.getNumerodeGrupo() + " (código " + grupo.getCodigodeGrupo() + ")"
                + "\nMateria: " + grupo.getMateria().getCodigo() + " - " + grupo.getMateria().getNombre()
                + "\nCiclo lectivo: " + cicloLectivo.getNombre();
    }
}
