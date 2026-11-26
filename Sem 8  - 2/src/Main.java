public class Main {
    public static void main(String[] args) {
        Notificacion n1 = new NotificacionEmail("kamila@udla.edu.ec", "Tu entrega fue recibida", "Confirmación");
        Notificacion n2 = new NotificacionSMS("0991234567", "Tu código de verificación es 4829", "+593");
        Notificacion n3 = new NotificacionPush("kami_dev", "Nuevo commit en el repositorio", "GitHub");

        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarNotificacion(n1);
        gestor.agregarNotificacion(n2);
        gestor.agregarNotificacion(n3);

        System.out.println(gestor.mostrarNotificaciones());
    }
}