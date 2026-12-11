public class App {
    public static void main(String[] args) {

        // Biblioteca municipal
        BibliotecaMunicipal bm = new BibliotecaMunicipal(
                                        "Biblioteca Central",
                                        "Málaga",
                                        "L-V 9:00-21:00, S 9:00-14:00");
        bm.darDeAltaSocio(new Socio("Ana", "García López", 1));
        bm.darDeAltaSocio(new Socio("Luis", "Martínez Ruiz", 2));
        bm.darDeAltaSocio(new Socio("María", "Sánchez Pérez", 3));
        bm.añadirLibro("El Quijote");
        bm.añadirLibro("Cien años de soledad");
        bm.añadirLibro("La sombra del viento");
        System.out.println(bm.mostrarSocios());
        System.out.println(bm.mostrarLibros());
        System.out.println(bm.mostrarHorario());

        System.out.println("---");

        // Biblioteca universitaria (constructor reducido)
        BibliotecaUniversitaria bu = new BibliotecaUniversitaria(
                                            "Biblioteca de Informática",
                                            "Universidad de Málaga");
        bu.darDeAltaSocio(new Socio("Carlos", "Fernández Gil", 101));
        bu.darDeAltaSocio(new Socio("Laura", "Romero Vega", 102));
        bu.darDeAltaSocio(new Socio("Pedro", "Jiménez Mora", 103));
        bu.añadirLibro("Clean Code");
        bu.añadirLibro("The Pragmatic Programmer");
        bu.añadirLibro("Design Patterns");
        System.out.println(bu.mostrarSocios());
        System.out.println(bu.mostrarLibros());
        System.out.println(bu.mostrarUniversidad());
    }
}