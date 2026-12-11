/* Proyecto 3-empleados
Define la siguiente jerarquía de clases para modelar diferentes tipos de empleados:
● La clase Empleado tiene los atributos nombre (String), apellidos (String) y
salarioBase (double). Incluye un constructor con todos los atributos, sus getters y
el método fichar() que genera el mensaje "[nombre] [apellidos] ha
fichado.".
● La clase Programador hereda de Empleado y añade el atributo
lenguajePrincipal (String). Incluye un constructor con todos los atributos, su
getter y el método programar() que genera el mensaje "[nombre] está
programando en [lenguajePrincipal].".
● La clase Disenador hereda de Empleado y añade el atributo software (String),
que representa el software de diseño que utiliza. Incluye un constructor con todos los
atributos, su getter y el método disenar() que genera el mensaje "[nombre]
está diseñando con [software].".
En la clase App crea un objeto de cada tipo, muestra su información con fichar() y llama
al método propio de cada subclase. */

public class App {
    public static void main(String[] args) throws Exception {
        Empleado e = new Empleado("Deivi", "null", 500);
        Programador p = new Programador("Dari", "Payo", 1000, "Java");
        Disenador d = new Disenador("Vio", "Queso", 150, "Linuz");

        System.out.println(e.fichar());

        System.out.println(p.fichar());
        System.out.println(p.programar());

        System.out.println(d.fichar());
        System.out.println(d.disenar());
    }
}
