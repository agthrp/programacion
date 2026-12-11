public class Pajaro extends Animal {
    private double envergadura;

    public Pajaro(String nombre, String especie, int edad,
            double envergadura) {
        super(nombre, especie, edad);
        this.envergadura = envergadura;
    }

    public double getEnvergadura() {
        return this.envergadura;
    }

    public String volar() {
        return String.format("%s está volando con una " +
                "envergadura de %f cm.", getNombre(), this.envergadura);
    }
}