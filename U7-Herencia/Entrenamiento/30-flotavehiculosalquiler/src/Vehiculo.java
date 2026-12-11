public abstract class Vehiculo {

    // Atributos
    private String matricula;
    private String marca;
    private String modelo;
    protected int kilometros;
    protected Cliente clienteActual;

    // Constructor
    public Vehiculo(String matricula, String marca, String modelo,
            int kilometros) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.kilometros = kilometros;
        this.clienteActual = null;
    }

    // Getters
    public String getMatricula() {
        return this.matricula;
    }  

    public String getMarca() {
        return this.marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    // Indica si el vehículo está disponible para alquilar
    public boolean isDisponible() {
        return this.clienteActual == null;
    }

    // Alquila el vehículo a un cliente.
    // Lanza una excepción si el vehículo ya está alquilado.
    public void alquila(String dni, String nombre, String apellidos,
            String numeroCarne) throws Exception {
        if (!this.isDisponible()) {
            // El vehículo ya está alquilado, no se puede volver a alquilar
            throw new Exception(String.format(
                    "El vehículo %s ya está alquilado.", this.matricula));
        }
        this.clienteActual = new Cliente(dni, nombre, apellidos, numeroCarne);
    }

    // Devuelve el vehículo actualizando los kilómetros.
    // Lanza una excepción si el vehículo no está alquilado.
    public void devuelve(int kilometrosNuevos) throws Exception {
        if (this.isDisponible()) {
            // El vehículo no está alquilado, no se puede devolver
            throw new Exception(String.format(
                    "El vehículo %s no está alquilado.", this.matricula));
        }
        this.kilometros = kilometrosNuevos;
        this.clienteActual = null;
    }

    // Devuelve el precio de alquiler por día.
    // Cada tipo de vehículo implementa su propia lógica.
    public abstract double calcularPrecioPorDia();

    // Representación textual
    @Override
    public String toString() {
        String estado = this.isDisponible() ? "Disponible" : "Alquilado";
        return String.format("%s - %s %s - %d km - %s",
                this.matricula, this.marca, this.modelo,
                this.kilometros, estado);
    }
}