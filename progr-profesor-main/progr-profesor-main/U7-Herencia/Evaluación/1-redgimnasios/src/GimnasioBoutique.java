public class GimnasioBoutique extends Gimnasio {

    // Atributos propios
    private String disciplina;
    private int plazasDisponibles;

    // Constructor
    public GimnasioBoutique(String nombre, String direccion, String telefono,
            int aforoMaximo, String disciplina, int plazasDisponibles) {
        super(nombre, direccion, telefono, aforoMaximo);
        this.disciplina = disciplina;
        this.plazasDisponibles = plazasDisponibles;
    }

    // Admite socios si hay plazas en el aforo Y no se han superado
    // las plazas disponibles de la disciplina. Sobrescribe usando super.
    @Override
    public boolean admiteSocios() {
        return super.admiteSocios() && super.socios.size() < this.plazasDisponibles;
    }

    // La recaudación mensual es la suma de las cuotas de todos los socios.
    // Cuota base: 50€. Si tiene nutrición: +20€.
    // Si supera la mitad de plazas disponibles: +10% sobre cuota base.
    // Utiliza un bucle for-each con acumulador.
    @Override
    public double calcularRecaudacionMensual() {
        boolean altaDemanda = super.socios.size() > this.plazasDisponibles / 2;
        double recaudacion = 0;
        for (Socio s : this.socios) {
            double cuota = 50.0;
            if (s.isTieneNutricion()) {
                cuota += 20.0;
            }
            if (altaDemanda) {
                cuota += cuota * 10 / 100;
            }
            recaudacion += cuota;
        }
        return recaudacion;
    }

    // Representación textual: amplía la de Gimnasio con disciplina y plazas.
    @Override
    public String toString() {
        return String.format("%s [Boutique - %s - Plazas: %d]", super.toString(), this.disciplina, this.plazasDisponibles);
    }
}