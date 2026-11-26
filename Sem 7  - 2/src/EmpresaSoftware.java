import java.util.ArrayList;

public class EmpresaSoftware {
    private String nombreEmpresa;
    private ArrayList<Proyecto> proyectos;

    public EmpresaSoftware(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
        this.proyectos = new ArrayList<>();
    }

    public void agregarProyecto(Proyecto proyecto) {
        if (proyecto != null) {
            proyectos.add(proyecto);
        }
    }

    public Proyecto buscarProyecto(String codigo) {
        for (Proyecto p : proyectos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarProyecto(String codigo) {
        Proyecto encontrado = buscarProyecto(codigo);
        if (encontrado != null) {
            proyectos.remove(encontrado);
            return true;
        }
        return false;
    }

    public double calcularPresupuestoTotal() {
        double total = 0;
        for (Proyecto p : proyectos) {
            total += p.getPresupuesto();
        }
        return total;
    }

    public String mostrarProyectos() {
        String resultado = "=== Proyectos de " + nombreEmpresa + " ===\n";
        if (proyectos.isEmpty()) {
            resultado += "No hay proyectos registrados.\n";
        } else {
            for (Proyecto p : proyectos) {
                resultado += "- " + p.mostrarInformacion() + "\n";
            }
        }
        return resultado;
    }
}