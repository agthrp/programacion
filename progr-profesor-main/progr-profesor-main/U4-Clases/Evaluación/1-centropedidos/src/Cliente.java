public class Cliente {
    // Atributos
    private String nombre;
    private int edad;
    private String correoElectronico;

    // Constructores

    public Cliente(String nombre, int edad, String correoElectronico) {
        this.nombre = nombre;
        this.edad = edad;
        this.correoElectronico = correoElectronico;
    }

    public Cliente(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.correoElectronico = "";
    }

    // METODOS
    public boolean esMayorDeEdad() {
        return this.edad >= 18;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String info() {
        String infoCorreoElectronico = this.correoElectronico.isEmpty() ? "No tiene" : this.correoElectronico;
        return String.format("Nombre: %s - Edad: %d -  Correo electronico: %s ", this.nombre, this.edad,
                infoCorreoElectronico);
    }
}