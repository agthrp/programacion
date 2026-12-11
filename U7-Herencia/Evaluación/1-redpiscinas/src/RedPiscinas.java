import java.util.ArrayList;
import java.util.List;

public class RedPiscinas {

    // Atributos
    private String nombre;
    private List<Piscina> piscinas;

    // Constructor
    public RedPiscinas(String nombre) {
        this.nombre = nombre;
        this.piscinas = new ArrayList<>();
    }

    // Getter
    public String getNombre() { return this.nombre; }

    // Añade una piscina cubierta a la red
    public void agregaPiscinaCubierta(String nombre, String direccion,
            String telefono, int aforoMaximo) {
        this.piscinas.add(new PiscinaCubierta(nombre, direccion,
                telefono, aforoMaximo));
    }

    // Añade una piscina al aire libre a la red
    public void agregaPiscinaAlAireLibre(String nombre, String direccion,
            String telefono, int aforoMaximo, int plazasTemporada) {
        this.piscinas.add(new PiscinaAlAireLibre(nombre, direccion,
                telefono, aforoMaximo, plazasTemporada));
    }

    // Añade una piscina olímpica a la red
    public void agregaPiscinaOlimpica(String nombre, String direccion,
            String telefono, int aforoMaximo) {
        this.piscinas.add(new PiscinaOlimpica(nombre, direccion,
                telefono, aforoMaximo));
    }

    // Comprueba si existe una piscina con el nombre indicado
    public boolean existePiscina(String nombre) {
        return this.buscaPiscinaPorNombre(nombre) != null;
    }

    // Comprueba si una piscina admite abonados.
    // Lanza una excepción si la piscina no existe.
    public boolean piscinaAdmiteAbonados(String nombrePiscina) throws Exception {
        Piscina piscina = this.buscaPiscinaPorNombre(nombrePiscina);
        if (piscina == null) {
            // La piscina no existe en la red
            throw new Exception(String.format(
                    "La piscina %s no existe en la red.", nombrePiscina));
        }
        return piscina.admiteAbonados();
    }

    // Comprueba si un abonado está registrado en una piscina.
    // Lanza una excepción si la piscina no existe.
    public boolean existeAbonadoEnPiscina(String nombrePiscina,
            String numeroAbono) throws Exception {
        Piscina piscina = this.buscaPiscinaPorNombre(nombrePiscina);
        if (piscina == null) {
            // La piscina no existe en la red
            throw new Exception(String.format(
                    "La piscina %s no existe en la red.", nombrePiscina));
        }
        return piscina.existeAbonado(numeroAbono);
    }

    // Devuelve una cadena con todas las piscinas de la red
    // utilizando un bucle for-each
    public String muestraPiscinas() {
        StringBuilder sb = new StringBuilder();
        if (this.piscinas.isEmpty()) {
            sb.append(String.format(
                    "La red %s no tiene piscinas.\n", this.nombre));
        } else {
            sb.append(String.format("Piscinas de la red %s:\n", this.nombre));
            for (Piscina piscina : this.piscinas) {
                sb.append(String.format("  %s\n", piscina));
            }
        }
        return sb.toString();
    }

    // Devuelve la descripción de una piscina.
    // Lanza una excepción si la piscina no existe.
    public String descripcionPiscina(String nombrePiscina) throws Exception {
        Piscina piscina = this.buscaPiscinaPorNombre(nombrePiscina);
        if (piscina == null) {
            // La piscina no existe en la red
            throw new Exception(String.format(
                    "La piscina %s no existe en la red.", nombrePiscina));
        }
        return piscina.toString();
    }

    // Registra un abonado en la piscina indicada.
    // Lanza una excepción si la piscina no existe.
    // Delega en Piscina las comprobaciones de admisión y duplicado.
    public void registraAbonadoEnPiscina(String nombrePiscina,
            String numeroAbono, String nombre, String apellidos,
            String fechaAlta, boolean tieneClases) throws Exception {
        Piscina piscina = this.buscaPiscinaPorNombre(nombrePiscina);
        if (piscina == null) {
            // La piscina no existe en la red
            throw new Exception(String.format(
                    "La piscina %s no existe en la red.", nombrePiscina));
        }
        piscina.registraAbonado(numeroAbono, nombre, apellidos,
                fechaAlta, tieneClases);
    }

    // Devuelve una cadena con los abonados de la piscina indicada.
    // Lanza una excepción si la piscina no existe.
    public String muestraAbonadosDePiscina(String nombrePiscina) throws Exception {
        Piscina piscina = this.buscaPiscinaPorNombre(nombrePiscina);
        if (piscina == null) {
            // La piscina no existe en la red
            throw new Exception(String.format(
                    "La piscina %s no existe en la red.", nombrePiscina));
        }
        return piscina.muestraAbonados();
    }

    // Devuelve la recaudación mensual de la piscina indicada.
    // Lanza una excepción si la piscina no existe.
    public String consultaRecaudacionDePiscina(String nombrePiscina)
            throws Exception {
        Piscina piscina = this.buscaPiscinaPorNombre(nombrePiscina);
        if (piscina == null) {
            // La piscina no existe en la red
            throw new Exception(String.format(
                    "La piscina %s no existe en la red.", nombrePiscina));
        }
        return String.format("Recaudación mensual de %s: %.2f€",
                piscina.getNombre(), piscina.calcularRecaudacionMensual());
    }

    // Devuelve la recaudación total de la red.
    // Utiliza un bucle for-each con acumulador.
    public String consultaRecaudacionTotal() {
        double total = 0;
        for (Piscina piscina : this.piscinas) {
            total += piscina.calcularRecaudacionMensual();
        }
        return String.format("Recaudación total de la red %s: %.2f€",
                this.nombre, total);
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