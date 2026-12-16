package proyectonotas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CicloLectivo {

    private int idCiclo;             
    private int anio;
    private String periodo;
    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFinal;
    private String estado;

    public CicloLectivo(int idCiclo, int anio, String periodo, String nombre,
                        LocalDate fechaInicio, LocalDate fechaFinal, String estado) {
        this.idCiclo = idCiclo;
        this.anio = anio;
        this.periodo = periodo;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFinal = fechaFinal;
        this.estado = estado;
    }

    public int getIdCiclo() { return idCiclo; }
    public void setIdCiclo(int idCiclo) { this.idCiclo = idCiclo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFinal() { return fechaFinal; }
    public void setFechaFinal(LocalDate fechaFinal) { this.fechaFinal = fechaFinal; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String mostrarDatos() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "ID del ciclo: " + idCiclo
                + "\nAño: " + anio
                + "\nPeríodo: " + periodo
                + "\nNombre: " + nombre
                + "\nFecha de inicio: " + fechaInicio.format(formato)
                + "\nFecha final: " + fechaFinal.format(formato)
                + "\nEstado: " + estado;
    }
}
