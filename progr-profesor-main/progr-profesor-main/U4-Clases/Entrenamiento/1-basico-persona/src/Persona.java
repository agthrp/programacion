public class Persona {
    // Atributos
    private String nombre;
    private int edad;
    private double altura;

    // Constructor
    public Persona(String nombre, int edad, double altura) {
        this.nombre = nombre;
        this.edad = edad;
        this.altura = altura;
    }

    // Métodos

    public boolean esMayorDeEdad() {
        return this.edad >= 18;
    }

    // A los métodos que modifican un atributo se les llama "setters"
    // Siempre empiezan con "set" seguido del nombre del atributo
    public void setEdad(int edad) {
        if (edad > this.edad) {
            // Sólo permitimos actualizar la edad si es mayor que la actual
            this.edad = edad;
        } else {
            // Nunca debería darse, el programa principal App debería controlar esto
            // Si se diera, todavía no conocemos cómo tratar estos casos de forma apropiada
            // Así que de momento no hacemos nada
        }
    }

    public int calcularAñoNacimiento() {
        int añoActual = java.time.LocalDate.now().getYear();
        return añoActual - this.edad;
    }

    public String info() {
        return String.format("Nombre: %s, Edad: %d, Altura: %.2f", this.nombre, this.edad, this.altura);
    }
}