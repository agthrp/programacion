import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;

public class RedGimnasios {

    // Atributos
    private String nombre;
    private List<Gimnasio> gimnasios;

    // Constructor
    public RedGimnasios(String nombre) {
        // COMPLETAR
        this.nombre = nombre;
        this.gimnasios = new ArrayList<>();
    }

    // Añade un gimnasio estándar a la red
    public void agregaGimnasioEstandar(String nombre, String direccion, String telefono, int aforoMaximo) {
        // COMPLETAR
        this.gimnasios.add(new GimnasioEstandar(nombre, direccion, telefono, aforoMaximo));
    }

    // Añade un gimnasio boutique a la red
    public void agregaGimnasioBoutique(String nombre, String direccion, String telefono, int aforoMaximo,
            String disciplina, int plazasDisponibles) {
        // COMPLETAR
        this.gimnasios
                .add(new GimnasioBoutique(nombre, direccion, telefono, aforoMaximo, disciplina, plazasDisponibles));
    }

    // Añade un gimnasio 24 horas a la red
    public void agregaGimnasio24Horas(String nombre, String direccion, String telefono, int aforoMaximo) {
        // COMPLETAR
        this.gimnasios.add(new Gimnasio24horas(nombre, direccion, telefono, aforoMaximo));
    }

    // Comprueba si existe un gimnasio con el nombre indicado
    public boolean existeGimnasio(String nombre) {
        // COMPLETAR
        return buscaGimnasioPorNombre(nombre) != null;
    }

    // Comprueba si un gimnasio admite socios.
    // Lanza una excepción si el gimnasio no existe.
    public boolean gimnasioAdmiteSocios(String nombreGimnasio) throws Exception {
        // COMPLETAR
        Gimnasio g = buscaGimnasioPorNombre(nombreGimnasio);
        if (g == null) {
            throw new Exception("Gimnasio no encontrado");
        }
        return g.admiteSocios();
    }

    // Comprueba si un socio está registrado en un gimnasio.
    // Lanza una excepción si el gimnasio no existe.
    public boolean existeSocioEnGimnasio(String nombreGimnasio, String numeroSocio) throws Exception {
        // COMPLETAR
        Gimnasio g = buscaGimnasioPorNombre(nombreGimnasio);
        if (g == null) {
            throw new Exception("Gimnasio no encontrado");
        }
        return g.existeSocio(numeroSocio);
    }

    // Devuelve una cadena con todos los gimnasios de la red
    // utilizando un bucle for-each
    public String muestraGimnasios() {
        // COMPLETAR
        if (gimnasios.isEmpty()) {
            return "No hay gimnasios registrados";
        }
        StringBuilder sb = new StringBuilder();
        for (Gimnasio g : gimnasios) {
            sb.append(g.toString()).append("\n");
        }
        return sb.toString();
    }

    // Devuelve la descripción de un gimnasio.
    // Lanza una excepción si el gimnasio no existe.
    public String descripcionGimnasio(String nombreGimnasio) throws Exception {
        // COMPLETAR
        Gimnasio g = buscaGimnasioPorNombre(nombreGimnasio);
        if (g == null) {
            throw new Exception("Gimnasio no encontrado");
        }
        return g.toString();
    }

    // Registra un socio en el gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    // Delega en Gimnasio las comprobaciones de admisión y duplicado.
    public void registraSocioEnGimnasio(String nombreGimnasio, String numeroSocio, String nombre, String apellidos,
            String fechaAlta, boolean tieneNutricion) throws Exception {
        // COMPLETAR
        Gimnasio g = buscaGimnasioPorNombre(nombreGimnasio);
        if (g == null) {
            throw new Exception("Gimnasio no encontrado");
        }
        g.registrarSocio(new Socio(numeroSocio, nombre, apellidos, fechaAlta, tieneNutricion));
    }

    // Devuelve una cadena con los socios del gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    public String muestraSociosDeGimnasio(String nombreGimnasio) throws Exception {
        // COMPLETAR
        Gimnasio g = buscaGimnasioPorNombre(nombreGimnasio);
        if (g == null) {
            throw new Exception("Gimnasio no encontrado");
        }
        return g.mostrarSocios();
    }

    // Devuelve la recaudación mensual del gimnasio indicado.
    // Lanza una excepción si el gimnasio no existe.
    public String consultaRecaudacionDeGimnasio(String nombreGimnasio)
            throws Exception {
        // COMPLETAR
        Gimnasio g = buscaGimnasioPorNombre(nombreGimnasio);
        if (g == null) {
            throw new Exception("Gimnasio no encontrado");
        }
        return String.format("Recaudacion Mensual: %.2f €",
                g.calcularRecaudacionMensual());
    }

    // Devuelve la recaudación total de la red.
    // Utiliza stream.filter para obtener todos los gimnasios
    // y un bucle for-each con acumulador para sumar.
    public String consultaRecaudacionTotal() {
        // COMPLETAR
        double total = 0;
        List<Gimnasio> gimnasios = this.gimnasios.stream().toList();

        for (Gimnasio g : gimnasios) {
            total += g.calcularRecaudacionMensual();
        }
        return String.format("Recaudacion total de la red: %.2f €",
                total);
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