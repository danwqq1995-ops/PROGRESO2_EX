import java.util.ArrayList;

public class RepositorioArchivos {
    private String nombreRepositorio;
    private ArrayList<Archivo> archivos;

    public RepositorioArchivos(String nombreRepositorio) {
        this.nombreRepositorio = nombreRepositorio;
        this.archivos = new ArrayList<>();
    }

    public void agregarArchivo(Archivo archivo) {
        if (archivo != null) {
            archivos.add(archivo);
        }
    }

    public double calcularEspacioTotalProcesado() {
        double total = 0;
        for (Archivo a : archivos) {
            total += a.calcularEspacioProcesado();
        }
        return total;
    }

    public String mostrarArchivos() {
        String resultado = "=== Repositorio: " + nombreRepositorio + " ===\n";
        for (Archivo a : archivos) {
            resultado += "- " + a.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}