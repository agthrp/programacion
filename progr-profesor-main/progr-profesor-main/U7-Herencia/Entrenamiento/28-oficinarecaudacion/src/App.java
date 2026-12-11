public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("TEST");
        System.out.println("---------");
        System.out.println("PERSONAS");
        Persona p1 = new Persona("11111111A", "Pablo", "Ruiz Picasso");
        Persona p2 = new Persona("22222222B", "Diego", "Rodríguez de Silva y Velázquez");
        Persona p3 = new Persona("33333333C", "Francisco", "de Goya y Lucientes");
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
        System.out.println("---------");
        System.out.println("VIVIENDAS");
        Vivienda piso = new Piso("AAA111", 2010, 12, p1);
        Vivienda adosado = new Adosado("BBB222", 2015, p2);
        Vivienda parcela = new Parcela("CCC333", 2010, 300, p3);
        System.out.println(piso.toString());
        System.out.println(adosado.toString());
        System.out.println(parcela.toString());
        System.out.println("---------");
        System.out.println("NUEVOS HABITANTES");
        piso.registrarPersona(p1);
        piso.registrarPersona(p2);
        adosado.registrarPersona(p2);
        adosado.registrarPersona(p3);
        parcela.registrarPersona(p3);
        parcela.registrarPersona(p1);
        System.out.println(piso.toString());
        System.out.println(adosado.toString());
        System.out.println(parcela.toString());
        System.out.println("---------");
    }
}
