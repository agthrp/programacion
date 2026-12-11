public class Paciente {
    // Atributos
    private String nif;
    private String nombreCompleto;
    private int añoNacimiento;
    
    // constructor
    public Paciente(String nif, String nombreCompleto, int añoNacimiento) {
        this.nif = nif;
        this.nombreCompleto = nombreCompleto;
        this.añoNacimiento = añoNacimiento;
    }

    // hacemos un get de nif
    public String getNIF() {
        return this.nif;
    }

    // ver que la edad si es menor de 12
    public int getEdad() {
        int añoActual = java.time.Year.now().getValue();
        return añoActual - añoNacimiento;
    }

    // sacamos la información del paciente
    public String info() {
        return String.format("NIF: %s - Nombre Completo: %s - Año de Nacimiento: %s", 
            this.nif, this.nombreCompleto, this.añoNacimiento
        );
    }
}
