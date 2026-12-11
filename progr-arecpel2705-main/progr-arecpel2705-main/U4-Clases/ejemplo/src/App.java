public class App {
    public static void main(String[] args) throws Exception {
        Persona p = new Persona("Paco", true, 180, 17);
        Persona p2 = new Persona("Juana", false, 180, 21);

        boolean esAdulto = p.esMayorDeEdad();

        if (esAdulto) {
            System.out.println(p.getNombre());
            System.out.println("Es adulto");
        } else {
            System.out.println("No es adulto");
        }
        String mensaje = p2.getNombre() + " tiene " + p2.getEdad() + " años";
        System.out.println(mensaje);
        p2.cumpleAnios();
        String mensaje2 = p2.getNombre() + " tiene " + p2.getEdad() + " años";
        System.out.println(mensaje2);
    }
}
