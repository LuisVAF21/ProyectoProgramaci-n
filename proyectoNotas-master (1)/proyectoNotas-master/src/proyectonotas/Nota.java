package proyectonotas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Nota {
    private int IDNota;
    private double NotaAlcanzada;
    private LocalDate FechaRegistro;
    private String Observacion;
    private Matricula matricula;
    private Evaluacion evaluacion;

    public Nota() {
    }

    public Nota(int IDNota, double NotaAlcanzada, LocalDate FechaRegistro, String Observacion,
            Matricula matricula, Evaluacion evaluacion) {
        this.IDNota = IDNota;
        this.NotaAlcanzada = NotaAlcanzada;
        this.FechaRegistro = FechaRegistro;
        this.Observacion = Observacion;
        this.matricula = matricula;
        this.evaluacion = evaluacion;
    }

    public int getIDNota() { return IDNota; }
    public void setIDNota(int IDNota) { this.IDNota = IDNota; }

    public double getNotaAlcanzada() { return NotaAlcanzada; }
    public void setNotaAlcanzada(double NotaAlcanzada) { this.NotaAlcanzada = NotaAlcanzada; }

    public LocalDate getFechaRegistro() { return FechaRegistro; }
    public void setFechaRegistro(LocalDate FechaRegistro) { this.FechaRegistro = FechaRegistro; }

    public String getObservacion() { return Observacion; }
    public void setObservacion(String Observacion) { this.Observacion = Observacion; }

    public Matricula getMatricula() { return matricula; }
    public void setMatricula(Matricula matricula) { this.matricula = matricula; }

    public Evaluacion getEvaluacion() { return evaluacion; }
    public void setEvaluacion(Evaluacion evaluacion) { this.evaluacion = evaluacion; }

    public double calcularAportePonderado() {
        if (evaluacion == null) {
            return 0.0;
        }
        return NotaAlcanzada * (evaluacion.getPonderacion() / 100.0);
    }

    public String mostrarDatos() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        double aporte = Math.round(calcularAportePonderado() * 100.0) / 100.0;
        String infoEstudiante = (matricula != null && matricula.getEstudiante() != null)
                ? matricula.getEstudiante().getCarnet() + " - " + matricula.getEstudiante().getNombre()
                : "Sin estudiante";
        String infoGrupo = (matricula != null && matricula.getGrupo() != null)
                ? matricula.getGrupo().getNumerodeGrupo() + " (código " + matricula.getGrupo().getCodigodeGrupo() + ")"
                : "Sin grupo";
        String infoEvaluacion = (evaluacion != null)
                ? evaluacion.getIDEvaluacion() + " - " + evaluacion.getNombre()
                        + " (" + evaluacion.getPonderacion() + "%)"
                : "Sin evaluación";
        String fechaTexto = (FechaRegistro != null) ? FechaRegistro.format(formato) : "Sin fecha";
        String obsTexto = (Observacion != null && !Observacion.isEmpty()) ? Observacion : "Sin observación";

        return "ID Nota: " + IDNota
                + "\nEstudiante: " + infoEstudiante
                + "\nGrupo: " + infoGrupo
                + "\nEvaluación: " + infoEvaluacion
                + "\nNota alcanzada: " + NotaAlcanzada
                + "\nAporte ponderado: " + aporte
                + "\nFecha de registro: " + fechaTexto
                + "\nObservación: " + obsTexto;
    }
}
