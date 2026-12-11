import java.util.ArrayList;
import java.util.List;

public class Aseguradora {

    // Atributos
    private String nombre;
    private List<Poliza> polizas;

    // Constructor
    public Aseguradora(String nombre) {
        this.nombre = nombre;
        this.polizas = new ArrayList<>();
    }

    // Getter
    public String getNombre() { return this.nombre; }

    // Añade una póliza de hogar
    public void agregaPolizaHogar(String numeroPoliza, String descripcion,
            double capitalAsegurado) {
        this.polizas.add(new PolizaHogar(numeroPoliza, descripcion,
                capitalAsegurado));
    }

    // Añade una póliza de vida
    public void agregaPolizaVida(String numeroPoliza, String descripcion,
            double capitalAsegurado, String beneficiario) {
        this.polizas.add(new PolizaVida(numeroPoliza, descripcion,
                capitalAsegurado, beneficiario));
    }

    // Añade una póliza de automóvil
    public void agregaPolizaAutomovil(String numeroPoliza, String descripcion,
            double capitalAsegurado, String matricula) {
        this.polizas.add(new PolizaAutomovil(numeroPoliza, descripcion,
                capitalAsegurado, matricula));
    }

    // Comprueba si existe una póliza con el número indicado
    public boolean existePoliza(String numeroPoliza) {
        return this.buscaPolizaPorNumero(numeroPoliza) != null;
    }

    // Comprueba si un asegurado con el DNI indicado está en la póliza indicada.
    // Lanza una excepción si la póliza no existe.
    public boolean existeAseguradoEnPoliza(String numeroPoliza,
            String dni) throws Exception {
        Poliza p = this.buscaPolizaPorNumero(numeroPoliza);
        if (p == null) {
            // La póliza no existe en la empresa
            throw new Exception(String.format(
                    "La póliza con número %s no existe.", numeroPoliza));
        }
        return p.existeAsegurado(dni);
    }

    // Devuelve una cadena con todas las pólizas de la empresa
    // utilizando un bucle for-each
    public String muestraPolizas() {
        StringBuilder sb = new StringBuilder();
        if (this.polizas.isEmpty()) {
            sb.append(String.format(
                    "La empresa %s no tiene pólizas.\n", this.nombre));
        } else {
            sb.append(String.format("Pólizas de la empresa %s:\n", this.nombre));
            for (Poliza p : this.polizas) {
                sb.append(String.format("  %s\n", p));
            }
        }
        return sb.toString();
    }

    // Devuelve la descripción de una póliza.
    // Lanza una excepción si la póliza no existe.
    public String descripcionPoliza(String numeroPoliza) throws Exception {
        Poliza p = this.buscaPolizaPorNumero(numeroPoliza);
        if (p == null) {
            // La póliza no existe en la empresa
            throw new Exception(String.format(
                    "La póliza con número %s no existe.", numeroPoliza));
        }
        return p.toString();
    }

    // Contrata una póliza para un asegurado.
    // Lanza una excepción si la póliza no existe.
    // Delega en Poliza la comprobación de si el asegurado ya está contratado.
    public void contrataPoliza(String numeroPoliza, String dni, String nombre,
            String apellidos, String fechaNacimiento,
            String nivelRiesgo) throws Exception {
        Poliza p = this.buscaPolizaPorNumero(numeroPoliza);
        if (p == null) {
            // La póliza no existe en la empresa
            throw new Exception(String.format(
                    "La póliza con número %s no existe.", numeroPoliza));
        }
        p.contrataPoliza(dni, nombre, apellidos, fechaNacimiento, nivelRiesgo);
    }

    // Devuelve una cadena con los asegurados de la póliza indicada.
    // Lanza una excepción si la póliza no existe.
    public String muestraAseguradosDePoliza(String numeroPoliza) throws Exception {
        Poliza p = this.buscaPolizaPorNumero(numeroPoliza);
        if (p == null) {
            // La póliza no existe en la empresa
            throw new Exception(String.format(
                    "La póliza con número %s no existe.", numeroPoliza));
        }
        return p.muestraAsegurados();
    }

    // Devuelve la prima anual de un asegurado en una póliza.
    // Lanza una excepción si la póliza o el asegurado no existen.
    public String consultaPrimaAnual(String numeroPoliza,
            String dni) throws Exception {
        Poliza p = this.buscaPolizaPorNumero(numeroPoliza);
        if (p == null) {
            // La póliza no existe en la empresa
            throw new Exception(String.format(
                    "La póliza con número %s no existe.", numeroPoliza));
        }
        Asegurado a = p.buscaAseguradoPorDni(dni);
        if (a == null) {
            // El asegurado no tiene contratada esta póliza
            throw new Exception(String.format(
                    "El asegurado con DNI %s no tiene contratada esta póliza.", dni));
        }
        return String.format("Prima anual de %s %s en póliza %s: %.2f€",
                a.getNombre(), a.getApellidos(),
                p.getNumeroPoliza(), p.calcularPrimaAnual(a));
    }

    // Devuelve la recaudación total de una póliza.
    // Lanza una excepción si la póliza no existe.
    public String consultaRecaudacionDePoliza(String numeroPoliza) throws Exception {
        Poliza p = this.buscaPolizaPorNumero(numeroPoliza);
        if (p == null) {
            // La póliza no existe en la empresa
            throw new Exception(String.format(
                    "La póliza con número %s no existe.", numeroPoliza));
        }
        return String.format("Recaudación total de la póliza %s: %.2f€",
                p.getNumeroPoliza(), p.calcularRecaudacionTotal());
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