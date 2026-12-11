public class Mascota {
    protected String nombre;
    protected String especie;
    protected int edad;

    public Mascota(String nombre, String especie, int edad) {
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

    @Override
    public String toString() {
        return String.format("%s (%s) - %d años", this.nombre, this.especie, this.edad);
    }

    public String describir() {
        return String.format("La mascota %s, perteneciente a la especie %s, tiene una edad de %d años.", this.nombre,
                this.especie, this.edad);
    }
}