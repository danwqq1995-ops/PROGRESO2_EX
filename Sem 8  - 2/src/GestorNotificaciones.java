import java.util.ArrayList;

public class GestorNotificaciones {
    private ArrayList<Notificacion> notificaciones;

    public GestorNotificaciones() {
        this.notificaciones = new ArrayList<>();
    }

    public void agregarNotificacion(Notificacion notificacion) {
        if (notificacion != null) {
            notificaciones.add(notificacion);
        }
    }

    public String mostrarNotificaciones() {
        String resultado = "=== Bandeja de Notificaciones ===\n";
        for (Notificacion n : notificaciones) {
            resultado += "- " + n.generarMensaje() + "\n";
        }
        return resultado;
    }
}