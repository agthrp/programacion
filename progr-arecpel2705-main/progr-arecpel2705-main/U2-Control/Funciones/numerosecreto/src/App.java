/*Vamos a implementar un programa que simule un concurso de adivinanzas de números. El
objetivo es que el usuario intente adivinar un número secreto generado por el ordenador,
siguiendo estas reglas:
● El ordenador genera un número secreto entre 1 y 100.
● El jugador tiene un máximo de 10 intentos para adivinarlo.
● Tras cada intento, el programa debe indicar:
○ Si el número ingresado es mayor que el secreto → “El número es menor”.
○ Si el número ingresado es menor que el secreto → “El número es mayor”.
○ Si el número es correcto → Felicitar al jugador y terminar el juego.
● Al finalizar el juego (acierto o agotamiento de intentos), se mostrará:
○ Número de intentos utilizados.
○ Mensaje final según el rendimiento:
■ Adivinado en ≤5 intentos → “Muy buen ojo”.
■ Adivinado en 6-10 intentos → “Bien jugado”.
■ No adivinado → “Suerte para la próxima”.
El programa debe utilizar funciones para estructurar la lógica. Se proponen las siguientes
funciones a implementar:
generarNumeroSecreto() → Genera un número aleatorio entre 1 y 100.
leerIntento() → Pide al jugador un número y valida que esté entre 1 y 100.
comprobarIntento(int secreto, int intento) → Devuelve true si el intento coincide con el
número secreto, false en caso contrario.
mostrarPista(int secreto, int intento) → Indica si el número ingresado es mayor o menor que
el secreto.
mostrarResultado(int intentosUsados, boolean acertado) → Muestra el mensaje final según
el rendimiento */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int intentos = 0;
        int numeroSecreto = generarNumeroSecreto(1, 100);

        System.out.println("Dime un numero del 1 al 100");
        int numero = sc.nextInt();
        sc.nextLine();

        while () {
            int intento = leerIntento(sc, Adivi)
            intentos++;
            if (comprobarIntento(numeroSecreto, intento)) {
                // finaliza el juego
            } else {
                /
            }
        }

        sc.close();
    }

    private static int generarNumeroSecreto(int desde, int hasta) {
        int totalValores = hasta - desde + 1;
        int aleatorio = ((int) Math.floor(Math.random() * totalValores)) + desde;
        System.out.println(aleatorio);

        return aleatorio;
        }

    private static int leerIntento(Scanner sc, String mensaje) {
        System.out.println(mensaje);
        return 0;
    }

    private static int comprobarIntento(int secreto, int intento){

    }

    private static xxx mostrarPista(){

    }

    private static int mostrarResultado(int intentosUsados, boolean acertado){

    }
}
