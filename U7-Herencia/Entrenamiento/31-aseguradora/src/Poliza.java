import java.util.ArrayList;
import java.util.List;

public abstract class Poliza {

    // Atributos
    private String numeroPoliza;
    private String descripcion;
    protected double capitalAsegurado;
    protected List<Asegurado> asegurados;

    // Constructor
    public Poliza(String numeroPoliza, String descripcion,
            double capitalAsegurado) {
        this.numeroPoliza = numeroPoliza;
        this.descripcion = descripcion;
        this.capitalAsegurado = capitalAsegurado;
        this.asegurados = new ArrayList<>();
    }

    // Getters
    public String getNumeroPoliza() {
        return this.numeroPoliza;
    }

    // Comprueba si un asegurado con el DNI indicado está en la póliza
    public boolean existeAsegurado(String dni) {
        return this.buscaAseguradoPorDni(dni) != null;
    }

    // Busca un asegurado por DNI. Devuelve null si no existe.
    // Utiliza stream.filter y devuelve el primero si hay exactamente uno.
    public Asegurado buscaAseguradoPorDni(String dni) {
        Asegurado resultado = null;
        List<Asegurado> filtrados = this.asegurados.stream()
                .filter(a -> a.getDni().equals(dni))
                .toList();
        if (filtrados.size() == 1) {
            resultado = filtrados.getFirst();
        }
        return resultado;
    }

    // Contrata la póliza para un asegurado.
    // Lanza una excepción si el asegurado ya tiene contratada esta póliza.
    public void contrataPoliza(String dni, String nombre, String apellidos,
            String fechaNacimiento, String nivelRiesgo) throws Exception {
        if (this.existeAsegurado(dni)) {
            // El asegurado ya tiene contratada esta póliza
            throw new Exception(String.format(
                    "El asegurado con DNI %s ya tiene contratada esta póliza.", dni));
        }
        Asegurado a = new Asegurado(dni, nombre, apellidos,
                fechaNacimiento, nivelRiesgo);
        this.asegurados.add(a);
    }

    // Devuelve una cadena con todos los asegurados de la póliza
    // utilizando un bucle for-each
    public String muestraAsegurados() {
        StringBuilder sb = new StringBuilder();
        if (this.asegurados.isEmpty()) {
            sb.append(String.format(
                    "No hay asegurados en la póliza %s.\n", this.numeroPoliza));
        } else {
            sb.append(String.format("Asegurados de la póliza %s:\n",
                    this.numeroPoliza));
            for (Asegurado a : this.asegurados) {
                sb.append(String.format("  %s\n", a));
            }
        }
        return sb.toString();
    }

    // Devuelve la recaudación total de la póliza.
    // Utiliza un bucle for-each con acumulador.
    public double calcularRecaudacionTotal() {
        double total = 0;
        for (Asegurado a : this.asegurados) {
            total += this.calcularPrimaAnual(a);
        }
        return total;
    }

    // Devuelve la prima anual de un asegurado.
    // Cada tipo de póliza implementa su propia lógica.
    public abstract double calcularPrimaAnual(Asegurado a);

    // Representación textual
    @Override
    public String toString() {
        return String.format("Póliza %s - %s - Capital: %.2f€ - Asegurados: %d",
                this.numeroPoliza, this.descripcion,
                this.capitalAsegurado, this.asegurados.size());
    }
}