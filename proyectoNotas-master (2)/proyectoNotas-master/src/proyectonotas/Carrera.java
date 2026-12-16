package proyectonotas;

public class Carrera {

    private int codigo;             
    private String nombre;
    private String gradoAcademico;
    private int duracionCiclos;
    private int totalCreditos;
    private String modalidad;
    private String estado;

    public Carrera(int codigo, String nombre, String gradoAcademico, int duracionCiclos,
                   int totalCreditos, String modalidad, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.gradoAcademico = gradoAcademico;
        this.duracionCiclos = duracionCiclos;
        this.totalCreditos = totalCreditos;
        this.modalidad = modalidad;
        this.estado = estado;
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getGradoAcademico() { return gradoAcademico; }
    public void setGradoAcademico(String gradoAcademico) { this.gradoAcademico = gradoAcademico; }

    public int getDuracionCiclos() { return duracionCiclos; }
    public void setDuracionCiclos(int duracionCiclos) { this.duracionCiclos = duracionCiclos; }

    public int getTotalCreditos() { return totalCreditos; }
    public void setTotalCreditos(int totalCreditos) { this.totalCreditos = totalCreditos; }

    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String mostrarDatos() {
        return "Código: " + codigo
                + "\nNombre: " + nombre
                + "\nGrado académico: " + gradoAcademico
                + "\nDuración (ciclos): " + duracionCiclos
                + "\nTotal de créditos: " + totalCreditos
                + "\nModalidad: " + modalidad
                + "\nEstado: " + estado;
    }
}
