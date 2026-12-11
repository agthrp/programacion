public class App {
    public static void main(String[] args) {

        Flota flota = new Flota("Flota Principal", "Iberia");

        flota.agregarAeronave(new AvionComercial("EC-ABC", "Airbus",
                2015, 15000.00, 180, 2));
        flota.agregarAeronave(new AvionComercial("EC-DEF", "Boeing",
                2018, 350, 4));
        flota.agregarAeronave(new AvionCarga("EC-GHI", "Boeing",
                2010, 8000.00, 120.0, true));
        flota.agregarAeronave(new AvionCarga("EC-JKL", "Airbus",
                2012, 80.0, false));
        flota.agregarAeronave(new Helicoptero("EC-MNO", "Airbus",
                2020, 3000.00, true));
        flota.agregarAeronave(new Helicoptero("EC-PQR", "Bell",
                2019, false));

        System.out.println("=== FLOTA COMPLETA ===");
        System.out.println(flota.mostrarFlota());

        System.out.println("=== AUTONOMÍA MEDIA ===");
        System.out.println(String.format("%.2f km%n",
                flota.calcularAutonomiaMedia()));

        System.out.println("=== AUTONOMÍA POR AERONAVE ===");
        System.out.println(flota.mostrarAutonomiaPorAeronave());

        System.out.println("=== MÉTODOS PROPIOS ===");
        AvionComercial ac = new AvionComercial("EC-STU", "Boeing",
                2022, 12000.00, 200, 2);
        System.out.println(String.format("Ingreso máximo vuelo: %.2f€",
                ac.calcularIngresoVuelo(250.00)));

        AvionCarga aca = new AvionCarga("EC-VWX", "Boeing",
                2015, 7000.00, 100.0, true);
        System.out.println(String.format("Coste flete: %.2f€",
                aca.calcularCosteFlete(1500.00)));

        Helicoptero h = new Helicoptero("EC-YZA", "Airbus",
                2021, 2500.00, true);
        System.out.println(h.describirUso());
    }
}