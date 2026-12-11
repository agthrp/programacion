public class App {
    public static void main(String[] args) throws Exception {
        Persona persona1 = new Persona("Ana", 25, 1.65);
        Persona persona2 = new Persona("Luis", 17, 1.72);

        System.out.println(persona1.info());
        System.out.println("Mayor de edad: " + (persona1.esMayorDeEdad() ? "Sí" : "No"));
        System.out.println("Año de nacimiento: " + persona1.calcularAñoNacimiento());

        System.out.println(persona2.info());
        System.out.println("Mayor de edad: " + (persona2.esMayorDeEdad() ? "Sí" : "No"));
        persona2.setEdad(18);
        System.out.println("Edad actualizada: " + persona2.calcularAñoNacimiento());

        // Comprueba qué ocurre al asignar una referencia a otra
        Persona persona3 = persona1;
        System.out.println(persona3.info());
        persona3.setEdad(30);
        System.out.println(persona1.info());
    }
}
