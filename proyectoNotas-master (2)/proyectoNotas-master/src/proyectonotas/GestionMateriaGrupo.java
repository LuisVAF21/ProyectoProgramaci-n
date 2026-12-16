/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package proyectonotas;

import javax.swing.JOptionPane;
import java.util.Date;

public class GestionMateriaGrupo {

    private Materia[] materias = new Materia[100];
    private Grupo[] grupos = new Grupo[100];

    private int totalMaterias = 0;
    private int totalGrupos = 0;

    private GestorCarrerasCiclos gestor;
    private GestionProfesor gestionProfesor;

    public GestionMateriaGrupo(GestorCarrerasCiclos gestor,
            GestionProfesor gestionProfesor) {

        this.gestor = gestor;
        this.gestionProfesor = gestionProfesor;
    }

    public void ejecutarMenu() {

        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "GESTIÓN DE MATERIAS Y GRUPOS"
                    + "\n1. Registrar materia"
                    + "\n2. Consultar materia"
                    + "\n3. Abrir grupo"
                    + "\n4. Salir"));

            switch (opcion) {
                case 1:
                    registrarMateria();
                    break;

                case 2:
                    consultarMateria();
                    break;

                case 3:
                    abrirGrupo();
                    break;

                case 4:
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción incorrecta");
            }

        } while (opcion != 4);
    }

    public Materia obtenerMateria(int codigo) {

        for (int i = 0; i < totalMaterias; i++) {
            if (materias[i].getCodigo() == codigo) {
                return materias[i];
            }
        }

        return null;
    }

    public Grupo obtenerGrupo(int codigo) {

        for (int i = 0; i < totalGrupos; i++) {
            if (grupos[i].getCodigodeGrupo() == codigo) {
                return grupos[i];
            }
        }

        return null;
    }

    public void registrarMateria() {

        if (totalMaterias == materias.length) {
            JOptionPane.showMessageDialog(null,
                    "No hay espacio para más materias");
            return;
        }

        int codigo = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite el código de la materia"));

        if (codigo <= 0) {
            JOptionPane.showMessageDialog(null,
                    "El código debe ser mayor a 0");
            return;
        }

        if (obtenerMateria(codigo) != null) {
            JOptionPane.showMessageDialog(null,
                    "El código de la materia ya existe");
            return;
        }

        String nombre = JOptionPane.showInputDialog(
                "Digite el nombre de la materia");

        if (nombre == null || nombre.equals("")) {
            JOptionPane.showMessageDialog(null,
                    "Debe ingresar un nombre");
            return;
        }

        int codigoCarrera = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Digite el código de la carrera"));

        Carrera carrera = gestor.obtenerCarrera(codigoCarrera);

        if (carrera == null) {
            JOptionPane.showMessageDialog(null,
                    "La carrera no existe");
            return;
        }

        materias[totalMaterias] = new Materia(
                codigo, nombre, new Date(), carrera);

        totalMaterias++;

        JOptionPane.showMessageDialog(null,
                "Materia registrada correctamente");
    }

    public void consultarMateria() {

        int codigo = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite el código de la materia"));

        Materia materia = obtenerMateria(codigo);

        if (materia == null) {
            JOptionPane.showMessageDialog(null,
                    "La materia no existe");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Código: " + materia.getCodigo()
                    + "\nNombre: " + materia.getNombre()
                    + "\nCarrera: " + materia.getCarrera().getNombre()
                    + "\nFecha: " + materia.getFecha());
        }
    }

    public void abrirGrupo() {

        if (totalGrupos == grupos.length) {
            JOptionPane.showMessageDialog(null,
                    "No hay espacio para más grupos");
            return;
        }

        int codigo = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite el código del grupo"));

        if (codigo <= 0) {
            JOptionPane.showMessageDialog(null,
                    "El código debe ser mayor a 0");
            return;
        }

        if (obtenerGrupo(codigo) != null) {
            JOptionPane.showMessageDialog(null,
                    "El código del grupo ya existe");
            return;
        }

        int numero = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite el número del grupo"));

        if (numero <= 0) {
            JOptionPane.showMessageDialog(null,
                    "El número de grupo debe ser mayor a 0");
            return;
        }

        int cupo = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite el cupo del grupo"));

        if (cupo <= 0) {
            JOptionPane.showMessageDialog(null,
                    "El cupo debe ser mayor a 0");
            return;
        }

        int codigoMateria = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Digite el código de la materia"));

        Materia materia = obtenerMateria(codigoMateria);

        if (materia == null) {
            JOptionPane.showMessageDialog(null,
                    "La materia no existe");
            return;
        }

        int cedula = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite la cédula del profesor"));

        Profesor profesor =
                gestionProfesor.obtenerProfesorPorCedula(cedula);

        if (profesor == null) {
            JOptionPane.showMessageDialog(null,
                    "El profesor no existe");
            return;
        }

        int idCiclo = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite el ID del ciclo lectivo"));

        CicloLectivo ciclo = gestor.obtenerCiclo(idCiclo);

        if (ciclo == null) {
            JOptionPane.showMessageDialog(null,
                    "El ciclo lectivo no existe");
            return;
        }

        if (!ciclo.getEstado().equals("Activo")) {
            JOptionPane.showMessageDialog(null,
                    "El ciclo lectivo no está activo");
            return;
        }

        String dia = JOptionPane.showInputDialog(
                "Digite el día del grupo");

        String horaInicio = JOptionPane.showInputDialog(
                "Digite la hora de inicio");

        String horaFin = JOptionPane.showInputDialog(
                "Digite la hora de finalización");

        if (dia == null || horaInicio == null || horaFin == null) {
            return;
        }

        if (dia.equals("") || horaInicio.equals("")
                || horaFin.equals("")) {
            JOptionPane.showMessageDialog(null,
                    "Debe completar todos los datos del horario");
            return;
        }

        grupos[totalGrupos] = new Grupo(
                codigo, numero, dia, horaInicio,
                horaFin, cupo, materia, profesor, ciclo);

        totalGrupos++;

        JOptionPane.showMessageDialog(null,
                "Grupo abierto correctamente");
    }
}