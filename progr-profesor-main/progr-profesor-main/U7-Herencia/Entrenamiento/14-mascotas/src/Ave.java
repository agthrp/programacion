public class Ave extends Mascota {
    private double envergadura;
    private boolean puedeVolar;

    public Ave(String nombre, String especie, int edad,
            double envergadura, boolean puedeVolar) {
        super(nombre, especie, edad);
        this.envergadura = envergadura;
        this.puedeVolar = puedeVolar;
    }

    public double getEnvergadura() {
        return this.envergadura;
    }

    public boolean isPuedeVolar() {
        return this.puedeVolar;
    }

    @Override
    public String toString() {
        String volar = this.puedeVolar ? "puede volar" : "no puede volar";
        return String.format("%s (%s) - %d años - Envergadura: %.1fcm - %s", super.nombre, super.especie, super.edad,
                this.envergadura, volar);
    }

    @Override
    public String describir() {
        String volar = this.puedeVolar ? "puede volar." : "no puede volar.";
        return String.format(
                "La mascota %s, perteneciente a la especie %s, tiene una edad de %d años y una envergadura de %.1fcm. Además %s",
                super.nombre,
                super.especie, super.edad, this.envergadura, volar);
    }
}