public class Main {
    public static void main(String[] args) {
        VersionSoftware[] versiones = new VersionSoftware[5];
        versiones[0] = new VersionSoftware("1.0.0", "2026-01-15", true, 45);
        versiones[1] = new VersionSoftware("1.1.0-beta", "2026-03-10", false, 18);
        versiones[2] = new VersionSoftware("1.1.0", "2026-04-02", true, 22);
        versiones[3] = new VersionSoftware("2.0.0-alpha", "2026-07-20", false, 60);
        versiones[4] = new VersionSoftware("2.0.0", "2026-09-05", true, 30);

        AnalizadorVersiones analizador = new AnalizadorVersiones(versiones);

        System.out.println("Versiones estables: " + analizador.contarEstables());
        System.out.println("Total de cambios: " + analizador.sumarCambios());

        VersionSoftware v1 = analizador.buscarVersion("1.1.0");
        System.out.println("Búsqueda 1.1.0: " + (v1 != null ? v1.mostrarInformacion() : "No existe"));

        VersionSoftware v2 = analizador.buscarVersion("9.9.9");
        System.out.println("Búsqueda 9.9.9: " + (v2 != null ? v2.mostrarInformacion() : "No existe"));

        VersionSoftware masCambios = analizador.obtenerVersionMasCambios();
        System.out.println("Versión con más cambios: " + (masCambios != null ? masCambios.mostrarInformacion() : "Ninguna"));
    }
}