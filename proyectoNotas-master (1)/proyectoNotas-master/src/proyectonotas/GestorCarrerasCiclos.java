package proyectonotas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JOptionPane;

/**
 * Requerimientos funcionales:
 *  - Registro y consulta de Carreras
 *  - Registro y consulta de Ciclos Lectivos
 */
public class GestorCarrerasCiclos {

    private static final String TITULO = "Sistema de Control de Notas";
    private static final int CAPACIDAD = 100;
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Carrera[] carreras = new Carrera[CAPACIDAD];
    private int totalCarreras = 0;

    private CicloLectivo[] ciclos = new CicloLectivo[CAPACIDAD];
    private int totalCiclos = 0;

    // ------------------------------------------------------------------
    // MENÚ
    // ------------------------------------------------------------------
    public void ejecutarMenu() {
        String[] opciones = {
            "Registrar carrera", "Consultar carrera", "Listar carreras",
            "Registrar ciclo lectivo", "Consultar ciclo lectivo", "Listar ciclos lectivos",
            "Salir"
        };
        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione una opción:", TITULO,
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
            switch (opcion) {
                case 0: registrarCarrera(); break;
                case 1: consultarCarrera(); break;
                case 2: listarCarreras(); break;
                case 3: registrarCiclo(); break;
                case 4: consultarCiclo(); break;
                case 5: listarCiclos(); break;
                default: break; // Salir o cerrar la ventana
            }
        } while (opcion >= 0 && opcion != 6);
    }

    // ------------------------------------------------------------------
    // CARRERAS
    // ------------------------------------------------------------------
    public void registrarCarrera() {
        if (totalCarreras == CAPACIDAD) {
            mostrarError("No hay espacio para más carreras.");
            return;
        }

        Integer codigo = leerEntero("Código de la carrera (número mayor a 0):", 1);
        if (codigo == null) { cancelado(); return; }
        if (buscarCarrera(codigo) != -1) {
            mostrarError("Ya existe una carrera con el código " + codigo + ".");
            return;
        }

        String nombre = leerTexto("Nombre de la carrera:");
        if (nombre == null) { cancelado(); return; }

        String grado = leerOpcion("Grado académico:",
                new String[]{"Diplomado", "Bachillerato", "Licenciatura", "Maestría"});
        if (grado == null) { cancelado(); return; }

        Integer duracion = leerEntero("Duración en ciclos (mayor a 0):", 1);
        if (duracion == null) { cancelado(); return; }

        Integer creditos = leerEntero("Total de créditos (mayor a 0):", 1);
        if (creditos == null) { cancelado(); return; }

        String modalidad = leerOpcion("Modalidad:", new String[]{"Presencial", "Virtual", "Bimodal"});
        if (modalidad == null) { cancelado(); return; }

        String estado = leerOpcion("Estado:", new String[]{"Activa", "Inactiva"});
        if (estado == null) { cancelado(); return; }

        carreras[totalCarreras] = new Carrera(codigo, nombre, grado, duracion, creditos, modalidad, estado);
        totalCarreras++;
        JOptionPane.showMessageDialog(null, "Carrera registrada correctamente.", TITULO,
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void consultarCarrera() {
        if (totalCarreras == 0) {
            mostrarError("Aún no hay carreras registradas.");
            return;
        }
        Integer codigo = leerEntero("Código de la carrera a consultar:", 1);
        if (codigo == null) { cancelado(); return; }

        int pos = buscarCarrera(codigo);
        if (pos == -1) {
            mostrarError("No existe una carrera con el código " + codigo + ".");
        } else {
            JOptionPane.showMessageDialog(null, carreras[pos].mostrarDatos(), "Datos de la carrera",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void listarCarreras() {
        if (totalCarreras == 0) {
            mostrarError("Aún no hay carreras registradas.");
            return;
        }
        String lista = "";
        for (int i = 0; i < totalCarreras; i++) {
            lista += carreras[i].getCodigo() + " - " + carreras[i].getNombre()
                    + " (" + carreras[i].getTotalCreditos() + " créditos, "
                    + carreras[i].getEstado() + ")\n";
        }
        JOptionPane.showMessageDialog(null, lista, "Carreras registradas", JOptionPane.INFORMATION_MESSAGE);
    }

    private int buscarCarrera(int codigo) {
        for (int i = 0; i < totalCarreras; i++) {
            if (carreras[i].getCodigo() == codigo) {
                return i;
            }
        }
        return -1;
    }

    /** Útil para que otras clases (Materia, Estudiante) obtengan la carrera por código. */
    public Carrera obtenerCarrera(int codigo) {
        int pos = buscarCarrera(codigo);
        return pos == -1 ? null : carreras[pos];
    }

    // ------------------------------------------------------------------
    // CICLOS LECTIVOS
    // ------------------------------------------------------------------
    public void registrarCiclo() {
        if (totalCiclos == CAPACIDAD) {
            mostrarError("No hay espacio para más ciclos lectivos.");
            return;
        }

        Integer id = leerEntero("ID del ciclo lectivo (número mayor a 0):", 1);
        if (id == null) { cancelado(); return; }
        if (buscarCiclo(id) != -1) {
            mostrarError("Ya existe un ciclo lectivo con el ID " + id + ".");
            return;
        }

        Integer anio = leerEntero("Año (por ejemplo 2026):", 2000);
        if (anio == null) { cancelado(); return; }

        String periodo = leerOpcion("Período:", new String[]{"I Ciclo", "II Ciclo", "III Ciclo"});
        if (periodo == null) { cancelado(); return; }

        String nombre = leerTexto("Nombre del ciclo (por ejemplo III Ciclo 2026):");
        if (nombre == null) { cancelado(); return; }

        LocalDate inicio = leerFecha("Fecha de inicio (dd/mm/aaaa):");
        if (inicio == null) { cancelado(); return; }

        LocalDate fin = null;
        while (fin == null) {
            fin = leerFecha("Fecha final (dd/mm/aaaa):");
            if (fin == null) { cancelado(); return; }
            if (!fin.isAfter(inicio)) {
                mostrarError("La fecha final debe ser posterior a la fecha de inicio.");
                fin = null;
            }
        }

        String estado = leerOpcion("Estado:", new String[]{"Activo", "Finalizado", "Programado"});
        if (estado == null) { cancelado(); return; }

        ciclos[totalCiclos] = new CicloLectivo(id, anio, periodo, nombre, inicio, fin, estado);
        totalCiclos++;
        JOptionPane.showMessageDialog(null, "Ciclo lectivo registrado correctamente.", TITULO,
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void consultarCiclo() {
        if (totalCiclos == 0) {
            mostrarError("Aún no hay ciclos lectivos registrados.");
            return;
        }
        Integer id = leerEntero("ID del ciclo lectivo a consultar:", 1);
        if (id == null) { cancelado(); return; }

        int pos = buscarCiclo(id);
        if (pos == -1) {
            mostrarError("No existe un ciclo lectivo con el ID " + id + ".");
        } else {
            JOptionPane.showMessageDialog(null, ciclos[pos].mostrarDatos(), "Datos del ciclo lectivo",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void listarCiclos() {
        if (totalCiclos == 0) {
            mostrarError("Aún no hay ciclos lectivos registrados.");
            return;
        }
        String lista = "";
        for (int i = 0; i < totalCiclos; i++) {
            lista += ciclos[i].getIdCiclo() + " - " + ciclos[i].getNombre()
                    + " (" + ciclos[i].getAnio() + ", " + ciclos[i].getEstado() + ")\n";
        }
        JOptionPane.showMessageDialog(null, lista, "Ciclos lectivos registrados",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private int buscarCiclo(int id) {
        for (int i = 0; i < totalCiclos; i++) {
            if (ciclos[i].getIdCiclo() == id) {
                return i;
            }
        }
        return -1;
    }

    /** Útil para que Matrícula obtenga el ciclo por ID. */
    public CicloLectivo obtenerCiclo(int id) {
        int pos = buscarCiclo(id);
        return pos == -1 ? null : ciclos[pos];
    }

    // ------------------------------------------------------------------
    // LECTURA Y VALIDACIÓN DE DATOS (devuelven null si el usuario cancela)
    // ------------------------------------------------------------------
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

    private Integer leerEntero(String mensaje, int minimo) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto == null) {
                return null;
            }
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= minimo) {
                    return valor;
                }
                mostrarError("El valor debe ser mayor o igual a " + minimo + ".");
            } catch (NumberFormatException e) {
                mostrarError("Debe ingresar un número entero válido.");
            }
        }
    }

    private String leerOpcion(String mensaje, String[] opciones) {
        Object seleccion = JOptionPane.showInputDialog(null, mensaje, TITULO,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        return seleccion == null ? null : seleccion.toString();
    }

    private LocalDate leerFecha(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto == null) {
                return null;
            }
            try {
                return LocalDate.parse(texto, FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                mostrarError("Fecha inválida. Use el formato dd/mm/aaaa (por ejemplo 15/09/2026).");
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

