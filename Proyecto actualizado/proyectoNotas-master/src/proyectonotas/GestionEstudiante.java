package proyectonotas;

/**
 * Ashley Carrillo C Requerimientos funcionales: - Registro y consulta de
 * Estudiante
 */
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class GestionEstudiante {

    private static final String TITULO = "Sistema de Control de Notas";
    private static final int CAPACIDAD = 100;

    private Estudiante[] estudiantes = new Estudiante[CAPACIDAD];
    private int totalEstudiantes = 0;

    private GestorCarrerasCiclos gestorCarrerasCiclos;
    private final SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

    public GestionEstudiante(GestorCarrerasCiclos gestorCarrerasCiclos) {
        this.gestorCarrerasCiclos = gestorCarrerasCiclos;
        this.formatoFecha.setLenient(false);
    }

    // -------------------- M E N U ---------------------- // 
    public void ejecutarMenuEstudiantes() {
        String[] opciones = {
            "Registrar estudiante",
            "Consultar estudiante",
            "Listar estudiantes",
            "Reporte de estudiantes",
            "Volver"
        };
        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Gestión de Estudiantes - Seleccione una opción:",
                    TITULO,
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );
            switch (opcion) {
                case 0:
                    registrarEstudiante();
                    break;
                case 1:
                    consultarEstudiante();
                    break;
                case 2:
                    listarEstudiantes();
                    break;
                case 3:
                    // Se consulta la documentación oficial de Java (Oracle)
                    // para evitar que el menú reaparezca antes de cerrar el reporte.
                    // Fuente:
                    // https://docs.oracle.com/javase/8/docs/api/javax/swing/JOptionPane.html
                    JFrameReporteEstudiantes reporte
                            = new JFrameReporteEstudiantes(this);
                    JOptionPane.showOptionDialog(null,
                            reporte.getContentPane(),
                            "Reporte de estudiantes",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.PLAIN_MESSAGE,
                            null,
                            new String[]{"Regresar"},
                            "Regresar");
                    reporte.dispose();
                    break;
                default:
                    break;

            }
        } while (opcion >= 0 && opcion != 4);
    }
    // --------------------------------------------------- // 

    public int buscarPorCarnet(int carnet) {
        for (int i = 0; i < totalEstudiantes; i++) {
            if (estudiantes[i].getCarnet() == carnet) {
                return i;
            }
        }
        return -1;
    }

    public int buscarPorCedula(int cedula) {
        for (int i = 0; i < totalEstudiantes; i++) {
            if (estudiantes[i].getCedula() == cedula) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Útil para que Matrícula obtenga el estudiante por carné.
     */
    public Estudiante obtenerEstudiantePorCarnet(int carnet) {
        int pos = buscarPorCarnet(carnet);
        return pos == -1 ? null : estudiantes[pos];
    }

    /**
     * Cantidad de estudiantes registrados (la usa el reporte JTable).
     */
    public int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    /**
     * Devuelve el estudiante en una posición del arreglo (la usa el reporte JTable).
     */
    public Estudiante obtenerEstudiante(int indice) {
        if (indice < 0 || indice >= totalEstudiantes) {
            return null;
        }
        return estudiantes[indice];
    }

    public boolean registrarEstudiante() {
        if (totalEstudiantes == CAPACIDAD) {
            mostrarError("No hay espacio para más estudiantes.");
            return false;
        }

        if (gestorCarrerasCiclos == null) {
            mostrarError("No se ha conectado el gestor de carreras.");
            return false;
        }

        Integer carnet = leerEnteroPositivo("Carné del estudiante (número mayor a 0):");
        if (carnet == null) {
            cancelado();
            return false;
        }
        if (buscarPorCarnet(carnet) != -1) {
            mostrarError("Ya existe un estudiante registrado con el carné " + carnet + ".");
            return false;
        }

        Integer cedula = leerEnteroPositivo("Cédula del estudiante (número mayor a 0):");
        if (cedula == null) {
            cancelado();
            return false;
        }
        if (buscarPorCedula(cedula) != -1) {
            mostrarError("Ya existe un estudiante registrado con la cédula " + cedula + ".");
            return false;
        }

        String nombre = leerTexto("Nombre completo del estudiante:");
        if (nombre == null) {
            cancelado();
            return false;
        }

        String correo = leerTexto("Correo electrónico:");
        if (correo == null) {
            cancelado();
            return false;
        }

        String telefono = leerTexto("Teléfono:");
        if (telefono == null) {
            cancelado();
            return false;
        }

        Date fechaNacimiento = leerFecha("Fecha de nacimiento (dd/mm/aaaa):");
        if (fechaNacimiento == null) {
            cancelado();
            return false;
        }

        Integer codigoCarrera = leerEnteroPositivo("Código de la carrera a asignar (debe existir):");
        if (codigoCarrera == null) {
            cancelado();
            return false;
        }

        Carrera carreraAsignada = gestorCarrerasCiclos.obtenerCarrera(codigoCarrera);
        if (carreraAsignada == null) {
            mostrarError("La carrera con código " + codigoCarrera + " no existe. Registre primero la carrera.");
            return false;
        }

        estudiantes[totalEstudiantes] = new Estudiante(
                carnet, cedula, nombre, correo, telefono, fechaNacimiento, carreraAsignada
        );
        totalEstudiantes++;

        JOptionPane.showMessageDialog(
                null,
                "Estudiante registrado correctamente.\n\n" + formatearEstudiante(estudiantes[totalEstudiantes - 1]),
                TITULO,
                JOptionPane.INFORMATION_MESSAGE
        );
        return true;
    }

    public void consultarEstudiante() {
        if (totalEstudiantes == 0) {
            mostrarError("Aún no hay estudiantes registrados.");
            return;
        }

        String[] opciones = {"Buscar por carné", "Buscar por cédula", "Listar todos"};
        int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione cómo desea consultar:",
                "Consulta de estudiantes",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == 0) {
            Integer carnet = leerEnteroPositivo("Carné del estudiante a consultar:");
            if (carnet == null) {
                cancelado();
                return;
            }
            int pos = buscarPorCarnet(carnet);
            if (pos == -1) {
                mostrarError("No existe un estudiante con el carné " + carnet + ".");
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        formatearEstudiante(estudiantes[pos]),
                        "Datos del estudiante",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } else if (seleccion == 1) {
            Integer cedula = leerEnteroPositivo("Cédula del estudiante a consultar:");
            if (cedula == null) {
                cancelado();
                return;
            }
            int pos = buscarPorCedula(cedula);
            if (pos == -1) {
                mostrarError("No existe un estudiante con la cédula " + cedula + ".");
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        formatearEstudiante(estudiantes[pos]),
                        "Datos del estudiante",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } else if (seleccion == 2) {
            String lista = "";
            for (int i = 0; i < totalEstudiantes; i++) {
                lista += formatearEstudiante(estudiantes[i]) + "\n-----------------------------\n";
            }
            JOptionPane.showMessageDialog(null, lista, "Estudiantes registrados", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void listarEstudiantes() {
        if (totalEstudiantes == 0) {
            mostrarError("Aún no hay estudiantes registrados.");
            return;
        }
        String lista = "";
        for (int i = 0; i < totalEstudiantes; i++) {
            lista += formatearEstudiante(estudiantes[i]) + "\n-----------------------------\n";
        }
        JOptionPane.showMessageDialog(null, lista, "Estudiantes registrados", JOptionPane.INFORMATION_MESSAGE);
    }

    private String formatearEstudiante(Estudiante e) {
        String fechaTexto = (e.getFechadeNacimiento() != null)
                ? formatoFecha.format(e.getFechadeNacimiento())
                : "No registrada";

        Carrera c = e.getCarreras();
        String infoCarrera = (c != null)
                ? c.getCodigo() + " - " + c.getNombre() + " (" + c.getEstado() + ")"
                : "Sin asignar";

        return "Carné: " + e.getCarnet()
                + "\nCédula: " + e.getCedula()
                + "\nNombre: " + e.getNombre()
                + "\nCorreo: " + e.getCorreo()
                + "\nTeléfono: " + e.getTelefono()
                + "\nFecha de nacimiento: " + fechaTexto
                + "\nCarrera: " + infoCarrera;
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

    private Date leerFecha(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (texto == null) {
                return null;
            }
            try {
                return formatoFecha.parse(texto);
            } catch (ParseException e) {
                mostrarError("Fecha inválida. Use el formato dd/mm/aaaa (por ejemplo 11/05/2006).");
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
