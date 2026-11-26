public class NotificacionPush extends Notificacion {
    private String appOrigen;

    public NotificacionPush(String destinatario, String mensaje, String appOrigen) {
        super(destinatario, mensaje);
        this.appOrigen = appOrigen;
    }

    @Override
    public String generarMensaje() {
        return "[PUSH - " + appOrigen + "] Usuario: " + getDestinatario() +
                " | Alerta: " + getMensaje();
    }
}