public class ArchivoImagen extends Archivo {
    private String resolucion;

    public ArchivoImagen(String nombre, double tamanoMB, String resolucion) {
        super(nombre, tamanoMB);
        this.resolucion = resolucion;
    }

    @Override
    public double calcularEspacioProcesado() {
        // Optimización web de imagen: ocupa 80% del tamaño original
        return getTamanoMB() * 0.80;
    }

    @Override
    public String mostrarInformacion() {
        return "[IMAGEN - " + resolucion + "] " + super.mostrarInformacion() +
                " | Procesado: " + calcularEspacioProcesado() + " MB";
    }
}