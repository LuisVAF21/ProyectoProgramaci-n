package proyectonotas;

import javax.swing.JOptionPane;

public class ProyectoNotas {

    public static void main(String[] args) {
        GestorCarrerasCiclos gestorCarrerasCiclos = new GestorCarrerasCiclos();
        GestionEstudiante gestionEstudiante = new GestionEstudiante(gestorCarrerasCiclos);
        GestionProfesor gestionProfesor = new GestionProfesor(gestorCarrerasCiclos);
        GestionMateriaGrupo gestionMateriaGrupo = new GestionMateriaGrupo(gestorCarrerasCiclos, gestionProfesor);
        GestionMatricula gestionMatricula = new GestionMatricula(gestionEstudiante, gestionMateriaGrupo);
        GestionEvaluacion gestionEvaluacion = new GestionEvaluacion(gestionMateriaGrupo);
        GestionNotaEstadoFinal gestionNotaEstadoFinal = new GestionNotaEstadoFinal(
                gestionEstudiante, gestionMateriaGrupo, gestionMatricula);

        String[] opciones = {
            "1. Carreras y Ciclos Lectivos",
            "2. Estudiantes",
            "3. Profesores",
            "4. Materias y Grupos",
            "5. Matrículas",
            "6. Evaluaciones",
            "7. Notas y Estado Final",
            "8. Reportes (JTable)",
            "Salir"
        };

        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "SISTEMA DE CONTROL DE NOTAS\nSeleccione el módulo al que desea ingresar:",
                    "Menú Principal",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (opcion) {
                case 0:
                    gestorCarrerasCiclos.ejecutarMenu();
                    break;
                case 1:
                    gestionEstudiante.ejecutarMenuEstudiantes();
                    break;
                case 2:
                    gestionProfesor.ejecutarMenuProfesor();
                    break;
                case 3:
                    gestionMateriaGrupo.ejecutarMenu();
                    break;
                case 4:
                    gestionMatricula.ejecutarMenu();
                    break;
                case 5:
                    gestionEvaluacion.ejecutarMenu();
                    break;
                case 6:
                    gestionNotaEstadoFinal.ejecutarMenu();
                    break;
                case 7:
                    menuReportes(gestionProfesor, gestionEstudiante, gestionMatricula, gestionNotaEstadoFinal);
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 8);
    }

    // Submenú de reportes con JTable.
    // El reporte de estudiantes también se abre desde el menú "2. Estudiantes".
    // Para agregar más reportes: añadir el texto al arreglo, un case nuevo
    // y subir el número de la condición del while (debe ser la posición de "Volver").
    private static void menuReportes(GestionProfesor gestionProfesor,
            GestionEstudiante gestionEstudiante, GestionMatricula gestionMatricula,
            GestionNotaEstadoFinal gestionNotaEstadoFinal) {

        String[] opciones = {
            "Reporte de Matrículas",
            "Reporte de Profesores",
            "Reporte de Notas",
            "Volver"
        };

        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Reportes - Seleccione una opción:",
                    "Reportes (JTable)",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (opcion) {
                case 0:
                    esperarCierre(new JFrameReporteMatriculas(gestionEstudiante, gestionMatricula));
                    break;
                case 1:
                    esperarCierre(new JFrameReporteProfesores(gestionProfesor));
                    break;
                case 2:
                    esperarCierre(new JFrameReporteNotas(gestionNotaEstadoFinal));
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 3);
    }

    // Muestra la ventana y espera a que se cierre antes de volver al menú
    private static void esperarCierre(javax.swing.JFrame ventana) {
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        while (ventana.isDisplayable()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
