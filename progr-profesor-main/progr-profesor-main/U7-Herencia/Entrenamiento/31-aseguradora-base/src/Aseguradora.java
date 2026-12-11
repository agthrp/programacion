import java.util.List;

public class Aseguradora {

    // Atributos
    private String nombre;
    private List<Poliza> polizas;

    // Constructor
    public Aseguradora(String nombre) {
        // COMPLETAR
    }

    // Añade una póliza de hogar
    public void agregaPolizaHogar(String numeroPoliza, String descripcion, double capitalAsegurado) {
        // COMPLETAR
    }

    // Añade una póliza de vida
    public void agregaPolizaVida(String numeroPoliza, String descripcion,
            double capitalAsegurado, String beneficiario) {
        // COMPLETAR
    }

    // Añade una póliza de automóvil
    public void agregaPolizaAutomovil(String numeroPoliza, String descripcion,
            double capitalAsegurado, String matricula) {
        // COMPLETAR
    }

    // Comprueba si existe una póliza con el número indicado
    public boolean existePoliza(String numeroPoliza) {
        // COMPLETAR
        return false;
    }

    // Comprueba si un asegurado con el DNI indicado está en la póliza indicada.
    // Lanza una excepción si la póliza no existe.
    public boolean existeAseguradoEnPoliza(String numeroPoliza,
            String dni) throws Exception {
        // COMPLETAR
        return false;
    }

    // Devuelve una cadena con todas las pólizas de la empresa
    // utilizando un bucle for-each
    public String muestraPolizas() {
        // COMPLETAR
        return "";
    }

    // Devuelve la descripción de una póliza.
    // Lanza una excepción si la póliza no existe.
    public String descripcionPoliza(String numeroPoliza) throws Exception {
        // COMPLETAR
        return "";
    }

    // Contrata una póliza para un asegurado.
    // Lanza una excepción si la póliza no existe.
    // Delega en Poliza la comprobación de si el asegurado ya está contratado.
    public void contrataPoliza(String numeroPoliza, String dni, String nombre,
            String apellidos, String fechaNacimiento,
            String nivelRiesgo) throws Exception {
        // COMPLETAR
    }

    // Devuelve una cadena con los asegurados de la póliza indicada.
    // Lanza una excepción si la póliza no existe.
    public String muestraAseguradosDePoliza(String numeroPoliza) throws Exception {
        // COMPLETAR
        return "";
    }

    // Devuelve la prima anual de un asegurado en una póliza.
    // Lanza una excepción si la póliza o el asegurado no existen.
    public String consultaPrimaAnual(String numeroPoliza,
            String dni) throws Exception {
        // COMPLETAR
        return "";
    }

    // Devuelve la recaudación total de una póliza.
    // Lanza una excepción si la póliza no existe.
    public String consultaRecaudacionDePoliza(String numeroPoliza) throws Exception {
        // COMPLETAR
        return "";
    }

    // Busca una póliza por número. Devuelve null si no existe.
    // Utiliza stream.filter y devuelve el primero si hay exactamente uno.
    private Poliza buscaPolizaPorNumero(String numeroPoliza) {
        Poliza resultado = null;
        List<Poliza> filtrados = this.polizas.stream()
                .filter(p -> p.getNumeroPoliza().equals(numeroPoliza))
                .toList();
        if (filtrados.size() == 1) {
            resultado = filtrados.getFirst();
        }
        return resultado;
    }
}