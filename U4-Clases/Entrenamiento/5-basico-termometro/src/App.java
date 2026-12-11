public class App {
    public static void main(String[] args) throws Exception {
        Termometro termometro1 = new Termometro("TFA", 20.0, 50.0, -10.0);
        Termometro termometro2 = new Termometro("Braun", 25.0, 40.0, 0.0);

        System.out.println(termometro1.info());
        System.out.println(termometro2.info());

        termometro1.subirTemperatura(35.0);
        termometro2.bajarTemperatura(30.0);

        termometro2.subirTemperatura(35.0);
        termometro2.bajarTemperatura(30.0);

        termometro2.subirTemperatura(35.0);
        termometro1.bajarTemperatura(30.0);

        termometro1.subirTemperatura(35.0);
        termometro1.bajarTemperatura(30.0);

        System.out.println(termometro1.info());
        System.out.println(termometro2.info());
    }
}
