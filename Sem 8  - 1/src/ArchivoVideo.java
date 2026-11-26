public class ArchivoVideo extends Archivo {
    private int duracionSegundos;

    public ArchivoVideo(String nombre, double tamanoMB, int duracionSegundos) {
        super(nombre, tamanoMB);
        this.duracionSegundos = duracionSegundos;
    }

    @Override
    public double calcularEspacioProcesado() {
        // Renderizado + metadatos de video: ocupa 110% (1.10) del tamaño original
        return getTamanoMB() * 1.10;
    }

    @Override
    public String mostrarInformacion() {
        return "[VIDEO - " + duracionSegundos + "s] " + super.mostrarInformacion() +
                " | Procesado: " + calcularEspacioProcesado() + " MB";
    }
}