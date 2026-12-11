public class App {
    public static void main(String[] args) {

        // Equipo profesional
        EquipoProfesional ep = new EquipoProfesional("FC Barcelona",
                "Barcelona",
                200000000.00);
        ep.ficharJugador(new Jugador("Pedri", 21, 8));
        ep.ficharJugador(new Jugador("Gavi", 20, 6));
        ep.ficharJugador(new Jugador("Lewandowski", 35, 9));
        System.out.println(ep.listarJugadores());
        System.out.println(ep.mostrarPresupuesto());

        System.out.println("---");

        // Equipo aficionado (constructor reducido)
        EquipoAficionado ea = new EquipoAficionado("Los Tigres", 15.00);
        ea.ficharJugador(new Jugador("Carlos", 28, 1));
        ea.ficharJugador(new Jugador("Miguel", 32, 7));
        ea.ficharJugador(new Jugador("Antonio", 25, 10));
        System.out.println(ea.listarJugadores());
        System.out.println(ea.mostrarCuota());
    }
}