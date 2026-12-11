public class Cliente {
    private String nombre;
    private int edad;
    private String correo;

    public Cliente(String nombre, int edad, String correo) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }

    // comprobamos que sea +18
    public void comprobarEdad() {
        if (this.edad > 18) {
            System.out.println("Tienes acceso");
        }
    }

    // modificamos el correo
        public void modificarCorreo(String nuevo) {
            correo = nuevo;
        }

        // mensaje de info
        public String info() {
            return String.format("Nombre: %s, Edad: %s, Correo: %s", 
                this.nombre, this.edad, this.correo
            );
        }
}
