import java.util.ArrayList;

public class Repositorio {
    private String nombreRepo;
    private ArrayList<Commit> commits;

    public Repositorio(String nombreRepo) {
        this.nombreRepo = nombreRepo;
        this.commits = new ArrayList<>();
    }

    public void registrarCommit(String codigo, String autor, String descripcion) {
        Commit nuevoCommit = new Commit(codigo, autor, descripcion);
        commits.add(nuevoCommit);
    }

    public Commit buscarPorCodigo(String codigo) {
        for (Commit c : commits) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public int contarPorAutor(String autor) {
        int contador = 0;
        for (Commit c : commits) {
            if (c.getAutor().equals(autor)) {
                contador++;
            }
        }
        return contador;
    }

    public boolean eliminarUltimoCommit() {
        if (!commits.isEmpty()) {
            int ultimoIndice = commits.size() - 1;
            commits.remove(ultimoIndice);
            return true;
        }
        return false;
    }

    public String mostrarHistorial() {
        String resultado = "=== Historial del Repositorio: " + nombreRepo + " ===\n";
        if (commits.isEmpty()) {
            resultado += "El repositorio no tiene commits.\n";
        } else {
            for (Commit c : commits) {
                resultado += "- " + c.mostrarInformacion() + "\n";
            }
        }
        return resultado;
    }
}