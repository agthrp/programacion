/*Vas a implementar un programa que simula que un jugador intenta escapar de una
mazmorra llena de obstáculos y trampas.
Las reglas del juego son las siguientes:
1. El jugador empieza con 10 puntos de vida.
2. La mazmorra tiene 5 habitaciones consecutivas.
3. En cada habitación ocurre un desafío aleatorio, mostrando un mensaje indicando de
qué desafío se trata. Puede ser cualquiera de los siguientes:
○ Trampa: resta 1–3 puntos de vida (aleatoriamente).
○ Monstruo: el jugador lanza un dado de 6 caras para intentar esquivar.
■ Si saca ≤3, pierde 2 puntos de vida.
■ Si saca >3, no pierde vida.
○ Tesoro: gana 1 punto de vida (máximo 10).
4. Después de cada habitación, se debe mostrar:
○ Puntos de vida restantes.
○ Número de habitación actual.
5. El juego termina si:
○ El jugador alcanza la salida (habitación 5) → gana.
○ Sus puntos de vida llegan a 0 → pierde.
Para resolver este problema debes utilizar al menos 5 funciones. */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int vida = 10;
        int habitacion = 1;

        while (vida > 0 && habitacion <= 5) {
            System.out.println("Entrando en la habitación " + habitacion + "...");
            vida = desafio(vida);
            mostrarEstado(vida, habitacion);
            if (vida <= 0) {
                System.out.println("Has perdido todas tus vidas. ¡Juego terminado!");
                break;
            }
            if (habitacion == 5) {
                System.out.println("¡Has alcanzado la salida de la mazmorra! ¡Felicidades, has ganado!");
                break;
            }
            habitacion++;
        }
    }
    private static int trampa(int vida) {
        int dano = (int)(Math.random() * 3) + 1;
        vida -= dano;
        System.out.println("Has caído en una trampa y has perdido " + dano + " puntos de vida.");
        return vida;
    }
    private static int monstruo(int vida) {
        int dado = (int)(Math.random() * 6) + 1;
        if (dado <= 3) {
            vida -= 2;
            System.out.println("Has encontrado un monstruo y has perdido 2 puntos de vida.");
        } else {
            System.out.println("Has encontrado un monstruo pero lo has esquivado.");
        }
        return vida;
    }
    private static int tesoro(int vida) {
        if (vida < 10) {
            vida++;
            System.out.println("Has encontrado un tesoro y has ganado 1 punto de vida.");
        } else {
            System.out.println("Has encontrado un tesoro pero ya tienes la vida al máximo.");
        }
        return vida;
    }
    private static int desafio(int vida) {
        int desafio = (int)(Math.random() * 3);
        switch (desafio) {
            case 0:
                vida = trampa(vida);
                break;
            case 1:
                vida = monstruo(vida);
                break;
            case 2:
                vida = tesoro(vida);
                break;
        }
        return vida;
    }
    private static void mostrarEstado(int vida, int habitacion) {
        System.out.println("Puntos de vida restantes: " + vida);
        System.out.println("Número de habitación actual: " + habitacion);
    }
}