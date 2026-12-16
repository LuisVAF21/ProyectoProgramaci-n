package proyectonotas;

import java.time.LocalDate;
import javax.swing.JOptionPane;

public class GestionNotaEstadoFinal {

    private static final String TITULO = "Sistema de Control de Notas";
    private static final int CAPACIDAD_NOTAS = 2000;
    private static final int CAPACIDAD_ESTADOS = 500;
    private static final double NOTA_MINIMA = 0.0;
    private static final double NOTA_MAXIMA = 100.0;
    private static final double TOLERANCIA = 0.0001;

    private Nota[] notas = new Nota[CAPACIDAD_NOTAS];
    private int totalNotas = 0;

    private EstadoFinal[] estadosFinales = new EstadoFinal[CAPACIDAD_ESTADOS];
    private int totalEstados = 0;
    private int siguienteIdResultado = 1;

    private GestionEstudiante gestionEstudiante;
    private GestionMateriaGrupo gestionMateriaGrupo;
    private GestionMatricula gestionMatricula;

    public GestionNotaEstadoFinal(GestionEstudiante gestionEstudiante,
            GestionMateriaGrupo gestionMateriaGrupo,
            GestionMatricula gestionMatricula) {
        this.gestionEstudiante = gestionEstudiante;
        this.gestionMateriaGrupo = gestionMateriaGrupo;
        this.gestionMatricula = gestionMatricula;
    }

    public void ejecutarMenu() {
        String[] opciones = {
            "Registrar nota",
            "Consultar notas",
            "Boleta y estado final",
            "Estados finales por grupo",
            "Volver"
        };
        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Gestión de Notas y Estado Final - Seleccione una opción:",
                    TITULO,
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );
            switch (opcion) {
                case 0:
                    registrarNota();
                    break;
                case 1:
                    consultarNotas();
                    break;
                case 2:
                    consultarBoletaEstadoFinal();
                    break;
                case 3:
                    consultarEstadosFinalesGrupo();
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 4);
    }

    private int buscarNotaPorId(int idNota) {
        for (int i = 0; i < totalNotas; i++) {
            if (notas[i].getIDNota() == idNota) {
                return i;
            }
        }
        return -1;
    }

    private Nota buscarNota(int idMatricula, int idEvaluacion) {
        for (int i = 0; i < totalNotas; i++) {
            Nota n = notas[i];
            if (n.getMatricula().getIDMatricula() == idMatricula
                    && n.getEvaluacion().getIDEvaluacion() == idEvaluacion) {
                return n;
            }
        }
        return null;
    }

    private boolean existeNotaDuplicada(int idMatricula, int idEvaluacion) {
        return buscarNota(idMatricula, idEvaluacion) != null;
    }

    private int buscarEstadoPorMatricula(int idMatricula) {
        for (int i = 0; i < totalEstados; i++) {
            if (estadosFinales[i].getMatricula().getIDMatricula() == idMatricula) {
                return i;
            }
        }
        return -1;
    }

    private Matricula solicitarMatriculaPrevia() {
        Integer carnet = leerEnteroPositivo("Carné del estudiante:");
        if (carnet == null) {
            cancelado();
            return null;
        }
        Estudiante estudiante = gestionEstudiante.obtenerEstudiantePorCarnet(carnet);
        if (estudiante == null) {
            mostrarError("No existe un estudiante con el carné " + carnet + ".");
            return null;
        }

        Integer codigoGrupo = leerEnteroPositivo("Código del grupo:");
        if (codigoGrupo == null) {
            cancelado();
            return null;
        }
        Grupo grupo = gestionMateriaGrupo.obtenerGrupo(codigoGrupo);
        if (grupo == null) {
            mostrarError("No existe un grupo con el código " + codigoGrupo + ".");
            return null;
        }

        Matricula matricula = gestionMatricula.obtenerMatriculaPorEstudianteYGrupo(carnet, codigoGrupo);
        if (matricula == null) {
            mostrarError("El estudiante " + estudiante.getNombre()
                    + " (carné " + carnet + ") no tiene matrícula previa en el grupo "
                    + grupo.getNumerodeGrupo() + " (código " + codigoGrupo + ").");
            return null;
        }
        return matricula;
    }

    public boolean registrarNota() {
        if (totalNotas == CAPACIDAD_NOTAS) {
            mostrarError("No hay espacio para registrar más notas.");
            return false;
        }

        Integer idNota = leerEnteroPositivo("ID de la nota (número mayor a 0):");
        if (idNota == null) {
            cancelado();
            return false;
        }
        if (buscarNotaPorId(idNota) != -1) {
            mostrarError("Ya existe una nota registrada con el ID " + idNota + ".");
            return false;
        }

        Matricula matricula = solicitarMatriculaPrevia();
        if (matricula == null) {
            return false;
        }

        Grupo grupo = matricula.getGrupo();
        if (grupo.getTotalEvaluaciones() == 0) {
            mostrarError("El grupo " + grupo.getNumerodeGrupo()
                    + " aún no tiene evaluaciones definidas. Defina primero las evaluaciones.");
            return false;
        }

        String[] opcionesEval = new String[grupo.getTotalEvaluaciones()];
        for (int i = 0; i < grupo.getTotalEvaluaciones(); i++) {
            Evaluacion ev = grupo.getEvaluacion(i);
            opcionesEval[i] = ev.getIDEvaluacion() + " - " + ev.getNombre()
                    + " (" + ev.getTipo() + ", " + formatear(ev.getPonderacion()) + "%)";
        }
        String seleccion = leerOpcion("Seleccione la evaluación a calificar:", opcionesEval);
        if (seleccion == null) {
            cancelado();
            return false;
        }

        Evaluacion evaluacion = null;
        for (int i = 0; i < opcionesEval.length; i++) {
            if (opcionesEval[i].equals(seleccion)) {
                evaluacion = grupo.getEvaluacion(i);
                break;
            }
        }
        if (evaluacion == null) {
            mostrarError("No se pudo identificar la evaluación seleccionada.");
            return false;
        }

        if (existeNotaDuplicada(matricula.getIDMatricula(), evaluacion.getIDEvaluacion())) {
            mostrarError("Ya existe una nota registrada para el estudiante "
                    + matricula.getEstudiante().getNombre()
                    + " en la evaluación \"" + evaluacion.getNombre() + "\".");
            return false;
        }

        Double notaAlcanzada = leerNota("Nota alcanzada en \"" + evaluacion.getNombre()
                + "\" (entre 0 y 100):");
        if (notaAlcanzada == null) {
            cancelado();
            return false;
        }

        String observacion = leerObservacion("Observación (opcional, deje en blanco si no aplica):");
        if (observacion == null) {
            cancelado();
            return false;
        }

        Nota nuevaNota = new Nota(idNota, notaAlcanzada, LocalDate.now(), observacion, matricula, evaluacion);
        notas[totalNotas] = nuevaNota;
        totalNotas++;

        EstadoFinal estadoActual = actualizarEstadoFinal(matricula);

        JOptionPane.showMessageDialog(
                null,
                "Nota registrada correctamente.\n\n"
                + nuevaNota.mostrarDatos()
                + "\n\n--- Estado académico acumulado ---"
                + "\nNota ponderada actual: " + formatear(estadoActual.getNotaFinal())
                + "\nEstado actual: " + estadoActual.getEstado(),
                TITULO,
                JOptionPane.INFORMATION_MESSAGE
        );
        return true;
    }

    public void consultarNotas() {
        if (totalNotas == 0) {
            mostrarError("Aún no hay notas registradas.");
            return;
        }

        String[] opciones = {
            "Por estudiante y grupo",
            "Todas las de un estudiante",
            "Por grupo",
            "Listar todas"
        };
        int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione cómo desea consultar las notas:",
                "Consulta de notas",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == 0) {
            consultarNotasPorMatricula();
        } else if (seleccion == 1) {
            consultarNotasPorEstudiante();
        } else if (seleccion == 2) {
            consultarNotasPorGrupo();
        } else if (seleccion == 3) {
            listarTodasLasNotas();
        }
    }

    private void consultarNotasPorMatricula() {
        Matricula matricula = solicitarMatriculaPrevia();
        if (matricula == null) {
            return;
        }

        String texto = "";
        int encontradas = 0;
        for (int i = 0; i < totalNotas; i++) {
            if (notas[i].getMatricula().getIDMatricula() == matricula.getIDMatricula()) {
                texto += notas[i].mostrarDatos() + "\n-----------------------------\n";
                encontradas++;
            }
        }

        if (encontradas == 0) {
            mostrarError("El estudiante " + matricula.getEstudiante().getNombre()
                    + " aún no tiene notas registradas en este grupo.");
            return;
        }

        double notaPonderada = calcularNotaPonderada(matricula);
        texto += "Nota ponderada acumulada: " + formatear(notaPonderada)
                + "\nEstado: " + EstadoFinal.determinarEstado(notaPonderada);

        JOptionPane.showMessageDialog(
                null,
                texto,
                "Notas de " + matricula.getEstudiante().getNombre(),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void consultarNotasPorEstudiante() {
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

        String texto = "";
        for (int i = 0; i < totalNotas; i++) {
            if (notas[i].getMatricula().getEstudiante().getCarnet() == carnet) {
                texto += notas[i].mostrarDatos() + "\n-----------------------------\n";
            }
        }

        if (texto.isEmpty()) {
            mostrarError("El estudiante " + estudiante.getNombre() + " aún no tiene notas registradas.");
        } else {
            JOptionPane.showMessageDialog(
                    null,
                    texto,
                    "Notas registradas de " + estudiante.getNombre(),
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void consultarNotasPorGrupo() {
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

        String texto = "Grupo " + grupo.getNumerodeGrupo() + " - " + grupo.getMateria().getNombre()
                + " (" + grupo.getCicloLectivo().getNombre() + ")\n\n";
        int encontradas = 0;
        for (int i = 0; i < totalNotas; i++) {
            Nota n = notas[i];
            if (n.getMatricula().getGrupo().getCodigodeGrupo() == codigoGrupo) {
                texto += "ID " + n.getIDNota()
                        + " | " + n.getMatricula().getEstudiante().getCarnet()
                        + " - " + n.getMatricula().getEstudiante().getNombre()
                        + " | " + n.getEvaluacion().getNombre()
                        + " (" + formatear(n.getEvaluacion().getPonderacion()) + "%)"
                        + " | Nota: " + formatear(n.getNotaAlcanzada())
                        + " | Aporte: " + formatear(n.calcularAportePonderado()) + "\n";
                encontradas++;
            }
        }

        if (encontradas == 0) {
            mostrarError("El grupo " + grupo.getNumerodeGrupo() + " aún no tiene notas registradas.");
        } else {
            JOptionPane.showMessageDialog(null, texto, "Notas del grupo", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void listarTodasLasNotas() {
        String lista = "";
        for (int i = 0; i < totalNotas; i++) {
            Nota n = notas[i];
            lista += "ID " + n.getIDNota()
                    + " | " + n.getMatricula().getEstudiante().getNombre()
                    + " | Grupo " + n.getMatricula().getGrupo().getNumerodeGrupo()
                    + " | " + n.getEvaluacion().getNombre()
                    + " | Nota: " + formatear(n.getNotaAlcanzada())
                    + " | Aporte: " + formatear(n.calcularAportePonderado()) + "\n";
        }
        JOptionPane.showMessageDialog(null, lista, "Todas las notas registradas", JOptionPane.INFORMATION_MESSAGE);
    }

    public double calcularNotaPonderada(Matricula matricula) {
        double suma = 0.0;
        for (int i = 0; i < totalNotas; i++) {
            if (notas[i].getMatricula().getIDMatricula() == matricula.getIDMatricula()) {
                suma += notas[i].calcularAportePonderado();
            }
        }
        return redondear(suma);
    }

    private double calcularPonderacionCalificada(Matricula matricula) {
        double suma = 0.0;
        for (int i = 0; i < totalNotas; i++) {
            if (notas[i].getMatricula().getIDMatricula() == matricula.getIDMatricula()) {
                suma += notas[i].getEvaluacion().getPonderacion();
            }
        }
        return redondear(suma);
    }

    public EstadoFinal actualizarEstadoFinal(Matricula matricula) {
        double notaPonderada = calcularNotaPonderada(matricula);
        String estado = EstadoFinal.determinarEstado(notaPonderada);

        int pos = buscarEstadoPorMatricula(matricula.getIDMatricula());
        if (pos != -1) {
            estadosFinales[pos].setNotaFinal(notaPonderada);
            estadosFinales[pos].setEstado(estado);
            return estadosFinales[pos];
        }

        EstadoFinal nuevoEstado = new EstadoFinal(siguienteIdResultado++, notaPonderada, estado, matricula);
        if (totalEstados < CAPACIDAD_ESTADOS) {
            estadosFinales[totalEstados] = nuevoEstado;
            totalEstados++;
        }
        return nuevoEstado;
    }

    public void consultarBoletaEstadoFinal() {
        Matricula matricula = solicitarMatriculaPrevia();
        if (matricula == null) {
            return;
        }

        EstadoFinal estadoFinal = actualizarEstadoFinal(matricula);
        Grupo grupo = matricula.getGrupo();
        Estudiante estudiante = matricula.getEstudiante();

        String boleta = "========== BOLETA DE CALIFICACIONES ==========\n"
                + "ID Resultado: " + estadoFinal.getIDResultado()
                + "  |  ID Matrícula: " + matricula.getIDMatricula() + "\n"
                + "Estudiante: " + estudiante.getCarnet() + " - " + estudiante.getNombre() + "\n"
                + "Carrera: " + (estudiante.getCarreras() != null ? estudiante.getCarreras().getNombre() : "Sin asignar") + "\n"
                + "Materia: " + grupo.getMateria().getCodigo() + " - " + grupo.getMateria().getNombre() + "\n"
                + "Grupo: " + grupo.getNumerodeGrupo() + " (código " + grupo.getCodigodeGrupo() + ")"
                + "  |  Profesor: " + grupo.getProfesor().getNombre() + "\n"
                + "Ciclo lectivo: " + matricula.getCicloLectivo().getNombre() + "\n"
                + "----------------------------------------------\n"
                + "DETALLE DE EVALUACIONES:\n";

        if (grupo.getTotalEvaluaciones() == 0) {
            boleta += "(El grupo aún no tiene evaluaciones definidas)\n";
        } else {
            for (int i = 0; i < grupo.getTotalEvaluaciones(); i++) {
                Evaluacion ev = grupo.getEvaluacion(i);
                Nota nota = buscarNota(matricula.getIDMatricula(), ev.getIDEvaluacion());
                boleta += "- " + ev.getNombre() + " [" + ev.getTipo() + ", "
                        + formatear(ev.getPonderacion()) + "%]: ";
                if (nota != null) {
                    boleta += "Nota " + formatear(nota.getNotaAlcanzada())
                            + " -> Aporte " + formatear(nota.calcularAportePonderado()) + "\n";
                } else {
                    boleta += "Sin registrar -> Aporte 0.0\n";
                }
            }
        }

        double ponderacionDefinida = redondear(grupo.sumaPonderaciones());
        double ponderacionCalificada = calcularPonderacionCalificada(matricula);

        boleta += "----------------------------------------------\n"
                + "Ponderación definida en el grupo: " + formatear(ponderacionDefinida) + "%\n"
                + "Ponderación calificada al estudiante: " + formatear(ponderacionCalificada) + "%\n";

        if (ponderacionCalificada < 100.0 - TOLERANCIA) {
            boleta += "Aviso: El cálculo refleja la nota acumulada (aún no se ha calificado el 100%).\n";
        }

        boleta += "\nNOTA FINAL PONDERADA: " + formatear(estadoFinal.getNotaFinal()) + "\n"
                + "ESTADO FINAL: " + estadoFinal.getEstado().toUpperCase() + "\n"
                + "(Escala: Aprobado >= 70 | Reposición 60-69.99 | Reprobado < 60)";

        JOptionPane.showMessageDialog(null, boleta, "Boleta y Estado Final", JOptionPane.INFORMATION_MESSAGE);
    }

    public void consultarEstadosFinalesGrupo() {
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
        if (grupo.getTotalMatriculas() == 0) {
            mostrarError("El grupo " + grupo.getNumerodeGrupo() + " no tiene estudiantes matriculados.");
            return;
        }

        int aprobados = 0;
        int reposicion = 0;
        int reprobados = 0;

        String reporte = "ESTADOS FINALES - GRUPO " + grupo.getNumerodeGrupo()
                + " (" + grupo.getMateria().getNombre() + ")\n"
                + "Ciclo: " + grupo.getCicloLectivo().getNombre()
                + " | Ponderación definida: " + formatear(grupo.sumaPonderaciones()) + "%\n"
                + "----------------------------------------------\n";

        for (int i = 0; i < grupo.getTotalMatriculas(); i++) {
            Matricula m = grupo.getMatricula(i);
            EstadoFinal ef = actualizarEstadoFinal(m);
            double calificado = calcularPonderacionCalificada(m);

            if ("Aprobado".equals(ef.getEstado())) {
                aprobados++;
            } else if ("Reposición".equals(ef.getEstado())) {
                reposicion++;
            } else {
                reprobados++;
            }

            reporte += m.getEstudiante().getCarnet() + " - " + m.getEstudiante().getNombre()
                    + " | Nota: " + formatear(ef.getNotaFinal())
                    + " (" + formatear(calificado) + "% calif.)"
                    + " | " + ef.getEstado() + "\n";
        }

        reporte += "----------------------------------------------\n"
                + "Resumen: " + aprobados + " Aprobado(s) | "
                + reposicion + " Reposición | "
                + reprobados + " Reprobado(s)";

        JOptionPane.showMessageDialog(null, reporte, "Estados Finales del Grupo", JOptionPane.INFORMATION_MESSAGE);
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    private String formatear(double valor) {
        return String.valueOf(redondear(valor));
    }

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

    private String leerObservacion(String mensaje) {
        String texto = JOptionPane.showInputDialog(null, mensaje, TITULO, JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return null;
        }
        texto = texto.trim();
        return texto.isEmpty() ? "Sin observación" : texto;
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

    private Double leerNota(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto == null) {
                return null;
            }
            try {
                double valor = Double.parseDouble(texto.replace(',', '.').trim());
                if (valor >= NOTA_MINIMA && valor <= NOTA_MAXIMA) {
                    return redondear(valor);
                }
                mostrarError("La nota debe estar entre 0 y 100.");
            } catch (NumberFormatException e) {
                mostrarError("Debe ingresar un número válido entre 0 y 100 (por ejemplo 85 o 92.5).");
            }
        }
    }

    private String leerOpcion(String mensaje, String[] opciones) {
        Object seleccion = JOptionPane.showInputDialog(null, mensaje, TITULO,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        return seleccion == null ? null : seleccion.toString();
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void cancelado() {
        JOptionPane.showMessageDialog(null, "Operación cancelada.", TITULO, JOptionPane.INFORMATION_MESSAGE);
    }
    
    public int getTotalNotas() {
        return totalNotas;
    }

    public Nota obtenerNota(int indice) {
        if (indice >= 0 && indice < totalNotas) {
            return notas[indice];
        }
        return null;
    }
}
