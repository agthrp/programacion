public class Animal {
    private String nombre;
    private String especie;
    private int edad;

    public Animal (String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getEspecie() {
        return this.especie;
    }

    public int getEdad() {
        return this.edad;
    }

    public String dormir() {
        return String.format("%s esta durmiendo...", this.nombre);
    }
}
