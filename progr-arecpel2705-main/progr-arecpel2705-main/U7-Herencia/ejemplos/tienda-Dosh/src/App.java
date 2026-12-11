import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Movil movil1 = new Movil("Apple", "Iphone 17", 929, "1234");
        System.out.println(movil1.getPimSim());
        System.out.println(movil1.toString());
        System.out.println("El precio final es " + movil1.calcularPrecio());

        Movil movil2 = new Movil("Apple", "Iphone 147", 9229, "12344");
        System.out.println(movil2.getPimSim());
        System.out.println(movil2.toString());
        System.out.println("El precio final es " + movil2.calcularPrecio());

        Tablet tablet = new Tablet("Xiaomi", "13", 300);
        System.out.println(tablet.toString());
        System.out.println("El precio final es " + tablet.calcularPrecio());

        Tablet tablet2 = new Tablet("Xiaomi4", "133", 3300);
        System.out.println(tablet.toString());
        System.out.println("El precio final es " + tablet.calcularPrecio());

        Portatil portatil = new Portatil("Dell", "500XT", 800);
        System.out.println(portatil.toString());
        System.out.println("El precio final es " + portatil.calcularPrecio());

        Portatil portatil2 = new Portatil("Dell3", "5004XT", 8030);
        System.out.println(portatil.toString());
        System.out.println("El precio final es " + portatil.calcularPrecio());

        System.out.println(portatil.toString());

        System.out.println(" ");

        List<Movil> moviles = new ArrayList<>();
        moviles.add(movil1);
        moviles.add(movil2);

        for (Movil movil : moviles) {
            System.out.println(movil.toString());
        }

        System.out.println(" ");

        List<Dispositivo> dispositivos = new ArrayList<>();
        dispositivos.add(movil1);
        dispositivos.add(movil2);
        dispositivos.add(tablet);
        dispositivos.add(portatil);

        for (Dispositivo dispositivo : dispositivos) {
            System.out.println(dispositivo.toString());
        }
    }
}
