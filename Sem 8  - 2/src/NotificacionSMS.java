public class NotificacionSMS extends Notificacion {
    private String codigoPais;

    public NotificacionSMS(String destinatario, String mensaje, String codigoPais) {
        super(destinatario, mensaje);
        this.codigoPais = codigoPais;
    }

    @Override
    public String generarMensaje() {
        return "[SMS] Teléfono: " + codigoPais + " " + getDestinatario() +
                " | Texto: " + getMensaje();
    }
}