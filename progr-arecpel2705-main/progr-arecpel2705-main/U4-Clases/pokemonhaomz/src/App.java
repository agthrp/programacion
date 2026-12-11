/* Reto: El Centro Pokémon Básico
Enfoque: Gestión de salud con un menú sencillo (Igual al de la Cuenta Bancaria).

El reto: Crea una aplicación para gestionar la salud de un único Pokémon. El usuario podrá ver su salud, curarlo o restarle vida si ha tenido un combate.

Clase Pokemon:

Atributos: nombre (String) y salud (double o int).

Constructor: Debe recibir el nombre y la salud inicial.

Método curar(cantidad): Suma la cantidad a la salud actual.

Método recibirDanio(cantidad): Resta la cantidad a la salud actual (solo si tiene suficiente vida, igual que el "retirar" del banco).

Método getSalud(): Devuelve la salud actual.

Clase App:

Pide al usuario el nombre del Pokémon y su salud inicial por teclado.

Crea el objeto Pokemon.

Crea un bucle do-while con un menú de opciones:

Consultar salud.

Curar Pokémon (Ingresar vida).

Recibir daño (Quitar vida).

Salir.

Usa un switch para manejar las opciones y llama a los métodos de la clase Pokemon. */

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}
