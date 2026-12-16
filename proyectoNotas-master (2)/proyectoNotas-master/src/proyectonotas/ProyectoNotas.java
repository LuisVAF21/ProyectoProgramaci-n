package proyectonotas;

public class ProyectoNotas {

    public static void main(String[] args) {
        GestorCarrerasCiclos gestor = new GestorCarrerasCiclos();
        gestor.ejecutarMenu();
        
        GestionEstudiante gestionEstudiante = new GestionEstudiante(gestor);
        gestionEstudiante.ejecutarMenuEstudiantes();
        GestionProfesor gestionProfesor = new GestionProfesor(gestor);
        gestionProfesor.ejecutarMenuProfesor();
        
        GestionMateriaGrupo gestionMateriaGrupo = new GestionMateriaGrupo(gestor, gestionProfesor);
gestionMateriaGrupo.ejecutarMenu();
    }
}
