import java.util.List;

public class FlotaAlquiler {

    // Atributos
    private String nombre;
    private List<Vehiculo> vehiculos;

    // Constructor
    public FlotaAlquiler(String nombre) {
        // COMPLETAR
    }

    // Getter
    public String getNombre() {
        return this.nombre;
    }

    // Añade un turismo a la flota
    public void agregaTurismo(String matricula, String marca, String modelo,
            int kilometros) {
        // COMPLETAR
    }

    // Añade una furgoneta a la flota
    public void agregaFurgoneta(String matricula, String marca, String modelo,
            int kilometros, double cargaMaxima) {
        // COMPLETAR
    }

    // Añade una moto a la flota
    public void agregaMoto(String matricula, String marca, String modelo,
            int kilometros, int cilindrada) {
        // COMPLETAR
    }

    // Comprueba si existe un vehículo con la matrícula indicada
    public boolean existeVehiculo(String matricula) {
        // COMPLETAR
        return false;
    }

    // Comprueba si un vehículo está disponible.
    // Lanza una excepción si el vehículo no existe.
    public boolean vehiculoDisponible(String matricula) throws Exception {
        // COMPLETAR
        return false;
    }

    // Devuelve una cadena con todos los vehículos de la flota
    // utilizando un bucle for-each
    public String muestraVehiculos() {
        // COMPLETAR
        return "";
    }

    // Devuelve una cadena con los vehículos disponibles.
    // Utiliza stream.filter para obtener la lista filtrada
    // y un bucle for-each para construir la cadena.
    public String muestraVehiculosDisponibles() {
        // COMPLETAR
        return "";
    }

    // Alquila un vehículo a un cliente.
    // Lanza una excepción si el vehículo no existe.
    // Delega en Vehiculo la comprobación de disponibilidad.
    public void alquilaVehiculo(String matricula, String dni, String nombre,
            String apellidos, String numeroCarne) throws Exception {
        // COMPLETAR
    }

    // Devuelve un vehículo actualizando los kilómetros.
    // Lanza una excepción si el vehículo no existe.
    // Delega en Vehiculo la comprobación de si está alquilado.
    public void devuelveVehiculo(String matricula, int kilometrosNuevos)
            throws Exception {
        // COMPLETAR
    }

    // Devuelve el precio de alquiler por día de un vehículo.
    // Lanza una excepción si el vehículo no existe.
    public String consultaPrecioPorDia(String matricula) throws Exception {
        // COMPLETAR
        return "";
    }

    // Calcula la facturación total de los vehículos alquilados.
    // Utiliza stream.filter para obtener los alquilados
    // y un bucle for-each con acumulador para sumar.
    public String consultaFacturacionTotal() {
        // COMPLETAR
        return "";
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