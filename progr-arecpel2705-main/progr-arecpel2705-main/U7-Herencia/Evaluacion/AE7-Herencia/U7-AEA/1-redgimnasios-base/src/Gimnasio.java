
// COMPLETAR
import java.util.ArrayList;
import java.util.List;

public abstract class Gimnasio {
    private String nombre;
    private String direccion;
    private String telefono;
    protected int aforoMaximo;
    protected List<Socio> socios;

    // constructor
    public Gimnasio(String nombre, String direccion, String telefono, int aforoMaximo) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.aforoMaximo = aforoMaximo;
        this.socios = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        // COMPLETAR
        return this.nombre;
    }

    // metodo abstracto
    public abstract boolean admiteSocios();

    public abstract double calcularRecaudacionMensual();

    // metodos normales
    public boolean existeSocio(String numeroSocio) {
        for (Socio s : socios) {
            if (s.getNumeroSocio().equals(numeroSocio)) {
                return true;
            }
        }
        return false;
    }

    public void registrarSocio(Socio s) throws Exception {
        if (admiteSocios()) {
            throw new Exception("El gimnasio no admite mas socios por limite de aforo");
        }
        if (existeSocio(s.getNumeroSocio())) {
            throw new Exception("El socio ya esta registrado en este gimnasio");
        }
        socios.add(s);
    }

    public String mostrarSocios() {
        if (socios.isEmpty()) {
            return "No hay socios registrados";
        }
        StringBuilder sb = new StringBuilder();
        for (Socio s : socios) {
            sb.append(s.toString()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        int numeroSocios = this.socios.size();
        return String.format("Nombre: %s - Direccion: %s - Teléfono: %s - Aforo Max: %s - Num.Socios: %s",
                this.nombre,
                this.direccion,
                this.telefono,
                this.aforoMaximo,
                numeroSocios);
    }
}