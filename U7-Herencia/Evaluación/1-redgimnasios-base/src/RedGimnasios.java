import java.util.List;

public class RedGimnasios {

    // Atributos
    private String nombre;
    private List<Gimnasio> gimnasios;

    // Constructor
    public RedGimnasios(String nombre) {
        // COMPLETAR
    }

    // Añade un gimnasio estándar a la red
    public void agregaGimnasioEstandar(String nombre, String direccion, String telefono, int aforoMaximo) {
        // COMPLETAR
    }

    // Añade un gimnasio boutique a la red
    public void agregaGimnasioBoutique(String nombre, String direccion, String telefono, int aforoMaximo,
            String disciplina, int plazasDisponibles) {
        // COMPLETAR
    }

    // Añade un gimnasio 24 horas a la red
    public void agregaGimnasio24Horas(String nombre, String direccion, String telefono, int aforoMaximo) {
        // COMPLETAR
    }

    // Comprueba si existe un gimnasio con el nombre indicado
    public boolean existeGimnasio(String nombre) {
        // COMPLETAR
        return false;
    }

    // Comprueba si un gimnasio admite socios.
    // Lanza una excepción si el gimnasio no existe.
    public boolean gimnasioAdmiteSocios(String nombreGimnasio) throws Exception {
        // COMPLETAR
        return false;
    }

    // Comprueba si un socio está registrado en un gimnasio.
    // Lanza una excepción si el gimnasio no existe.
    public boolean existeSocioEnGimnasio(String nombreGimnasio, String numeroSocio) throws Exception {
        // COMPLETAR
        return false;
    }

    // Devuelve una cadena con todos los gimnasios de la red
    // utilizando un bucle for-each
    public String muestraGimnasios() {
        // COMPLETAR
        return "";
    }

    // Devuelve la descripción de un gimnasio.
    // Lanza una excepción si el gimnasio no existe.
    public String descripcionGimnasio(String nombreGimnasio) throws Exception {
        // COMPLETAR
        return "";
    }

    // Registra un socio en el gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    // Delega en Gimnasio las comprobaciones de admisión y duplicado.
    public void registraSocioEnGimnasio(String nombreGimnasio, String numeroSocio, String nombre, String apellidos,
            String fechaAlta, boolean tieneNutricion) throws Exception {
        // COMPLETAR
    }

    // Devuelve una cadena con los socios del gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    public String muestraSociosDeGimnasio(String nombreGimnasio) throws Exception {
        // COMPLETAR
        return "";
    }

    // Devuelve la recaudación mensual del gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    public String consultaRecaudacionDeGimnasio(String nombreGimnasio)
            throws Exception {
        // COMPLETAR
        return "";
    }

    // Devuelve la recaudación total de la red.
    // Utiliza stream.filter para obtener todos los gimnasios
    // y un bucle for-each con acumulador para sumar.
    public String consultaRecaudacionTotal() {
        // COMPLETAR
        return "";  
    }

    // Busca un gimnasio por nombre. Devuelve null si no existe.
    // Utiliza stream.filter y devuelve el primero si hay exactamente uno.
    private Gimnasio buscaGimnasioPorNombre(String nombre) {
        Gimnasio resultado = null;
        List<Gimnasio> filtrados = this.gimnasios.stream()
                .filter(g -> g.getNombre().equals(nombre))
                .toList();
        if (filtrados.size() == 1) {
            resultado = filtrados.getFirst();
        }
        return resultado;
    }
}