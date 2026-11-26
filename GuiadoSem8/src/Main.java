public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Administrador("admin1", "admin@demo.com", "SuperAdmin");
        Usuario u2 = new Desarrollador("dev1", "dev@demo.com", "Java");
        Usuario u3 = new Cliente("cliente1", "cliente@demo.com", "TechCorp");

        SistemaUsuarios sistema = new SistemaUsuarios();

        sistema.agregarUsuario(u1);
        sistema.agregarUsuario(u2);
        sistema.agregarUsuario(u3);

        System.out.println("--- 1. LISTADO GENERAL ---");
        System.out.println(sistema.mostrarUsuarios());

        System.out.println("--- 2. BUSCAR USUARIO (dev1) ---");
        Usuario buscado = sistema.buscarUsuario("dev1");
        if (buscado != null) {
            System.out.println("Usuario encontrado: " + buscado.mostrarInformacion());
            System.out.println("Permisos específicos: " + buscado.obtenerPermisos() + "\n");
        } else {
            System.out.println("Usuario no encontrado.\n");
        }

        System.out.println("--- 3. ELIMINAR USUARIO (cliente1) ---");
        boolean eliminado = sistema.eliminarUsuario("cliente1");
        System.out.println("¿Se eliminó a cliente1 del sistema?: " + eliminado);
        System.out.println("El objeto u3 sigue existiendo fuera -> " + u3.mostrarInformacion() + "\n");

        System.out.println("--- 4. LISTADO FINAL ---");
        System.out.println(sistema.mostrarUsuarios());
    }
}