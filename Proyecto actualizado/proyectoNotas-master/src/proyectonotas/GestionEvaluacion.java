package proyectonotas;

/**
 * Requerimientos funcionales:
 *  - Definición de evaluaciones por grupo (la suma de ponderaciones no puede superar el 100%)
 *  - Consulta de evaluaciones de un grupo
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JOptionPane;

public class GestionEvaluacion {

    private static final String TITULO = "Sistema de Control de Notas";
    private static final int CAPACIDAD = 500;
    private static final double TOTAL_PERMITIDO = 100.0;
    private static final double TOLERANCIA = 0.0001; // evita errores de redondeo con decimales
    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Evaluacion[] evaluaciones = new Evaluacion[CAPACIDAD];
    private int totalEvaluaciones = 0;

    private GestionMateriaGrupo gestionMateriaGrupo;

    public GestionEvaluacion(GestionMateriaGrupo gestionMateriaGrupo) {
        this.gestionMateriaGrupo = gestionMateriaGrupo;
    }

    // -------------------- M E N U ---------------------- //
    public void ejecutarMenu() {
        String[] opciones = {
            "Definir evaluación de un grupo",
            "Consultar evaluaciones de un grupo",
            "Volver"
        };
        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Gestión de Evaluaciones - Seleccione una opción:",
                    TITULO,
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );
            switch (opcion) {
                case 0:
                    definirEvaluacion();
                    break;
                case 1:
                    consultarEvaluacionesGrupo();
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 2);
    }
    // --------------------------------------------------- //

    private int buscarPorId(int id) {
        for (int i = 0; i < totalEvaluaciones; i++) {
            if (evaluaciones[i].getIDEvaluacion() == id) {
                return i;
            }
        }
        return -1;
    }

    private boolean nombreRepetidoEnGrupo(Grupo grupo, String nombre) {
        for (int i = 0; i < grupo.getTotalEvaluaciones(); i++) {
            if (grupo.getEvaluacion(i).getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    public boolean definirEvaluacion() {
        if (totalEvaluaciones == CAPACIDAD) {
            mostrarError("No hay espacio para más evaluaciones.");
            return false;
        }

        Integer codigoGrupo = leerEnteroPositivo("Código del grupo al que se le definirá la evaluación:");
        if (codigoGrupo == null) {
            cancelado();
            return false;
        }
        Grupo grupo = gestionMateriaGrupo.obtenerGrupo(codigoGrupo);
        if (grupo == null) {
            mostrarError("No existe un grupo con el código " + codigoGrupo + ".");
            return false;
        }

        double disponible = TOTAL_PERMITIDO - grupo.sumaPonderaciones();
        if (disponible <= TOLERANCIA) {
            mostrarError("El grupo " + grupo.getNumerodeGrupo()
                    + " ya tiene asignado el 100% de ponderación. No se pueden agregar más evaluaciones.");
            return false;
        }
        JOptionPane.showMessageDialog(null,
                "Grupo " + grupo.getNumerodeGrupo() + " - " + grupo.getMateria().getNombre()
                + "\nPonderación asignada: " + formatear(grupo.sumaPonderaciones()) + "%"
                + "\nPonderación disponible: " + formatear(disponible) + "%",
                TITULO, JOptionPane.INFORMATION_MESSAGE);

        Integer id = leerEnteroPositivo("ID de la evaluación (número mayor a 0):");
        if (id == null) {
            cancelado();
            return false;
        }
        if (buscarPorId(id) != -1) {
            mostrarError("Ya existe una evaluación con el ID " + id + ".");
            return false;
        }

        String nombre = leerTexto("Nombre de la evaluación (por ejemplo Examen I):");
        if (nombre == null) {
            cancelado();
            return false;
        }
        if (nombreRepetidoEnGrupo(grupo, nombre)) {
            mostrarError("El grupo ya tiene una evaluación llamada \"" + nombre + "\".");
            return false;
        }

        String tipo = leerOpcion("Tipo de evaluación:",
                new String[]{"Examen", "Quiz", "Tarea", "Proyecto", "Laboratorio", "Otro"});
        if (tipo == null) {
            cancelado();
            return false;
        }

        Double ponderacion = null;
        while (ponderacion == null) {
            Double valor = leerPonderacion("Ponderación en % (disponible: " + formatear(disponible) + "%):");
            if (valor == null) {
                cancelado();
                return false;
            }
            if (grupo.sumaPonderaciones() + valor > TOTAL_PERMITIDO + TOLERANCIA) {
                mostrarError("La suma de ponderaciones del grupo superaría el 100%.\n"
                        + "Asignado: " + formatear(grupo.sumaPonderaciones()) + "%  |  Disponible: "
                        + formatear(TOTAL_PERMITIDO - grupo.sumaPonderaciones()) + "%");
            } else {
                ponderacion = valor;
            }
        }

        LocalDate fecha = leerFecha("Fecha de la evaluación (dd/mm/aaaa):");
        if (fecha == null) {
            cancelado();
            return false;
        }

        String obligatoria = leerOpcion("¿La evaluación es obligatoria?", new String[]{"Sí", "No"});
        if (obligatoria == null) {
            cancelado();
            return false;
        }

        Evaluacion evaluacion = new Evaluacion(id, nombre, tipo, ponderacion, fecha,
                obligatoria.equals("Sí"), grupo);
        evaluaciones[totalEvaluaciones] = evaluacion;
        totalEvaluaciones++;
        grupo.agregarEvaluacion(evaluacion);

        JOptionPane.showMessageDialog(null,
                "Evaluación definida correctamente.\n\n" + evaluacion.mostrarDatos()
                + "\n\nPonderación total del grupo: " + formatear(grupo.sumaPonderaciones()) + "%"
                + "\nPonderación disponible: " + formatear(TOTAL_PERMITIDO - grupo.sumaPonderaciones()) + "%",
                TITULO, JOptionPane.INFORMATION_MESSAGE);
        return true;
    }

    public void consultarEvaluacionesGrupo() {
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
        if (grupo.getTotalEvaluaciones() == 0) {
            mostrarError("El grupo " + grupo.getNumerodeGrupo() + " aún no tiene evaluaciones definidas.");
            return;
        }
        String texto = "Grupo " + grupo.getNumerodeGrupo() + " - " + grupo.getMateria().getNombre()
                + " (" + grupo.getCicloLectivo().getNombre() + ")\n\n";
        for (int i = 0; i < grupo.getTotalEvaluaciones(); i++) {
            texto += grupo.getEvaluacion(i).mostrarDatos() + "\n-----------------------------\n";
        }
        texto += "Ponderación total: " + formatear(grupo.sumaPonderaciones()) + "%"
                + "\nPonderación disponible: " + formatear(TOTAL_PERMITIDO - grupo.sumaPonderaciones()) + "%";
        JOptionPane.showMessageDialog(null, texto, "Evaluaciones del grupo", JOptionPane.INFORMATION_MESSAGE);
    }

    private String formatear(double valor) {
        return String.valueOf(Math.round(valor * 100.0) / 100.0);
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

    private Double leerPonderacion(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto == null) {
                return null;
            }
            try {
                double valor = Double.parseDouble(texto.replace(',', '.').replace("%", "").trim());
                if (valor > 0 && valor <= TOTAL_PERMITIDO) {
                    return valor;
                }
                mostrarError("La ponderación debe ser mayor que 0 y no puede superar 100.");
            } catch (NumberFormatException e) {
                mostrarError("Debe ingresar un número válido (por ejemplo 25 o 12.5).");
            }
        }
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
}

