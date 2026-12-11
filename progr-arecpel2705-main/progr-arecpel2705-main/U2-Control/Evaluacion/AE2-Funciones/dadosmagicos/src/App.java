import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el número de rondas que desea jugar (Entre 1 y 6)");
        int numeroRondas = sc.nextInt();
        sc.nextLine();

        if (!comprobacionNumeroRondas(numeroRondas)) {
            System.out.println("El número de rondas debe ser entre 1 y 6");
        }

        boolean salir = true;
        int puntosUsuario;
        int puntosMaquina;
        int tiradaUsuario;
        int tiradaMaquina;

        while (salir) {
            for (int i = 1; i <= numeroRondas; i++) {
                System.out.println("RONDA NÚMERO: " + i);

                System.out.println("Realiza una predicción entre 3 y 18");
                int prediccion = sc.nextInt();
                sc.nextLine();
                if (!comprobacionPrediccionUsuario(prediccion)) {
                    System.out.println("Vuelve a intentarlo");
                    salir = false;
                }
                System.out.println("Vamos a comprobar que tanto se ha acercado el usuario...");


                System.out.println("La máquina está realizando su predicción...");
                System.out.println("La maquina predice " + prediccionMaquina());
                System.out.println("Vamos a comprobar que hanto ha acertado la maquina");

            }
        }

        sc.close();
        }

    // funcion para comprobar que las rondas son entre 1/6
    private static boolean comprobacionNumeroRondas(int ronda) {
        return ronda >= 1 && ronda <= 6;
    }

    // funcion para calcular cuanto es los 3 dados
    private static int tiroTresDadosUsuario(int sumaTirada) {
            for (int j = 0; j < 3; j++) {
            int tirada = (int) (Math.random() * 6) + 1;
            sumaTirada += tirada;
            }
            return sumaTirada;
        }

        private static int tiroTresDadosMaquina(int sumaTirada) {
            for (int j = 0; j < 3; j++) {
            int tirada = (int) (Math.random() * 6) + 1;
            sumaTirada += tirada;
            }
            return sumaTirada;
        }


    // funcion para la prediccion que sea entre 3/18
    private static boolean comprobacionPrediccionUsuario(int prediccion) {
        return prediccion >= 3 && prediccion <= 18;
    }

    // funcion para la prediccion de la maquina
    private static int prediccionMaquina() {
        return (int) (Math.random() * 18) + 3;
    }

    // funcion para calcular la puntuacion de cada jugador en cada ronda
    private static int calculaPuntuacionUsuario(int puntosUsuario){
        int prediccion;
        System.out.println("Vamos ha comprobar que tanto se ha acercado el usuario...");
                /* if (tiroTresDadosUsuario() - prediccion == 0) {
                    System.out.println("Acierto, suma 12 puntos");
                    puntosUsuario += 12;
                } else if (tiroTresDadosUsuario() - prediccion == 1) {
                    System.out.println("Difiere en 1, suma 9 puntos");
                    puntosUsuario += 9;
                } else if (tiroTresDadosUsuario() - prediccion == 2) {
                    System.out.println("Difiere en 1, suma 9 puntos");
                    puntosUsuario += 6;
                } else if (tiroTresDadosUsuario() - prediccion == 3) {
                    System.out.println("Difiere en 1, suma 9 puntos");
                    puntosUsuario += 3;
                } else if (tiroTresDadosUsuario() - prediccion == 4) {
                    System.out.println("Difiere en 1, suma 9 puntos");
                    puntosUsuario += 2;
                } else if (tiroTresDadosUsuario() - prediccion >= 5) {
                    System.out.println("Difiere en 1, suma 9 puntos");
                    puntosUsuario += 1;
                } */
            return puntosUsuario;
    }

    private static int calculaPuntuacionMaquina(int puntuacion){
        return 0;
    }

    // funcion para ver que jugador tiene mayor puntuacion y que se haya acabado las rondas
    private static boolean terminaJuego() {
        return false;
    }
    // funcion para preguntar al usuario si quiere volvera jugar o salir (es un while y dentro un for)
}
