public class Pokemon {
    private String nombre;
    private int salud;

    public Pokemon(String nombre, int salud) {
        this.nombre = nombre;
        this.salud = salud;
    }

    public void curar(int cantidad) {
        this.salud += cantidad;
    }

    public void recibirDanio(int cantidad) {
        this.salud -= cantidad;
    }
}
