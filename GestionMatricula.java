package proyectonotas;

/**
 * Requerimientos funcionales:
 *  - Matrícula de estudiantes en grupos (evita doble matrícula y valida cupo)
 *  - Consulta de matrículas (por estudiante y por grupo)
 */

import java.time.LocalDate;
import javax.swing.JOptionPane;


public class GestionMatricula {

    private static final String TITULO = "Sistema de Control de Notas";
    private static final int CAPACIDAD = 500;
    private static final String ESTADO_INICIAL = "Matriculado";

    private Matricula[] matriculas = new Matricula[CAPACIDAD];
    private int totalMatriculas = 0;

    private GestionEstudiante gestionEstudiante;
    private GestionMateriaGrupo gestionMateriaGrupo;

    public GestionMatricula(GestionEstudiante gestionEstudiante, GestionMateriaGrupo gestionMateriaGrupo) {
        this.gestionEstudiante = gestionEstudiante;
        this.gestionMateriaGrupo = gestionMateriaGrupo;
          
    }
    public int getTotalMatriculas() {
    return totalMatriculas;
}

public Matricula obtenerMatriculaEnPosicion(int indice) {
    if (indice < 0 || indice >= totalMatriculas) {
        return null;
    }
    return matriculas[indice];
}

    // -------------------- M E N U ---------------------- //
    public void ejecutarMenu() {
        String[] opciones = {
            "Matricular estudiante",
            "Consultar matrículas de un estudiante",
            "Consultar matrículas de un grupo",
            "Listar todas las matrículas",
            "Volver"
        };
        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Gestión de Matrícula - Seleccione una opción:",
                    TITULO,
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );
            switch (opcion) {
                case 0:
                    matricularEstudiante();
                    break;
                case 1:
                    consultarPorEstudiante();
                    break;
                case 2:
                    consultarPorGrupo();
                    break;
                case 3:
                    listarMatriculas();
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 4);
    }
    // --------------------------------------------------- //


    public Matricula obtenerMatricula(int id) {
        int pos = buscarPorId(id);
        return pos == -1 ? null : matriculas[pos];
    }

    public Matricula obtenerMatriculaPorEstudianteYGrupo(int carnet, int codigoGrupo) {
        for (int i = 0; i < totalMatriculas; i++) {
            Matricula m = matriculas[i];
            if (m.getEstudiante().getCarnet() == carnet
                    && m.getGrupo().getCodigodeGrupo() == codigoGrupo) {
                return m;
            }
        }
        return null;
    }

    private int buscarPorId(int id) {
        for (int i = 0; i < totalMatriculas; i++) {
            if (matriculas[i].getIDMatricula() == id) {
                return i;
            }
        }
        return -1;
    }

    /** Devuelve true si el estudiante ya tiene matrícula en otro grupo de la misma materia y mismo ciclo. */
    private boolean matriculadoEnMismaMateriaYCiclo(Estudiante estudiante, Grupo grupo) {
        for (int i = 0; i < totalMatriculas; i++) {
            Matricula m = matriculas[i];
            if (m.getEstudiante().getCarnet() == estudiante.getCarnet()
                    && m.getGrupo().getMateria().getCodigo() == grupo.getMateria().getCodigo()
                    && m.getCicloLectivo().getIdCiclo() == grupo.getCicloLectivo().getIdCiclo()) {
                return true;
            }
        }
        return false;
    }

    public boolean matricularEstudiante() {
        if (totalMatriculas == CAPACIDAD) {
            mostrarError("No hay espacio para más matrículas.");
            return false;
        }

        Integer id = leerEnteroPositivo("ID de la matrícula (número mayor a 0):");
        if (id == null) {
            cancelado();
            return false;
        }
        if (buscarPorId(id) != -1) {
            mostrarError("Ya existe una matrícula con el ID " + id + ".");
            return false;
        }

        Integer carnet = leerEnteroPositivo("Carné del estudiante a matricular:");
        if (carnet == null) {
            cancelado();
            return false;
        }
        Estudiante estudiante = gestionEstudiante.obtenerEstudiantePorCarnet(carnet);
        if (estudiante == null) {
            mostrarError("No existe un estudiante con el carné " + carnet + ". Regístrelo primero.");
            return false;
        }

        Integer codigoGrupo = leerEnteroPositivo("Código del grupo (debe estar abierto):");
        if (codigoGrupo == null) {
            cancelado();
            return false;
        }
        Grupo grupo = gestionMateriaGrupo.obtenerGrupo(codigoGrupo);
        if (grupo == null) {
            mostrarError("No existe un grupo con el código " + codigoGrupo + ". Ábralo primero.");
            return false;
        }

        CicloLectivo ciclo = grupo.getCicloLectivo();
        if (!"Activo".equals(ciclo.getEstado())) {
            mostrarError("El ciclo lectivo del grupo (" + ciclo.getNombre() + ") no está activo.");
            return false;
        }

        // La materia del grupo debe pertenecer a la carrera del estudiante (Carrera contiene Materia)
        Carrera carreraEstudiante = estudiante.getCarreras();
        Carrera carreraMateria = grupo.getMateria().getCarrera();
        if (carreraEstudiante == null || carreraMateria == null
                || carreraEstudiante.getCodigo() != carreraMateria.getCodigo()) {
            mostrarError("La materia " + grupo.getMateria().getNombre()
                    + " no pertenece a la carrera del estudiante.");
            return false;
        }

        // Evitar doble matrícula
        if (grupo.estaMatriculado(carnet)) {
            mostrarError("El estudiante " + carnet + " ya está matriculado en este grupo.");
            return false;
        }
        if (matriculadoEnMismaMateriaYCiclo(estudiante, grupo)) {
            mostrarError("El estudiante " + carnet + " ya está matriculado en otro grupo de la materia "
                    + grupo.getMateria().getNombre() + " en el ciclo " + ciclo.getNombre() + ".");
            return false;
        }

        // Validar cupo disponible
        if (!grupo.tieneCupo()) {
            mostrarError("El grupo " + grupo.getNumerodeGrupo() + " no tiene cupo disponible (cupo: "
                    + grupo.getCupo() + ", matriculados: " + grupo.getTotalMatriculas() + ").");
            return false;
        }

        Matricula matricula = new Matricula(id, ESTADO_INICIAL, LocalDate.now(), estudiante, grupo, ciclo);
        matriculas[totalMatriculas] = matricula;
        totalMatriculas++;
        grupo.agregarMatricula(matricula);

        JOptionPane.showMessageDialog(
                null,
                "Matrícula realizada correctamente.\n\n" + matricula.mostrarDatos()
                + "\n\nCupos disponibles en el grupo: " + grupo.cuposDisponibles(),
                TITULO,
                JOptionPane.INFORMATION_MESSAGE
        );
        return true;
    }

    public void consultarPorEstudiante() {
        if (totalMatriculas == 0) {
            mostrarError("Aún no hay matrículas registradas.");
            return;
        }
        Integer carnet = leerEnteroPositivo("Carné del estudiante a consultar:");
        if (carnet == null) {
            cancelado();
            return;
        }
        Estudiante estudiante = gestionEstudiante.obtenerEstudiantePorCarnet(carnet);
        if (estudiante == null) {
            mostrarError("No existe un estudiante con el carné " + carnet + ".");
            return;
        }
        String lista = "";
        for (int i = 0; i < totalMatriculas; i++) {
            if (matriculas[i].getEstudiante().getCarnet() == carnet) {
                lista += matriculas[i].mostrarDatos() + "\n-----------------------------\n";
            }
        }
        if (lista.isEmpty()) {
            mostrarError("El estudiante " + estudiante.getNombre() + " no tiene matrículas.");
        } else {
            JOptionPane.showMessageDialog(null, lista, "Matrículas de " + estudiante.getNombre(),
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void consultarPorGrupo() {
        Integer codigoGrupo = leerEnteroPositivo("Código del grupo a consultar:");
        if (codigoGrupo == null) {
            cancelado();
            return;
        }
        Grupo grupo = gestionMateriaGrupo.obtenerGrupo(codigoGrupo);
        if (grupo == null) {
            mostrarError("No existe un grupo con el código " + codigoGrupo + ".");
            return;
        }
        String texto = "Grupo " + grupo.getNumerodeGrupo() + " (código " + grupo.getCodigodeGrupo() + ")"
                + "\nMateria: " + grupo.getMateria().getNombre()
                + "\nCiclo: " + grupo.getCicloLectivo().getNombre()
                + "\nCupo: " + grupo.getTotalMatriculas() + " matriculados de " + grupo.getCupo()
                + " (disponibles: " + grupo.cuposDisponibles() + ")\n\nEstudiantes matriculados:\n";
        if (grupo.getTotalMatriculas() == 0) {
            texto += "(ninguno)";
        }
        for (int i = 0; i < grupo.getTotalMatriculas(); i++) {
            Estudiante e = grupo.getMatricula(i).getEstudiante();
            texto += "- " + e.getCarnet() + " - " + e.getNombre() + "\n";
        }
        JOptionPane.showMessageDialog(null, texto, "Matrículas del grupo", JOptionPane.INFORMATION_MESSAGE);
    }

    public void listarMatriculas() {
        if (totalMatriculas == 0) {
            mostrarError("Aún no hay matrículas registradas.");
            return;
        }
        String lista = "";
        for (int i = 0; i < totalMatriculas; i++) {
            Matricula m = matriculas[i];
            lista += m.getIDMatricula() + " - " + m.getEstudiante().getNombre()
                    + " | Grupo " + m.getGrupo().getNumerodeGrupo()
                    + " | " + m.getGrupo().getMateria().getNombre()
                    + " | " + m.getCicloLectivo().getNombre()
                    + " | " + m.getEstado() + "\n";
        }
        JOptionPane.showMessageDialog(null, lista, "Matrículas registradas", JOptionPane.INFORMATION_MESSAGE);
    }

    // ------------- LECTURA Y VALIDACIÓN (devuelven null si el usuario cancela) ------------- //

    private String leerTexto(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(null, mensaje, TITULO, JOptionPane.QUESTION_MESSAGE);
            if (texto == null) {
                return null;
            }
            texto = texto.trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            mostrarError("El campo no puede estar vacío.");
        }
    }

    private Integer leerEnteroPositivo(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto == null) {
                return null;
            }
            try {
                int valor = Integer.parseInt(texto);
                if (valor > 0) {
                    return valor;
                }
                mostrarError("El valor debe ser mayor que 0.");
            } catch (NumberFormatException e) {
                mostrarError("Debe ingresar un número entero válido.");
            }
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void cancelado() {
        JOptionPane.showMessageDialog(null, "Operación cancelada.", TITULO, JOptionPane.INFORMATION_MESSAGE);
    }
}
