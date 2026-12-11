public class App {
    public static void main(String[] args) {

        // Constructor completo
        LibroDigital ld1 = new LibroDigital("El Quijote",
                "Cervantes", 1605,
                863, "PDF");
        System.out.println(ld1.mostrarFicha());
        System.out.println(ld1.descargar());

        System.out.println("---");

        // Constructor reducido
        LibroDigital ld2 = new LibroDigital("Clean Code",
                "Robert C. Martin", "EPUB");
        System.out.println(ld2.mostrarFicha());
        System.out.println(ld2.descargar());

        System.out.println("---");

        // Constructor completo
        LibroAudio la1 = new LibroAudio("El Principito",
                "Antoine de Saint-Exupéry",
                1943, 96, 120);
        System.out.println(la1.mostrarFicha());
        System.out.println(la1.reproducir());

        System.out.println("---");

        // Constructor reducido
        LibroAudio la2 = new LibroAudio("Sapiens", "Yuval Noah Harari",
                540);
        System.out.println(la2.mostrarFicha());
        System.out.println(la2.reproducir());
    }
}
