import java.util.List;

public class App {
    public static void main(String[] args) {

        Consultora consultora = new Consultora("TechSolutions");

        ProyectoWeb pw1 = new ProyectoWeb("WEB001", "Portal Corporativo",
                "01/01/2024", 15000.00, true);
        pw1.agregarTecnologia(new Tecnologia("React", "18.0"));
        pw1.agregarTecnologia(new Tecnologia("Spring Boot", "3.1"));
        pw1.agregarDominio("empresa.com");
        pw1.agregarDominio("empresa.es");
        pw1.agregarDominio("empresa.eu");
        consultora.agregarProyecto(pw1);

        ProyectoWeb pw2 = new ProyectoWeb("WEB002", "Tienda Online",
                "15/02/2024", false);
        pw2.agregarTecnologia(new Tecnologia("Vue", "3.0"));
        pw2.agregarDominio("tienda.com");
        pw2.agregarDominio("tienda.es");
        consultora.agregarProyecto(pw2);

        ProyectoMovil pm1 = new ProyectoMovil("MOV001", "App Delivery",
                "01/03/2024", 20000.00, true);
        pm1.agregarTecnologia(new Tecnologia("Flutter", "3.10"));
        pm1.agregarPlataforma("Android");
        pm1.agregarPlataforma("iOS");
        consultora.agregarProyecto(pm1);

        ProyectoMovil pm2 = new ProyectoMovil("MOV002", "App Fitness",
                "01/04/2024", false);
        pm2.agregarTecnologia(new Tecnologia("React Native", "0.72"));
        pm2.agregarPlataforma("Android");
        consultora.agregarProyecto(pm2);

        ProyectoEmpresarial pe1 = new ProyectoEmpresarial("EMP001",
                "ERP Corporativo", "01/05/2024", 50000.00, 500, true);
        pe1.agregarTecnologia(new Tecnologia("Java", "17"));
        pe1.agregarTecnologia(new Tecnologia("Oracle", "19c"));
        consultora.agregarProyecto(pe1);

        ProyectoEmpresarial pe2 = new ProyectoEmpresarial("EMP002",
                "CRM Ventas", "01/06/2024", 200, false);
        pe2.agregarTecnologia(new Tecnologia("Python", "3.11"));
        consultora.agregarProyecto(pe2);

        System.out.println("=== PROYECTOS ===");
        System.out.println(consultora.mostrarProyectos());

        System.out.println("=== FACTURACIÓN TOTAL ===");
        System.out.println(String.format("%.2f€%n",
                consultora.calcularFacturacionTotal()));

        System.out.println("=== BÚSQUEDA POR CÓDIGO ===");
        Proyecto encontrado = consultora.buscarProyectoPorCodigo("MOV001");
        if (encontrado != null) {
            System.out.println(encontrado);
        } else {
            System.out.println("Proyecto no encontrado.");
        }

        System.out.println("\n=== PROYECTOS CON PRESUPUESTO SUPERIOR A 10.000€ ===");
        List<Proyecto> caros = consultora.obtenerProyectosConPresupuestoSuperiorA(10000);
        for (Proyecto p : caros) {
            System.out.println(p.getNombre());
        }

        System.out.println("\n=== BÚSQUEDA DE TECNOLOGÍA ===");
        Tecnologia t = pw1.buscarTecnologia("React");
        if (t != null) {
            System.out.println(String.format("Tecnología encontrada: %s", t));
        } else {
            System.out.println("Tecnología no encontrada.");
        }

        System.out.println("\n=== MÉTODOS PROPIOS ===");
        List<String> dominiosEs = pw1.buscarDominiosPorExtension(".es");
        System.out.println("Dominios .es del proyecto WEB001:");
        for (String dominio : dominiosEs) {
            System.out.println(String.format("  %s", dominio));
        }

        System.out.println(String.format("Número de plataformas MOV001: %d",
                pm1.obtenerNumeroPlataformas()));

        System.out.println(String.format("Coste mantenimiento EMP001: %.2f€",
                pe1.calcularCosteMantenimiento()));

        System.out.println(String.format("%n%s", pe1.mostrarTecnologias()));
    }
}