import java.util.List;

public class RedPiscinas {

    // Atributos
    private String nombre;
    private List<Piscina> piscinas;

    // Constructor
    public RedPiscinas(String nombre) {
        // COMPLETAR
    }

    // Getter
    public String getNombre() { return this.nombre; }

    // Añade una piscina cubierta a la red
    public void agregaPiscinaCubierta(String nombre, String direccion,
            String telefono, int aforoMaximo) {
        // COMPLETAR
    }

    // Añade una piscina al aire libre a la red
    public void agregaPiscinaAlAireLibre(String nombre, String direccion,
            String telefono, int aforoMaximo, int plazasTemporada) {
        // COMPLETAR
    }

    // Añade una piscina olímpica a la red
    public void agregaPiscinaOlimpica(String nombre, String direccion,
            String telefono, int aforoMaximo) {
        // COMPLETAR
    }

    // Comprueba si existe una piscina con el nombre indicado
    public boolean existePiscina(String nombre) {
        // COMPLETAR
        return false;
    }

    // Comprueba si una piscina admite abonados.
    // Lanza una excepción si la piscina no existe.
    public boolean piscinaAdmiteAbonados(String nombrePiscina) throws Exception {
        // COMPLETAR
        return false;
    }

    // Comprueba si un abonado está registrado en una piscina.
    // Lanza una excepción si la piscina no existe.
    public boolean existeAbonadoEnPiscina(String nombrePiscina,
            String numeroAbono) throws Exception {
        // COMPLETAR
        return false;
    }

    // Devuelve una cadena con todas las piscinas de la red
    // utilizando un bucle for-each
    public String muestraPiscinas() {
        // COMPLETAR
        return "";
    }

    // Devuelve la descripción de una piscina.
    // Lanza una excepción si la piscina no existe.
    public String descripcionPiscina(String nombrePiscina) throws Exception {
        // COMPLETAR
        return "";
    }

    // Registra un abonado en la piscina indicada.
    // Lanza una excepción si la piscina no existe.
    // Delega en Piscina las comprobaciones de admisión y duplicado.
    public void registraAbonadoEnPiscina(String nombrePiscina,
            String numeroAbono, String nombre, String apellidos,
            String fechaAlta, boolean tieneClases) throws Exception {
        // COMPLETAR
    }

    // Devuelve una cadena con los abonados de la piscina indicada.
    // Lanza una excepción si la piscina no existe.
    public String muestraAbonadosDePiscina(String nombrePiscina) throws Exception {
        // COMPLETAR
        return "";
    }

    // Devuelve la recaudación mensual de la piscina indicada.
    // Lanza una excepción si la piscina no existe.
    public String consultaRecaudacionDePiscina(String nombrePiscina)
            throws Exception {
        // COMPLETAR
        return "";
    }

    // Devuelve la recaudación total de la red.
    // Utiliza un bucle for-each con acumulador.
    public String consultaRecaudacionTotal() {
        // COMPLETAR
        return "";
    }

    // Busca una piscina por nombre. Devuelve null si no existe.
    // Utiliza stream.filter y devuelve el primero si hay exactamente uno.
    private Piscina buscaPiscinaPorNombre(String nombre) {
        Piscina resultado = null;
        List<Piscina> filtrados = this.piscinas.stream()
                .filter(p -> p.getNombre().equals(nombre))
                .toList();
        if (filtrados.size() == 1) {
            resultado = filtrados.getFirst();
        }
        return resultado;
    }
}