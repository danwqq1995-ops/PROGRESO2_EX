import java.util.ArrayList;

public class SistemaUsuarios {
    private ArrayList<Usuario> usuarios;

    public SistemaUsuarios() {
        this.usuarios = new ArrayList<>();
    }

    public void agregarUsuario(Usuario usuario) {
        if (usuario != null) {
            usuarios.add(usuario);
        }
    }

    public Usuario buscarUsuario(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    public boolean eliminarUsuario(String username) {
        Usuario encontrado = buscarUsuario(username);
        if (encontrado != null) {
            usuarios.remove(encontrado);
            return true;
        }
        return false;
    }

    public String mostrarUsuarios() {
        String resultado = "=== Usuarios Registrados en el Sistema ===\n";
        if (usuarios.isEmpty()) {
            resultado += "No hay usuarios registrados.\n";
        } else {
            for (Usuario u : usuarios) {
                // Polimorfismo: Java ejecuta el mostrarInformacion() del subtipo real
                resultado += "- " + u.mostrarInformacion() + "\n";
            }
        }
        return resultado;
    }
}