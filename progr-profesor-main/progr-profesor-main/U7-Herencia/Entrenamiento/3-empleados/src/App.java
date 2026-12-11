public class App {
    public static void main(String[] args) {

        Programador p = new Programador("Ana", "García López", 
                                        2500.00, "Java");
        System.out.println(p.fichar());
        System.out.println(p.programar());

        System.out.println("---");

        Disenador d = new Disenador("Luis", "Martínez Ruiz", 
                                    2200.00, "Figma");
        System.out.println(d.fichar());
        System.out.println(d.disenar());
    }
}