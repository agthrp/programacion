public class Enfermero {
    private String nombreEnfermero;

    public Enfermero(String nombreEnfermero) {
        this.nombreEnfermero = nombreEnfermero;
    }

    public String info() {
        return String.format("Nombre: %s", this.nombreEnfermero);
    }
}
