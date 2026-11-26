public class Cliente extends Usuario {
    private String empresa;

    public Cliente(String username, String correo, String empresa) {
        super(username, correo);
        this.empresa = empresa;
    }

    @Override
    public String obtenerPermisos() {
        return "Permisos de cliente: visualizar avances, descargar reportes y crear tickets.";
    }

    @Override
    public String mostrarInformacion() {
        return "[CLIENTE] " + super.mostrarInformacion() +
                " | Empresa: " + empresa +
                " | Permisos: " + obtenerPermisos();
    }
}