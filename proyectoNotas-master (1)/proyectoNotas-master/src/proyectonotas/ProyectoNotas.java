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
            "8. Reporte Matrículas (JTable)",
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
                    JFrameReporteMatriculas ventanaReporte = new JFrameReporteMatriculas(gestionEstudiante, gestionMatricula);
                    ventanaReporte.setVisible(true);
                    while (ventanaReporte.isDisplayable()) {
                        try {
                            Thread.sleep(100);
                        } catch (InterruptedException ex) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 8);
    }
}
