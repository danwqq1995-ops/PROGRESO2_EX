public class Main {
    public static void main(String[] args) {
        Repositorio repo = new Repositorio("sistema-aeroportuario");

        repo.registrarCommit("C01", "Kamila", "Estructura inicial del proyecto");
        repo.registrarCommit("C02", "Fernando", "Clase Vuelo y validaciones");
        repo.registrarCommit("C03", "Kamila", "Menú principal en consola");
        repo.registrarCommit("C04", "Tihago", "Módulo de equipaje");
        repo.registrarCommit("C05", "Alberto", "Asignación de puertas");
        repo.registrarCommit("C06", "Kamila", "Corrección de errores en registro");

        System.out.println(repo.mostrarHistorial());

        System.out.println("--- BUSCAR COMMIT C04 ---");
        Commit encontrado = repo.buscarPorCodigo("C04");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion() + "\n");
        }

        System.out.println("--- CONTEO POR AUTOR ---");
        System.out.println("Commits realizados por Kamila: " + repo.contarPorAutor("Kamila") + "\n");

        System.out.println("--- ELIMINAR ÚLTIMO COMMIT ---");
        boolean eliminado = repo.eliminarUltimoCommit();
        System.out.println("¿Se eliminó el último commit?: " + eliminado + "\n");

        System.out.println(repo.mostrarHistorial());
    }
}