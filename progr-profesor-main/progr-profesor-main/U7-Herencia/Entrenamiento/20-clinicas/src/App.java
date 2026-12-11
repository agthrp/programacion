import java.util.List;

public class App {
    public static void main(String[] args) {

        GrupoClinicas grupo = new GrupoClinicas("MedGroup");

        // Clínicas generales
        ClinicaGeneral cg1 = new ClinicaGeneral("Clínica Sur",
                "Calle Mayor 1", "954000001",
                80000.00, 8, true);
        cg1.contratarMedico(new Medico("Ana García", "Medicina General", "COL001"));
        cg1.contratarMedico(new Medico("Luis Pérez", "Pediatría", "COL002"));
        grupo.agregarClinica(cg1);

        ClinicaGeneral cg2 = new ClinicaGeneral("Clínica Norte",
                "Avenida Paz 5", "954000002",
                4, false);
        cg2.contratarMedico(new Medico("María López", "Medicina General", "COL003"));
        cg2.contratarMedico(new Medico("Carlos Ruiz", "Dermatología", "COL004"));
        grupo.agregarClinica(cg2);

        // Clínicas especializadas
        ClinicaEspecializada ce1 = new ClinicaEspecializada("Clínica Corazón",
                "Calle Salud 10", "954000003",
                120000.00, "Cardiología");
        ce1.contratarMedico(new Medico("Pedro Sanz", "Cardiología", "COL005"));
        ce1.contratarMedico(new Medico("Laura Vega", "Cardiología", "COL006"));
        ce1.agregarPrueba(new Prueba("Electrocardiograma", 80.00, 30));
        ce1.agregarPrueba(new Prueba("Ecocardiograma", 250.00, 60));
        ce1.agregarPrueba(new Prueba("Holter", 150.00, 20));
        grupo.agregarClinica(ce1);

        ClinicaEspecializada ce2 = new ClinicaEspecializada("Clínica Visión",
                "Calle Luz 3", "954000004",
                "Oftalmología");
        ce2.contratarMedico(new Medico("Elena Mora", "Oftalmología", "COL007"));
        ce2.contratarMedico(new Medico("Javier Gil", "Oftalmología", "COL008"));
        ce2.agregarPrueba(new Prueba("Fondo de ojo", 120.00, 20));
        ce2.agregarPrueba(new Prueba("Campimetría", 90.00, 40));
        grupo.agregarClinica(ce2);

        // Clínicas dentales
        ClinicaDental cd1 = new ClinicaDental("Clínica Dental Sol",
                "Plaza España 2", "954000005",
                60000.00, 6, true);
        cd1.contratarMedico(new Medico("Rosa Blanco", "Odontología", "COL009"));
        cd1.contratarMedico(new Medico("Diego Reyes", "Ortodoncia", "COL010"));
        grupo.agregarClinica(cd1);

        ClinicaDental cd2 = new ClinicaDental("Clínica Dental Luna",
                "Calle Nueva 8", "954000006",
                3, false);
        cd2.contratarMedico(new Medico("Marta Fuentes", "Odontología", "COL011"));
        cd2.contratarMedico(new Medico("Tomás Castro", "Odontología", "COL012"));
        grupo.agregarClinica(cd2);

        // Mostramos todas las clínicas
        System.out.println("=== CLÍNICAS DEL GRUPO ===");
        System.out.println(grupo.mostrarClinicas());

        // Coste operativo total: vinculación dinámica en acción
        System.out.println("=== COSTE OPERATIVO TOTAL ===");
        System.out.println(String.format("%.2f€%n",
                grupo.calcularCosteOperativoTotal()));

        // Búsqueda por nombre
        System.out.println("=== BÚSQUEDA POR NOMBRE ===");
        Clinica encontrada = grupo.buscarClinicaPorNombre("Clínica Corazón");
        if (encontrada != null) {
            System.out.println(encontrada);
        } else {
            System.out.println("Clínica no encontrada.");
        }

        // Clínicas con presupuesto superior a 70.000€
        System.out.println("\n=== CLÍNICAS CON PRESUPUESTO SUPERIOR A 70.000€ ===");
        List<Clinica> caras = grupo.obtenerClinicasConPresupuestoSuperiorA(70000);
        for (Clinica c : caras) {
            System.out.println(c.getNombre());
        }

        // instanceof en acción dentro de GrupoClinicas
        System.out.println("\n=== RESUMEN CLÍNICAS ESPECIALIZADAS ===");
        System.out.println(grupo.mostrarResumenEspecializadas());

        // Casting explícito desde App
        System.out.println("=== CASTING EXPLÍCITO ===");
        Clinica c = grupo.buscarClinicaPorNombre("Clínica Dental Sol");
        if (c instanceof ClinicaDental) {
            ClinicaDental cd = (ClinicaDental) c;
            System.out.println(cd.calcularCapacidadDiaria(8));
        }

        Clinica c2 = grupo.buscarClinicaPorNombre("Clínica Corazón");
        if (c2 instanceof ClinicaEspecializada) {
            ClinicaEspecializada ce = (ClinicaEspecializada) c2;
            System.out.println(ce.mostrarPruebas());
            Prueba p = ce.buscarPruebaPorNombre("Holter");
            if (p != null) {
                System.out.println(String.format("Prueba encontrada: %s", p));
            }
        }

        // Métodos propios de cada subclase
        System.out.println("\n=== MÉTODOS PROPIOS ===");
        System.out.println(cg1.describirServicio());
        System.out.println(String.format("%n%s", ce1.mostrarMedicos()));
        System.out.println(String.format("Coste total pruebas Clínica Corazón: %.2f€",
                ce1.calcularCosteTotalPruebas()));
        System.out.println(cd1.calcularCapacidadDiaria(8));
    }
}