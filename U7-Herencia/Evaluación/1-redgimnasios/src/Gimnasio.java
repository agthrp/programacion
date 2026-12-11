import java.util.ArrayList;
import java.util.List;

public abstract class Gimnasio {

    // Atributos
    private String nombre;
    private String direccion;
    private String telefono;
    protected int aforoMaximo;
    protected List<Socio> socios;

    // Constructor
    public Gimnasio(String nombre, String direccion, String telefono, int aforoMaximo) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.aforoMaximo = aforoMaximo;
        this.socios = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return this.nombre;
    }

    // Comprueba si un socio con el número indicado está registrado.
    public boolean existeSocio(String numeroSocio) {
        return this.buscaSocioPorNumero(numeroSocio) != null;
    }

    // Registra un socio en el gimnasio.
    // Lanza una excepción si el gimnasio no admite socios o el socio
    // ya está registrado.
    public void registraSocio(String numeroSocio, String nombre,
            String apellidos, String fechaAlta,
            boolean tieneNutricion) throws Exception {
        if (!this.admiteSocios()) {
            // El gimnasio no admite más socios
            throw new Exception(String.format("El gimnasio %s no admite más socios.", this.nombre));
        }
        if (this.existeSocio(numeroSocio)) {
            // El socio ya está registrado en este gimnasio
            throw new Exception(String.format("El socio con número %s ya está registrado en este gimnasio.", numeroSocio));
        }
        else {
            this.socios.add(new Socio(numeroSocio, nombre, apellidos, fechaAlta, tieneNutricion));
        }
    }

    // Devuelve una cadena con todos los socios del gimnasio
    // utilizando un bucle for-each
    public String muestraSocios() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.socios.isEmpty()) {
            stringBuilder.append(String.format("No hay socios registrados en el gimnasio %s.\n", this.nombre));
        } else {
            stringBuilder.append(String.format("Socios del gimnasio %s:\n", this.nombre));
            for (Socio socio : this.socios) {
                stringBuilder.append(String.format("  %s\n", socio));
            }
        }
        return stringBuilder.toString();
    }

    // Comprueba si el gimnasio admite nuevos socios.
    // Norma general: hay plazas si el número de socios es menor que el aforo.
    // GimnasioEstandar y GimnasioBoutique sobrescriben este método.
    public boolean admiteSocios() {
        return this.socios.size() < this.aforoMaximo;
    }

    // Devuelve la recaudación mensual del gimnasio.
    // Cada tipo de gimnasio implementa su propia lógica.
    public abstract double calcularRecaudacionMensual();

    // Representación textual del gimnasio.
    // Las tres subclases sobrescriben este método usando super.toString().
    @Override
    public String toString() {
        return String.format("%s - %s - %s - Aforo: %d - Socios: %d", this.nombre, this.direccion, this.telefono, this.aforoMaximo, this.socios.size());
    }
    
    // Busca un socio por su número. Devuelve null si no existe.
    // Utiliza stream.filter y devuelve el primero si hay exactamente uno.
    private Socio buscaSocioPorNumero(String numeroSocio) {
        Socio resultado = null;
        List<Socio> filtrados = this.socios.stream()
                .filter(s -> s.getNumeroSocio().equals(numeroSocio))
                .toList();
        if (filtrados.size() == 1) {
            resultado = filtrados.getFirst();
        }
        return resultado;
    }
}