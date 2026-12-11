public class Perro extends Mascota {
    private String raza;

    public Perro(String nombre, String especie, int edad, String raza) {
        super(nombre, especie, edad);
        this.raza = raza;
    }

    public String getRaza() {
        return this.raza;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %d años - Raza: %s", super.nombre, super.especie, super.edad, this.raza);
    }

    @Override
    public String describir() {
        return String.format("La mascota %s, perteneciente a la especie %s, tiene una edad de %d años y es de raza %s.",
                super.nombre,
                super.especie, super.edad, this.raza);
    }
}