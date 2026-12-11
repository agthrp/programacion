public class App {
    public static void main(String[] args) throws Exception {
        Libro l1 = new Libro("1984", "Orwell", 328, false);
        Libro l2 = new Libro("El Quijote", "Cervantes", 863, true);

        l1.prestar();
        l2.devolver();
        l2.devolver(); // Devolver un libro que no está prestado

        if (!l2.estaPrestado()) {
            // Forma correcta de usar el método prestar
            l2.prestar();
        } 

        System.out.println(l1.info());
        System.out.println(l2.info());
    }
}
