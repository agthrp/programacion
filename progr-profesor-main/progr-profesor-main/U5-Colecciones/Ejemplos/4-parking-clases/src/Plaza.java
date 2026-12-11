public class Plaza {
    private String matricula;
    private String color;
    private String marca;
    private boolean tarjetaDescuento;
    private int horaEntrada;

    public Plaza(String matricula, String color, String marca, 
        boolean tarjetaDescuento, int horaEntrada) {
        this.matricula = matricula;
        this.color = color;
        this.marca = marca;
        this.tarjetaDescuento = tarjetaDescuento;
        this.horaEntrada = horaEntrada;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public String info() {
        return String.format("Matrícula: %s - Color: %s - Marca: %s", this.matricula, this.color, this.marca);
    }
}
