import java.util.ArrayList;
import java.util.List;

public class FlotaAlquiler {

    // Atributos
    private String nombre;
    private List<Vehiculo> vehiculos;

    // Constructor
    public FlotaAlquiler(String nombre) {
        this.nombre = nombre;
        this.vehiculos = new ArrayList<>();
    }

    // Getter
    public String getNombre() {
        return this.nombre;
    }

    // Añade un turismo a la flota
    public void agregaTurismo(String matricula, String marca, String modelo,
            int kilometros) {
        this.vehiculos.add(new Turismo(matricula, marca, modelo, kilometros));
    }

    // Añade una furgoneta a la flota
    public void agregaFurgoneta(String matricula, String marca, String modelo,
            int kilometros, double cargaMaxima) {
        this.vehiculos.add(new Furgoneta(matricula, marca, modelo,
                kilometros, cargaMaxima));
    }

    // Añade una moto a la flota
    public void agregaMoto(String matricula, String marca, String modelo,
            int kilometros, int cilindrada) {
        this.vehiculos.add(new Moto(matricula, marca, modelo,
                kilometros, cilindrada));
    }

    // Comprueba si existe un vehículo con la matrícula indicada
    public boolean existeVehiculo(String matricula) {
        return this.buscaVehiculoPorMatricula(matricula) != null;
    }

    // Comprueba si un vehículo está disponible.
    // Lanza una excepción si el vehículo no existe.
    public boolean vehiculoDisponible(String matricula) throws Exception {
        Vehiculo v = this.buscaVehiculoPorMatricula(matricula);
        if (v == null) {
            // El vehículo no existe en la flota
            throw new Exception(String.format(
                    "El vehículo con matrícula %s no existe en la flota.", matricula));
        }
        return v.isDisponible();
    }

    // Devuelve una cadena con todos los vehículos de la flota
    // utilizando un bucle for-each
    public String muestraVehiculos() {
        StringBuilder sb = new StringBuilder();
        if (this.vehiculos.isEmpty()) {
            sb.append(String.format("La flota %s no tiene vehículos.\n", this.nombre));
        } else {
            sb.append(String.format("Flota de vehículos de %s:\n", this.nombre));
            for (Vehiculo v : this.vehiculos) {
                sb.append(String.format("  %s\n", v));
            }
        }
        return sb.toString();
    }

    // Devuelve una cadena con los vehículos disponibles.
    // Utiliza stream.filter para obtener la lista filtrada
    // y un bucle for-each para construir la cadena.
    public String muestraVehiculosDisponibles() {
        StringBuilder sb = new StringBuilder();
        List<Vehiculo> disponibles = this.vehiculos.stream()
                .filter(Vehiculo::isDisponible)
                .toList();
        if (disponibles.isEmpty()) {
            sb.append(String.format(
                    "No hay vehículos disponibles en la flota %s.\n", this.nombre));
        } else {
            sb.append(String.format(
                    "Vehículos disponibles de la flota %s:\n", this.nombre));
            for (Vehiculo v : disponibles) {
                sb.append(String.format("  %s\n", v));
            }
        }
        return sb.toString();
    }

    // Alquila un vehículo a un cliente.
    // Lanza una excepción si el vehículo no existe.
    // Delega en Vehiculo la comprobación de disponibilidad.
    public void alquilaVehiculo(String matricula, String dni, String nombre,
            String apellidos, String numeroCarne) throws Exception {
        Vehiculo v = this.buscaVehiculoPorMatricula(matricula);
        if (v == null) {
            // El vehículo no existe en la flota
            throw new Exception(String.format(
                    "El vehículo con matrícula %s no existe en la flota.", matricula));
        }
        v.alquila(dni, nombre, apellidos, numeroCarne);
    }

    // Devuelve un vehículo actualizando los kilómetros.
    // Lanza una excepción si el vehículo no existe.
    // Delega en Vehiculo la comprobación de si está alquilado.
    public void devuelveVehiculo(String matricula, int kilometrosNuevos)
            throws Exception {
        Vehiculo v = this.buscaVehiculoPorMatricula(matricula);
        if (v == null) {
            // El vehículo no existe en la flota
            throw new Exception(String.format(
                    "El vehículo con matrícula %s no existe en la flota.", matricula));
        }
        v.devuelve(kilometrosNuevos);
    }

    // Devuelve el precio de alquiler por día de un vehículo.
    // Lanza una excepción si el vehículo no existe.
    public String consultaPrecioPorDia(String matricula) throws Exception {
        Vehiculo v = this.buscaVehiculoPorMatricula(matricula);
        if (v == null) {
            // El vehículo no existe en la flota
            throw new Exception(String.format(
                    "El vehículo con matrícula %s no existe en la flota.", matricula));
        }
        return String.format("Precio por día de %s %s: %.2f€",
                v.getMarca(), v.getModelo(), v.calcularPrecioPorDia());
    }

    // Calcula la facturación total de los vehículos alquilados.
    // Utiliza stream.filter para obtener los alquilados
    // y un bucle for-each con acumulador para sumar.
    public String consultaFacturacionTotal() {
        List<Vehiculo> alquilados = this.vehiculos.stream()
                .filter(v -> !v.isDisponible())
                .toList();
        double total = 0;
        for (Vehiculo v : alquilados) {
            total += v.calcularPrecioPorDia();
        }
        return String.format("Facturación total de la flota %s: %.2f€",
                this.nombre, total);
    }

    // Busca un vehículo por matrícula. Devuelve null si no existe.
    // Utiliza stream.filter y devuelve el primero si hay exactamente uno.
    private Vehiculo buscaVehiculoPorMatricula(String matricula) {
        Vehiculo resultado = null;
        List<Vehiculo> filtrados = this.vehiculos.stream()
                .filter(v -> v.getMatricula().equals(matricula))
                .toList();
        if (filtrados.size() == 1) {
            resultado = filtrados.getFirst();
        }
        return resultado;
    }
}