package proyectonotas;

public class EstadoFinal {
    public static final double NOTA_MINIMA_APROBACION = 70.0;
    public static final double NOTA_MINIMA_REPOSICION = 60.0;

    private int IDResultado;
    private double NotaFinal;
    private String Estado;

    private Matricula matricula;

    public EstadoFinal() {
    }

    public EstadoFinal(int IDResultado, double NotaFinal, String Estado, Matricula matricula) {
        this.IDResultado = IDResultado;
        this.NotaFinal = NotaFinal;
        this.Estado = Estado;
        this.matricula = matricula;
    }

    public int getIDResultado() { return IDResultado; }
    public void setIDResultado(int IDResultado) { this.IDResultado = IDResultado; }

    public double getNotaFinal() { return NotaFinal; }
    public void setNotaFinal(double NotaFinal) { this.NotaFinal = NotaFinal; }

    public String getEstado() { return Estado; }
    public void setEstado(String Estado) { this.Estado = Estado; }

    public Matricula getMatricula() { return matricula; }
    public void setMatricula(Matricula matricula) { this.matricula = matricula; }

    public static String determinarEstado(double notaFinal) {
        if (notaFinal >= NOTA_MINIMA_APROBACION) {
            return "Aprobado";
        } else if (notaFinal >= NOTA_MINIMA_REPOSICION) {
            return "Reposición";
        } else {
            return "Reprobado";
        }
    }

    public String mostrarDatos() {
        String infoMatricula = "Sin matrícula";
        String infoEstudiante = "Sin estudiante";
        String infoMateria = "Sin materia";
        String infoGrupo = "Sin grupo";
        String infoCiclo = "Sin ciclo";

        if (matricula != null) {
            infoMatricula = String.valueOf(matricula.getIDMatricula());
            if (matricula.getEstudiante() != null) {
                infoEstudiante = matricula.getEstudiante().getCarnet()
                        + " - " + matricula.getEstudiante().getNombre();
            }
            if (matricula.getGrupo() != null) {
                infoGrupo = matricula.getGrupo().getNumerodeGrupo()
                        + " (código " + matricula.getGrupo().getCodigodeGrupo() + ")";
                if (matricula.getGrupo().getMateria() != null) {
                    infoMateria = matricula.getGrupo().getMateria().getCodigo()
                            + " - " + matricula.getGrupo().getMateria().getNombre();
                }
            }
            if (matricula.getCicloLectivo() != null) {
                infoCiclo = matricula.getCicloLectivo().getNombre();
            }
        }

        return "ID Resultado: " + IDResultado
                + "\nID Matrícula: " + infoMatricula
                + "\nEstudiante: " + infoEstudiante
                + "\nMateria: " + infoMateria
                + "\nGrupo: " + infoGrupo
                + "\nCiclo lectivo: " + infoCiclo
                + "\nNota final ponderada: " + NotaFinal
                + "\nEstado final: " + Estado;
    }
}
