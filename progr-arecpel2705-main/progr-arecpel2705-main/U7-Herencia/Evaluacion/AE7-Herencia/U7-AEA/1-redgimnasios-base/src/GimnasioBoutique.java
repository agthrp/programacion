public class GimnasioBoutique extends Gimnasio {
    private String disciplina;
    private int plazasDisponibles;

    public GimnasioBoutique(String nombre, String direccion, String telefono, int aforoMaximo, String disciplina,
            int plazasDisponibles) {
        super(nombre, direccion, telefono, aforoMaximo);
        this.disciplina = disciplina;
        this.plazasDisponibles = plazasDisponibles;
    }

    @Override
    public boolean admiteSocios() {
        return this.socios.size() < this.aforoMaximo && socios.size() < plazasDisponibles;
    }

    @Override
    public double calcularRecaudacionMensual() {
        double total = 0;
        double cuotaBase = 50;

        if (this.socios.size() > this.plazasDisponibles / 2) {
            cuotaBase += 50 * 10 / 100;
        }

        for (Socio s : socios) {
            total += cuotaBase + (s.isTieneNutricion() ? 20 : 0);
        }
        return total;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" - Disciplina: %s - Plazas: %s",
                this.disciplina,
                this.plazasDisponibles);
    }
}
