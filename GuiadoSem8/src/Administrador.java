public class Administrador extends Usuario {
    private String nivelAdministracion;

    public Administrador(String username, String correo, String nivelAdministracion) {
        super(username, correo);
        this.nivelAdministracion = nivelAdministracion;
    }

    @Override
    public String obtenerPermisos() {
        return "Permisos totales: gestionar usuarios, configurar sistema y auditar registros.";
    }

    @Override
    public String mostrarInformacion() {
        return "[ADMINISTRADOR] " + super.mostrarInformacion() +
                " | Nivel: " + nivelAdministracion +
                " | Permisos: " + obtenerPermisos();
    }
}