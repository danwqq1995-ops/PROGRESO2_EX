public class AnalizadorVersiones {
    private VersionSoftware[] versiones;

    public AnalizadorVersiones(VersionSoftware[] versiones) {
        this.versiones = versiones;
    }

    public int contarEstables() {
        if (versiones == null) {
            return 0;
        }
        int contador = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].isEstable()) {
                contador++;
            }
        }
        return contador;
    }

    public VersionSoftware buscarVersion(String numero) {
        if (versiones == null || numero == null) {
            return null;
        }
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null && versiones[i].getNumero().equals(numero)) {
                return versiones[i];
            }
        }
        return null;
    }

    public VersionSoftware obtenerVersionMasCambios() {
        if (versiones == null) {
            return null;
        }
        VersionSoftware mayor = null;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                if (mayor == null || versiones[i].getCantidadCambios() > mayor.getCantidadCambios()) {
                    mayor = versiones[i];
                }
            }
        }
        return mayor;
    }

    public int sumarCambios() {
        if (versiones == null) {
            return 0;
        }
        int suma = 0;
        for (int i = 0; i < versiones.length; i++) {
            if (versiones[i] != null) {
                suma += versiones[i].getCantidadCambios();
            }
        }
        return suma;
    }
}