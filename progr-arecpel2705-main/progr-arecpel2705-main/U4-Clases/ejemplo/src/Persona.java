public class Persona {
    // Variables --> ATRIBUTOS
    private int altura;
    private int edad;
    private String nombre;
    private boolean esMasculino;

    // Funciones --> MÉTODOS
    Persona(String n, boolean esM, int alt, int anios) {
        nombre = n;
        altura = alt;
        esMasculino = esM;
        edad = anios;
    }

    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    public String getNombre() {
        return nombre;
    }

    public void cumpleAnios() {
        edad++;
    }

    public int getEdad() {
        return edad;
    }
}
