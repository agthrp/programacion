import java.util.ArrayList;
import java.util.List;

public class RedGimnasios {

    // Atributos
    private String nombre;
    private List<Gimnasio> gimnasios;

    // Constructor
    public RedGimnasios(String nombre) {
        this.nombre = nombre;
        this.gimnasios = new ArrayList<>();
    }

    // Añade un gimnasio estándar a la red
    public void agregaGimnasioEstandar(String nombre, String direccion, String telefono, int aforoMaximo) {
        this.gimnasios.add(new GimnasioEstandar(nombre, direccion, telefono, aforoMaximo));
    }

    // Añade un gimnasio boutique a la red
    public void agregaGimnasioBoutique(String nombre, String direccion, String telefono, int aforoMaximo,
            String disciplina, int plazasDisponibles) {
        this.gimnasios
                .add(new GimnasioBoutique(nombre, direccion, telefono, aforoMaximo, disciplina, plazasDisponibles));
    }

    // Añade un gimnasio 24 horas a la red
    public void agregaGimnasio24Horas(String nombre, String direccion, String telefono, int aforoMaximo) {
        this.gimnasios.add(new Gimnasio24Horas(nombre, direccion, telefono, aforoMaximo));
    }

    // Comprueba si existe un gimnasio con el nombre indicado
    public boolean existeGimnasio(String nombre) {
        return this.buscaGimnasioPorNombre(nombre) != null;
    }

    // Comprueba si un gimnasio admite socios.
    // Lanza una excepción si el gimnasio no existe.
    public boolean gimnasioAdmiteSocios(String nombreGimnasio) throws Exception {
        Gimnasio gimnasio = this.buscaGimnasioPorNombre(nombreGimnasio);
        if (gimnasio == null) {
            // El gimnasio no existe en la red
            throw new Exception(String.format(
                    "El gimnasio %s no existe en la red.", nombreGimnasio));
        }
        return gimnasio.admiteSocios();
    }

    // Comprueba si un socio está registrado en un gimnasio.
    // Lanza una excepción si el gimnasio no existe.
    public boolean existeSocioEnGimnasio(String nombreGimnasio, String numeroSocio) throws Exception {
        Gimnasio gimnasio = this.buscaGimnasioPorNombre(nombreGimnasio);
        if (gimnasio == null) {
            // El gimnasio no existe en la red
            throw new Exception(String.format("El gimnasio %s no existe en la red.", nombreGimnasio));
        }
        return gimnasio.existeSocio(numeroSocio);
    }

    // Devuelve una cadena con todos los gimnasios de la red
    // utilizando un bucle for-each
    public String muestraGimnasios() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.gimnasios.isEmpty()) {
            stringBuilder.append(String.format(
                    "La red %s no tiene gimnasios.\n", this.nombre));
        } else {
            stringBuilder.append(String.format("Gimnasios de la red %s:\n", this.nombre));
            for (Gimnasio g : this.gimnasios) {
                stringBuilder.append(String.format("  %s\n", g));
            }
        }
        return stringBuilder.toString();
    }

    // Devuelve la descripción de un gimnasio.
    // Lanza una excepción si el gimnasio no existe.
    public String descripcionGimnasio(String nombreGimnasio) throws Exception {
        Gimnasio gimnasio = this.buscaGimnasioPorNombre(nombreGimnasio);
        if (gimnasio == null) {
            // El gimnasio no existe en la red
            throw new Exception(String.format("El gimnasio %s no existe en la red.", nombreGimnasio));
        }
        return gimnasio.toString();
    }

    // Registra un socio en el gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    // Delega en Gimnasio las comprobaciones de admisión y duplicado.
    public void registraSocioEnGimnasio(String nombreGimnasio, String numeroSocio, String nombre, String apellidos,
            String fechaAlta, boolean tieneNutricion) throws Exception {
        Gimnasio gimnasio = this.buscaGimnasioPorNombre(nombreGimnasio);
        if (gimnasio == null) {
            // El gimnasio no existe en la red
            throw new Exception(String.format("El gimnasio %s no existe en la red.", nombreGimnasio));
        }
        gimnasio.registraSocio(numeroSocio, nombre, apellidos, fechaAlta, tieneNutricion);
    }

    // Devuelve una cadena con los socios del gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    public String muestraSociosDeGimnasio(String nombreGimnasio) throws Exception {
        Gimnasio gimnasio = this.buscaGimnasioPorNombre(nombreGimnasio);
        if (gimnasio == null) {
            // El gimnasio no existe en la red
            throw new Exception(String.format("El gimnasio %s no existe en la red.", nombreGimnasio));
        }
        return gimnasio.muestraSocios();
    }

    // Devuelve la recaudación mensual del gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    public String consultaRecaudacionDeGimnasio(String nombreGimnasio)
            throws Exception {
        Gimnasio gimnasio = this.buscaGimnasioPorNombre(nombreGimnasio);
        if (gimnasio == null) {
            // El gimnasio no existe en la red
            throw new Exception(String.format("El gimnasio %s no existe en la red.", nombreGimnasio));
        }
        return String.format("Recaudación mensual de %s: %.2f€", gimnasio.getNombre(),
                gimnasio.calcularRecaudacionMensual());
    }

    // Devuelve la recaudación total de la red.
    // Utiliza stream.filter para obtener todos los gimnasios
    // y un bucle for-each con acumulador para sumar.
    public String consultaRecaudacionTotal() {
        double total = 0;
        for (Gimnasio gimnasio : this.gimnasios) {
            total += gimnasio.calcularRecaudacionMensual();
        }
        return String.format("Recaudación total de la red %s: %.2f€", this.nombre, total);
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