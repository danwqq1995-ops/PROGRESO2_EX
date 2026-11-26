public class Main {
    public static void main(String[] args) {
        Proyecto p1 = new Proyecto("P01", "App Bancaria", 15000.0);
        Proyecto p2 = new Proyecto("P02", "E-Commerce Web", 8500.0);
        Proyecto p3 = new Proyecto("P03", "Sistema Hospitalario", 22000.0);
        Proyecto p4 = new Proyecto("P04", "Portal Educativo", 12000.0);

        EmpresaSoftware empresa = new EmpresaSoftware("TechSolutions");

        empresa.agregarProyecto(p1);
        empresa.agregarProyecto(p2);
        empresa.agregarProyecto(p3);
        empresa.agregarProyecto(p4);

        System.out.println(empresa.mostrarProyectos());
        System.out.println("Presupuesto total inicial: $" + empresa.calcularPresupuestoTotal() + "\n");

        System.out.println("--- BUSCAR PROYECTO P03 ---");
        Proyecto encontrado = empresa.buscarProyecto("P03");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion() + "\n");
        }

        System.out.println("--- ELIMINAR PROYECTO P02 ---");
        boolean eliminado = empresa.eliminarProyecto("P02");
        System.out.println("¿Eliminado de la empresa?: " + eliminado);
        System.out.println("El proyecto p2 sigue existiendo fuera: " + p2.mostrarInformacion() + "\n");

        System.out.println(empresa.mostrarProyectos());
        System.out.println("Nuevo presupuesto total: $" + empresa.calcularPresupuestoTotal());
    }
}