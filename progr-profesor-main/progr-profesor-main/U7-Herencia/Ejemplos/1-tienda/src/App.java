public class App {
    public static void main(String[] args) throws Exception {
        Movil movil = new Movil("Apple", "Iphone 17", 929, "1234");
        System.out.println(movil.getPinSim());
        System.out.println(movil.info());

        Tablet tablet = new Tablet("Xiaomi", "13", 300);
        System.out.println(tablet.info());

        Portatil portatil = new Portatil("Dell", "500XT", 800);
        System.out.println(portatil.info());
    }
}
