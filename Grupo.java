package proyectonotas;


import java.util.Arrays;

public class Grupo {
    private int CodigodeGrupo;
    private int NumerodeGrupo;
    private String Dia;
    private String HoraInicio;
    private String HoraFin;
    private int Cupo;
    private Materia materia;
    private Profesor profesor;
    private CicloLectivo cicloLectivo;

    
    private Matricula[] matriculas = new Matricula[30];
    private int totalMatriculas = 0;
    private Evaluacion[] evaluaciones = new Evaluacion[10];
    private int totalEvaluaciones = 0;
 

    public Grupo() {
    }

    public Grupo(int CodigodeGrupo, int NumerodeGrupo,
            String Dia, String HoraInicio, String HoraFin,
            int Cupo, Materia materia, Profesor profesor,
            CicloLectivo cicloLectivo) {

        this.CodigodeGrupo = CodigodeGrupo;
        this.NumerodeGrupo = NumerodeGrupo;
        this.Dia = Dia;
        this.HoraInicio = HoraInicio;
        this.HoraFin = HoraFin;
        this.Cupo = Cupo;
        this.materia = materia;
        this.profesor = profesor;
        this.cicloLectivo = cicloLectivo;
    }

    public int getCodigodeGrupo() { return CodigodeGrupo; }
    public void setCodigodeGrupo(int CodigodeGrupo) { this.CodigodeGrupo = CodigodeGrupo; }

    public int getNumerodeGrupo() { return NumerodeGrupo; }
    public void setNumerodeGrupo(int NumerodeGrupo) { this.NumerodeGrupo = NumerodeGrupo; }

    public String getDia() { return Dia; }
    public void setDia(String Dia) { this.Dia = Dia; }

    public String getHoraInicio() { return HoraInicio; }
    public void setHoraInicio(String HoraInicio) { this.HoraInicio = HoraInicio; }

    public String getHoraFin() { return HoraFin; }
    public void setHoraFin(String HoraFin) { this.HoraFin = HoraFin; }

    public int getCupo() { return Cupo; }
    public void setCupo(int Cupo) { this.Cupo = Cupo; }

    public Materia getMateria() { return materia; }
    public void setMateria(Materia materia) { this.materia = materia; }

    public Profesor getProfesor() { return profesor; }
    public void setProfesor(Profesor profesor) { this.profesor = profesor; }

    public CicloLectivo getCicloLectivo() { return cicloLectivo; }
    public void setCicloLectivo(CicloLectivo cicloLectivo) { this.cicloLectivo = cicloLectivo; }

    
    public int getTotalMatriculas() { return totalMatriculas; }
    public Matricula getMatricula(int posicion) { return matriculas[posicion]; }
    public int cuposDisponibles() { return Cupo - totalMatriculas; }
    public boolean tieneCupo() { return totalMatriculas < Cupo; }

    public boolean estaMatriculado(int carnet) {
        for (int i = 0; i < totalMatriculas; i++) {
            if (matriculas[i].getEstudiante().getCarnet() == carnet) {
                return true;
            }
        }
        return false;
    }

    public void agregarMatricula(Matricula matricula) {
        if (totalMatriculas == matriculas.length) {
            matriculas = Arrays.copyOf(matriculas, matriculas.length * 2);
        }
        matriculas[totalMatriculas] = matricula;
        totalMatriculas++;
    }

    public int getTotalEvaluaciones() { return totalEvaluaciones; }
    public Evaluacion getEvaluacion(int posicion) { return evaluaciones[posicion]; }

    public double sumaPonderaciones() {
        double suma = 0;
        for (int i = 0; i < totalEvaluaciones; i++) {
            suma += evaluaciones[i].getPonderacion();
        }
        return suma;
    }

    public void agregarEvaluacion(Evaluacion evaluacion) {
        if (totalEvaluaciones == evaluaciones.length) {
            evaluaciones = Arrays.copyOf(evaluaciones, evaluaciones.length * 2);
        }
        evaluaciones[totalEvaluaciones] = evaluacion;
        totalEvaluaciones++;
    }
   
}
