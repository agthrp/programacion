public class AvionCarga extends Aeronave {
    private double capacidadCargaToneladas;
    private boolean tieneCamaraFrigorifica;

    public AvionCarga(String matricula, String fabricante,
            int anioFabricacion, double costeOperativoHora,
            double capacidadCargaToneladas,
            boolean tieneCamaraFrigorifica) {
        super(matricula, fabricante, anioFabricacion, costeOperativoHora);
        this.capacidadCargaToneladas = capacidadCargaToneladas;
        this.tieneCamaraFrigorifica = tieneCamaraFrigorifica;
    }

    public AvionCarga(String matricula, String fabricante,
            int anioFabricacion,
            double capacidadCargaToneladas,
            boolean tieneCamaraFrigorifica) {
        super(matricula, fabricante, anioFabricacion);
        this.capacidadCargaToneladas = capacidadCargaToneladas;
        this.tieneCamaraFrigorifica = tieneCamaraFrigorifica;
    }

    public double getCapacidadCargaToneladas() {
        return this.capacidadCargaToneladas;
    }

    public boolean isTieneCamaraFrigorifica() {
        return this.tieneCamaraFrigorifica;
    }

    @Override
    public int calcularAutonomia() {
        return (int) (this.capacidadCargaToneladas * 50);
    }

    @Override
    public String toString() {
        String camara = this.tieneCamaraFrigorifica ? "sí" : "no";
        return String.format("%s - %.1ft - cámara frigorífica: %s",
                super.toString(), this.capacidadCargaToneladas, camara);
    }

    public double calcularCosteFlete(double precioPorTonelada) {
        return this.capacidadCargaToneladas * precioPorTonelada;
    }
}