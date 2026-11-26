public class Main {
    public static void main(String[] args) {
        Archivo t1 = new ArchivoTexto("notas.txt", 2.0, "UTF-8");
        Archivo t2 = new ArchivoTexto("manual.md", 5.0, "ASCII");

        Archivo i1 = new ArchivoImagen("logo.png", 10.0, "1080p");
        Archivo i2 = new ArchivoImagen("banner.jpg", 15.0, "4K");

        Archivo v1 = new ArchivoVideo("demo.mp4", 100.0, 45);
        Archivo v2 = new ArchivoVideo("tutorial.mov", 200.0, 120);

        RepositorioArchivos repo = new RepositorioArchivos("Assets Proyecto");
        repo.agregarArchivo(t1);
        repo.agregarArchivo(t2);
        repo.agregarArchivo(i1);
        repo.agregarArchivo(i2);
        repo.agregarArchivo(v1);
        repo.agregarArchivo(v2);

        System.out.println(repo.mostrarArchivos());

        System.out.println("Espacio total procesado: " + repo.calcularEspacioTotalProcesado() + " MB");
    }
}