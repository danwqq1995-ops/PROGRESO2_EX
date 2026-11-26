public class Desarrollador extends Usuario {
    private String lenguajePrincipal;

    public Desarrollador(String username, String correo, String lenguajePrincipal) {
        super(username, correo);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    @Override
    public String obtenerPermisos() {
        return "Permisos técnicos: clonar repositorios, subir commits y desplegar en pruebas.";
    }

    @Override
    public String mostrarInformacion() {
        return "[DESARROLLADOR] " + super.mostrarInformacion() +
                " | Lenguaje: " + lenguajePrincipal +
                " | Permisos: " + obtenerPermisos();
    }
}