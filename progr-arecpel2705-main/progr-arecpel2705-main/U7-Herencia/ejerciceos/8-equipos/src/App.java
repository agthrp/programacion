/* Proyecto 8-equipos
Define la siguiente jerarquía de clases para modelar diferentes tipos de equipos deportivos:
● La clase Jugador tiene los atributos nombre (String), edad (int) y dorsal (int).
Incluye un constructor con todos los atributos, sus getters y el método
presentarse() que genera el mensaje "Soy [nombre], tengo [edad] años
y llevo el dorsal [dorsal].".
● La clase Equipo tiene los atributos nombre (String), ciudad (String) y jugadores
(List<Jugador>). Incluye dos constructores:
○ Un constructor completo con nombre y ciudad, que inicialice la lista de
jugadores vacía.
○ Un constructor reducido solo con nombre, que inicialice ciudad como
"Desconocida" y la lista de jugadores vacía.
● Incluye sus getters, el método ficharJugador(Jugador j) que añade un
jugador a la lista, el método listarJugadores() que genera un texto con el
nombre del equipo y la información de cada jugador llamando a presentarse(), y
el método obtenerNumeroJugadores() que devuelve el número de jugadores del
equipo.
● La clase EquipoProfesional hereda de Equipo y añade el atributo
presupuesto (double). Incluye dos constructores equivalentes a los de Equipo
añadiendo presupuesto. Incluye su getter y el método mostrarPresupuesto()
que genera el mensaje "El equipo [nombre] tiene un presupuesto de
[presupuesto]€.".
● La clase EquipoAficionado hereda de Equipo y añade el atributo cuotaSocio
(double). Incluye dos constructores equivalentes a los de Equipo añadiendo
cuotaSocio. Incluye su getter y el método mostrarCuota() que genera el
mensaje "La cuota de socio del equipo [nombre] es de
[cuotaSocio]€/mes.".
En la clase App crea un objeto de cada subclase, fíchales al menos tres jugadores a cada
uno, muestra la lista de jugadores con listarJugadores() y llama al método propio de
cada subclase. */

public class App {
    public static void main(String[] args) throws Exception {
        
    }
}
