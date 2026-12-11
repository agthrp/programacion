public class App {
    public static void main(String[] args) {

        // Constructor completo
        Camara c1 = new Camara(108, 1.6);
        SmartphoneGamaAlta sga1 = new SmartphoneGamaAlta("Samsung", 
                                                          "Galaxy S23", 
                                                          256, c1, 120);
        System.out.println(sga1.mostrarEspecificaciones());
        System.out.println(sga1.activarModoJuego());

        System.out.println("---");

        // Constructor reducido
        SmartphoneGamaAlta sga2 = new SmartphoneGamaAlta("OnePlus", 
                                                          "11 Pro", 
                                                          128, 144);
        System.out.println(sga2.mostrarEspecificaciones());
        System.out.println(sga2.activarModoJuego());

        System.out.println("---");

        // Constructor completo
        Camara c2 = new Camara(48, 2.0);
        SmartphoneGamaMedia sgm1 = new SmartphoneGamaMedia("Xiaomi", 
                                                            "Redmi Note 12",
                                                            128, c2, 5000);
        System.out.println(sgm1.mostrarEspecificaciones());
        System.out.println(sgm1.activarAhorroBateria());

        System.out.println("---");

        // Constructor reducido
        SmartphoneGamaMedia sgm2 = new SmartphoneGamaMedia("Motorola", 
                                                            "Moto G73", 
                                                            256, 4200);
        System.out.println(sgm2.mostrarEspecificaciones());
        System.out.println(sgm2.activarAhorroBateria());
    }
}