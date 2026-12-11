import java.nio.channels.Pipe.SourceChannel;

public class Plaza {
    String matricula;
    String color;
    String marca;
    boolean tarjetaDescuento;
    int horaEntrada;

    public Plaza(String matricula, String color, String marca, boolean tarjetaDescuento, int horaEntrada) {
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
        return String.format("Matrícula: %s - Marca: %s - Color: %s", this.matricula, this.marca, this.color);
    }
}
