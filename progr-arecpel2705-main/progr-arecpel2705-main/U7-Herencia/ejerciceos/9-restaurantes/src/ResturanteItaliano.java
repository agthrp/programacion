public class ResturanteItaliano extends Restaurante {
    private String regionItalia;

    public ResturanteItaliano(String nombre, String direccion, String regionItalia) {
        super(nombre, direccion);
        this.regionItalia = regionItalia;
    }

    public ResturanteItaliano(String nombre, String regionItalia)  {
        super(nombre);
        this.regionItalia = regionItalia;
    }

    public String getRegionItalia() {
        return this.regionItalia;
    }

    public String mostrarEspecialidad() {
        return String.format("%s es un restaurante italiano especializado en la cocina de %s", 
            getNombre(),
            this.regionItalia
        );
    }
}
