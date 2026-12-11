import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Movil movil1 = new Movil("Apple", "Iphone 17", 929, "1234");
        // System.out.println(movil1.getPinSim());
        // System.out.println(movil1.toString());
        // System.out.println("El precio final es " + movil1.calcularPrecio());

        Movil movil2 = new Movil("Apple", "Iphone 10", 200, "5678");
        // System.out.println(movil2.getPinSim());
        // System.out.println(movil2.toString());
        // System.out.println("El precio final es " + movil2.calcularPrecio());

        Tablet tablet = new Tablet("Xiaomi", "13", 300);
        // System.out.println(tablet.toString());
        // System.out.println("El precio final es " + tablet.calcularPrecio());

        Portatil portatil = new Portatil("Dell", "500XT", 800);
        // System.out.println(portatil.toString());
        // System.out.println("El precio final es " + portatil.calcularPrecio());

        List<Movil> moviles = new ArrayList<>();
        moviles.add(movil1);
        moviles.add(movil2);
        for (Movil movil : moviles) {
            System.out.println(movil.toString());
        }

        List<Tablet> tablets = new ArrayList<>();
        tablets.add(tablet);
        for (Tablet t : tablets) {
            System.out.println(t.toString());
        }

        List<Dispositivo> dispositivos = new ArrayList<>();
        dispositivos.add(portatil);
        dispositivos.add(movil1);
        dispositivos.add(movil2);
        dispositivos.add(tablet);
        for (Dispositivo dispositivo : dispositivos) {
            System.out.println(dispositivo.toString());
            System.out.println(dispositivo.calcularPrecio());
        }
    }
}
