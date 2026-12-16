package proyectonotas;

/**
 * Ashley Carrillo C
 * Requerimientos funcionales:
 *  - Registro y consulta de Profesor
 */

import javax.swing.JOptionPane;

public class GestionProfesor {

    private static final String TITULO = "Sistema de Control de Notas";
    private static final int CAPACIDAD = 100;

    private Profesor[] profesores = new Profesor[CAPACIDAD];
    private int totalProfesores = 0;

    private GestorCarrerasCiclos gestorCarrerasCiclos;

    public GestionProfesor(GestorCarrerasCiclos gestorCarrerasCiclos) {
        this.gestorCarrerasCiclos = gestorCarrerasCiclos;
    }
    
        // -------------------- M E N U ---------------------- // 
    public void ejecutarMenuProfesor() {
        String[] opciones = {
            "Registrar Profesor",
            "Consultar Profesor",
            "Listar Profesor",
            "Volver"
        };
        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                null,
                "Gestión de Profesor - Seleccione una opción:",
                TITULO,
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
            );
            switch (opcion) {
                case 0:
                    registrarProfesor();
                    break;
                case 1:
                    consultarProfesor();
                    break;
                case 2:
                    listarProfesores();
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 3);
    }
    // --------------------------------------------------- // 

    public int buscarPorCedula(int cedula) {
        for (int i = 0; i < totalProfesores; i++) {
            if (profesores[i].getCedula() == cedula) {
                return i;
            }
        }
        return -1;
    }

    /** Útil para que Grupo obtenga el profesor por cédula. */
    public Profesor obtenerProfesorPorCedula(int cedula) {
        int pos = buscarPorCedula(cedula);
        return pos == -1 ? null : profesores[pos];
    }
    
    public int getTotalProfesores() {
    return totalProfesores;
}

public Profesor obtenerProfesorEnPosicion(int indice) {
    if (indice < 0 || indice >= totalProfesores) {
        return null;
    }
    return profesores[indice];
}

    /** Valida que la carrera asignada a un estudiante exista en GestorCarrerasCiclos. */
    public boolean validarCarreraEstudiante(int codigoCarrera) {
        if (gestorCarrerasCiclos == null) {
            return false;
        }
        return gestorCarrerasCiclos.obtenerCarrera(codigoCarrera) != null;
    }

    public boolean registrarProfesor() {
        if (totalProfesores == CAPACIDAD) {
            mostrarError("No hay espacio para más profesores.");
            return false;
        }

        Integer cedula = leerEnteroPositivo("Cédula del profesor (número mayor a 0):");
        if (cedula == null) {
            cancelado();
            return false;
        }
        if (buscarPorCedula(cedula) != -1) {
            mostrarError("Ya existe un profesor registrado con la cédula " + cedula + ".");
            return false;
        }

        String nombre = leerTexto("Nombre completo del profesor:");
        if (nombre == null) {
            cancelado();
            return false;
        }

        String especialidad = leerTexto("Especialidad del profesor:");
        if (especialidad == null) {
            cancelado();
            return false;
        }

        profesores[totalProfesores] = new Profesor(cedula, nombre, especialidad);
        totalProfesores++;

        JOptionPane.showMessageDialog(
                null,
                "Profesor registrado correctamente.\n\n" + formatearProfesor(profesores[totalProfesores - 1]),
                TITULO,
                JOptionPane.INFORMATION_MESSAGE
        );
        return true;
    }

    public void consultarProfesor() {
        if (totalProfesores == 0) {
            mostrarError("Aún no hay profesores registrados.");
            return;
        }

        String[] opciones = {"Buscar por cédula", "Listar todos"};
        int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione cómo desea consultar:",
                "Consulta de profesores",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion == 0) {
            Integer cedula = leerEnteroPositivo("Cédula del profesor a consultar:");
            if (cedula == null) {
                cancelado();
                return;
            }
            int pos = buscarPorCedula(cedula);
            if (pos == -1) {
                mostrarError("No existe un profesor con la cédula " + cedula + ".");
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        formatearProfesor(profesores[pos]),
                        "Datos del profesor",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } else if (seleccion == 1) {
            String lista = "";
            for (int i = 0; i < totalProfesores; i++) {
                lista += formatearProfesor(profesores[i]) + "\n-----------------------------\n";
            }
            JOptionPane.showMessageDialog(null, lista, "Profesores registrados", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    public void listarProfesores() {
        if (totalProfesores == 0) {
            mostrarError("Aún no hay profesores registrados.");
            return;
        }
        String lista = "";
        for (int i = 0; i < totalProfesores; i++) {
            lista += formatearProfesor(profesores[i]) + "\n-----------------------------\n";
        }
        JOptionPane.showMessageDialog(null, lista, "Profesores registrados", JOptionPane.INFORMATION_MESSAGE);
    }

    private String formatearProfesor(Profesor p) {
        return "Cédula: " + p.getCedula()
                + "\nNombre: " + p.getNombre()
                + "\nEspecialidad: " + p.getEspecialidad();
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

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void cancelado() {
        JOptionPane.showMessageDialog(null, "Operación cancelada.", TITULO, JOptionPane.INFORMATION_MESSAGE);
    }
}