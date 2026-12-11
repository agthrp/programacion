/* Proyecto 4-instrumentos
Define la siguiente jerarquía de clases para modelar diferentes tipos de instrumentos
musicales:
● La clase Instrumento tiene los atributos nombre (String), origen (String) y
anioFabricacion (int). Incluye un constructor con todos los atributos, sus getters
y el método afinar() que genera el mensaje "Afinando el [nombre]...".
● La clase Guitarra hereda de Instrumento y añade el atributo numeroCuerdas
(int). Incluye un constructor con todos los atributos, su getter y el método
rasguear() que genera el mensaje "¡Rasgueo en la guitarra
[nombre]!".
● La clase Piano hereda de Instrumento y añade el atributo numeroTeclas (int).
Incluye un constructor con todos los atributos, su getter y el método
tocarAcorde() que genera el mensaje "Tocando un acorde en el piano
[nombre].".
● La clase Bateria hereda de Instrumento y añade el atributo numeroPlatos
(int). Incluye un constructor con todos los atributos, su getter y el método
tocarRedoble() que genera el mensaje "¡Redoble en la batería
[nombre]!".
En la clase App crea un objeto de cada tipo, muestra su información con afinar() y llama
al método propio de cada subclase. */

public class App {
    public static void main(String[] args) throws Exception {
        Guitarra g = new Guitarra("QSEFS", "dssfcse", 2010, 1);
        Piano p = new Piano("DSSCs", "sdffvsrw", 2001, 80);
        Bateria b = new Bateria("RFWEf", "DSFSFVRG", 1669, 2);

        System.out.println(g.rasquear());
        System.out.println(p.tocarAcorde());
        System.out.println(b.tocarRedoble());
    }
}
