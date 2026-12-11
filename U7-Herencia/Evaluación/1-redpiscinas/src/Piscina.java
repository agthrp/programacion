import java.util.ArrayList;
import java.util.List;

public abstract class Piscina {

    // Atributos
    private String nombre;
    private String direccion;
    private String telefono;
    protected int aforoMaximo;
    protected List<Abonado> abonados;

    // Constructor
    public Piscina(String nombre, String direccion, String telefono,
            int aforoMaximo) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.aforoMaximo = aforoMaximo;
        this.abonados = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return this.nombre;
    }

    // Comprueba si un abonado con el número indicado está registrado
    public boolean existeAbonado(String numeroAbono) {
        return this.buscaAbonadoPorNumero(numeroAbono) != null;
    }

    // Registra un abonado en la piscina.
    // Lanza una excepción si la piscina no admite abonados o el abonado
    // ya está registrado.
    public void registraAbonado(String numeroAbono, String nombre,
            String apellidos, String fechaAlta,
            boolean tieneClases) throws Exception {
        if (!this.admiteAbonados()) {
            // La piscina no admite más abonados
            throw new Exception(String.format(
                    "La piscina %s no admite más abonados.", this.nombre));
        }
        if (this.existeAbonado(numeroAbono)) {
            // El abonado ya está registrado en esta piscina
            throw new Exception(String.format(
                    "El abonado con número %s ya está registrado en esta piscina.",
                    numeroAbono));
        } else {
            this.abonados.add(new Abonado(numeroAbono, nombre, apellidos,
                    fechaAlta, tieneClases));
        }
    }

    // Devuelve una cadena con todos los abonados de la piscina
    // utilizando un bucle for-each
    public String muestraAbonados() {
        StringBuilder sb = new StringBuilder();
        if (this.abonados.isEmpty()) {
            sb.append(String.format(
                    "No hay abonados registrados en la piscina %s.\n",
                    this.nombre));
        } else {
            sb.append(String.format("Abonados de la piscina %s:\n", this.nombre));
            for (Abonado abonado : this.abonados) {
                sb.append(String.format("  %s\n", abonado));
            }
        }
        return sb.toString();
    }

    // Comprueba si la piscina admite nuevos abonados.
    // Norma general: hay plazas si el número de abonados es menor que el aforo.
    // PiscinaAlAireLibre y PiscinaOlimpica sobrescriben este método.
    public boolean admiteAbonados() {
        return this.abonados.size() < this.aforoMaximo;
    }

    // Devuelve la recaudación mensual de la piscina.
    // Cada tipo de piscina implementa su propia lógica.
    public abstract double calcularRecaudacionMensual();

    // Representación textual de la piscina.
    // Las tres subclases sobrescriben este método usando super.toString().
    @Override
    public String toString() {
        return String.format("%s - %s - %s - Aforo: %d - Abonados: %d",
                this.nombre, this.direccion, this.telefono,
                this.aforoMaximo, this.abonados.size());
    }

    // Busca un abonado por su número. Devuelve null si no existe.
    // Utiliza stream.filter y devuelve el primero si hay exactamente uno.
    private Abonado buscaAbonadoPorNumero(String numeroAbono) {
        Abonado resultado = null;
        List<Abonado> filtrados = this.abonados.stream()
                .filter(a -> a.getNumeroAbono().equals(numeroAbono))
                .toList();
        if (filtrados.size() == 1) {
            resultado = filtrados.getFirst();
        }
        return resultado;
    }
}