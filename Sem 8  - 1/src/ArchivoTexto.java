public class ArchivoTexto extends Archivo {
    private String codificacion;

    public ArchivoTexto(String nombre, double tamanoMB, String codificacion) {
        super(nombre, tamanoMB);
        this.codificacion = codificacion;
    }

    @Override
    public double calcularEspacioProcesado() {
        // Compresión de texto: ocupa 60% del tamaño original
        return getTamanoMB() * 0.60;
    }

    @Override
    public String mostrarInformacion() {
        return "[TEXTO - " + codificacion + "] " + super.mostrarInformacion() +
                " | Procesado: " + calcularEspacioProcesado() + " MB";
    }
}