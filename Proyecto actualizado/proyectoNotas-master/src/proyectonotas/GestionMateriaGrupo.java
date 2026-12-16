package proyectonotas;

import java.util.Date;
import javax.swing.JOptionPane;

public class GestionMateriaGrupo {

    
    private static final String TITULO = "Sistema de Control de Notas";
   

    private Materia[] materias = new Materia[100];
    private Grupo[] grupos = new Grupo[100];

    private int totalMaterias = 0;
    private int totalGrupos = 0;

    private GestorCarrerasCiclos gestor;
    private GestionProfesor gestionProfesor;

    public GestionMateriaGrupo(GestorCarrerasCiclos gestor, GestionProfesor gestionProfesor) {
        this.gestor = gestor;
        this.gestionProfesor = gestionProfesor;
    }

    public void ejecutarMenu() {
        
        String[] opciones = {
            "Registrar materia",
            "Consultar materia",
            "Abrir grupo",
            "Consultar grupo",
            "Volver"
        };
        int opcion;
        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Gestión de Materias y Grupos - Seleccione una opción:",
                    TITULO,
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (opcion) {
                case 0:
                    registrarMateria();
                    break;
                case 1:
                    consultarMateria();
                    break;
                case 2:
                    abrirGrupo();
                    break;
                case 3:
                    consultarGrupo();
                    break;
                default:
                    break;
            }
        } while (opcion >= 0 && opcion != 4);
       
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
            mostrarError("No hay espacio para más materias.");
            return;
        }

        // ERROR CORREGIDO POR IA, Reemplazo de Integer.parseInt(showInputDialog) directo por leerEnteroPositivo/leerTexto
        Integer codigo = leerEnteroPositivo("Digite el código de la materia (mayor a 0):");
        if (codigo == null) { cancelado(); return; }
        if (obtenerMateria(codigo) != null) {
            mostrarError("El código de la materia ya existe.");
            return;
        }

        String nombre = leerTexto("Digite el nombre de la materia:");
        if (nombre == null) { cancelado(); return; }

        Integer codigoCarrera = leerEnteroPositivo("Digite el código de la carrera:");
        if (codigoCarrera == null) { cancelado(); return; }
        

        Carrera carrera = gestor.obtenerCarrera(codigoCarrera);
        if (carrera == null) {
            mostrarError("La carrera con código " + codigoCarrera + " no existe.");
            return;
        }

        materias[totalMaterias] = new Materia(codigo, nombre, new Date(), carrera);
        totalMaterias++;

        JOptionPane.showMessageDialog(null, "Materia registrada correctamente.", TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    public void consultarMateria() {
        if (totalMaterias == 0) {
            mostrarError("Aún no hay materias registradas.");
            return;
        }

       
        Integer codigo = leerEnteroPositivo("Digite el código de la materia a consultar:");
        if (codigo == null) { cancelado(); return; }
      

        Materia materia = obtenerMateria(codigo);
        if (materia == null) {
            mostrarError("La materia no existe.");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Código: " + materia.getCodigo()
                    + "\nNombre: " + materia.getNombre()
                    + "\nCarrera: " + materia.getCarrera().getNombre()
                    + "\nFecha: " + materia.getFecha(),
                    "Datos de la Materia",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void abrirGrupo() {
        if (totalGrupos == grupos.length) {
            mostrarError("No hay espacio para más grupos.");
            return;
        }

        
        Integer codigo = leerEnteroPositivo("Digite el código del grupo (mayor a 0):");
        if (codigo == null) { cancelado(); return; }
        if (obtenerGrupo(codigo) != null) {
            mostrarError("El código del grupo ya existe.");
            return;
        }

        Integer numero = leerEnteroPositivo("Digite el número del grupo (mayor a 0):");
        if (numero == null) { cancelado(); return; }

        Integer cupo = leerEnteroPositivo("Digite el cupo del grupo (mayor a 0):");
        if (cupo == null) { cancelado(); return; }

        Integer codigoMateria = leerEnteroPositivo("Digite el código de la materia:");
        if (codigoMateria == null) { cancelado(); return; }
        Materia materia = obtenerMateria(codigoMateria);
        if (materia == null) {
            mostrarError("La materia no existe.");
            return;
        }

        Integer cedula = leerEnteroPositivo("Digite la cédula del profesor:");
        if (cedula == null) { cancelado(); return; }
        Profesor profesor = gestionProfesor.obtenerProfesorPorCedula(cedula);
        if (profesor == null) {
            mostrarError("El profesor no existe.");
            return;
        }

        Integer idCiclo = leerEnteroPositivo("Digite el ID del ciclo lectivo:");
        if (idCiclo == null) { cancelado(); return; }
        CicloLectivo ciclo = gestor.obtenerCiclo(idCiclo);
        if (ciclo == null) {
            mostrarError("El ciclo lectivo no existe.");
            return;
        }
        if (!"Activo".equalsIgnoreCase(ciclo.getEstado())) {
            mostrarError("El ciclo lectivo no está activo.");
            return;
        }

        String dia = leerTexto("Digite el día del grupo (ej. Lunes):");
        if (dia == null) { cancelado(); return; }

        String horaInicio = leerTexto("Digite la hora de inicio (ej. 18:00):");
        if (horaInicio == null) { cancelado(); return; }

        String horaFin = leerTexto("Digite la hora de finalización (ej. 21:00):");
        if (horaFin == null) { cancelado(); return; }
       

        grupos[totalGrupos] = new Grupo(codigo, numero, dia, horaInicio, horaFin, cupo, materia, profesor, ciclo);
        totalGrupos++;

        JOptionPane.showMessageDialog(null, "Grupo abierto correctamente.", TITULO, JOptionPane.INFORMATION_MESSAGE);
    }

    
    public void consultarGrupo() {
        if (totalGrupos == 0) {
            mostrarError("Aún no hay grupos abiertos.");
            return;
        }

        Integer codigo = leerEnteroPositivo("Digite el código del grupo a consultar:");
        if (codigo == null) { cancelado(); return; }

        Grupo g = obtenerGrupo(codigo);
        if (g == null) {
            mostrarError("El grupo no existe.");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Código de grupo: " + g.getCodigodeGrupo()
                    + "\nNúmero de grupo: " + g.getNumerodeGrupo()
                    + "\nMateria: " + g.getMateria().getNombre()
                    + "\nProfesor: " + g.getProfesor().getNombre()
                    + "\nCiclo: " + g.getCicloLectivo().getNombre()
                    + "\nHorario: " + g.getDia() + " de " + g.getHoraInicio() + " a " + g.getHoraFin()
                    + "\nCupo: " + g.getTotalMatriculas() + "/" + g.getCupo(),
                    "Datos del Grupo",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }


    // ERROR CORREGIDO POR IA, Métodos auxiliares de lectura y validación segura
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
