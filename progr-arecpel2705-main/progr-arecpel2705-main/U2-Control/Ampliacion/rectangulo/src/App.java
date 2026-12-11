import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*
         * Escribe un programa que pinte por pantalla un rectángulo hueco de 4
         * caracteres de ancho
         * por 3 de alto y, a continuación, un menú que permita agrandarlo o achicarlo o
         * cambiar su
         * orientación. Cada vez que el rectángulo se agranda, se incrementa en 1 tanto
         * su anchura
         * como su altura. Cuando se achica, se decrementa en 1 su anchura y altura. El
         * valor mínimo
         * de la altura es 2.
         ****
         *  *
         ****
         * Agrandar (1)
         * Achicar (2)
         * Salir (0)
         ***
         ***
         * Agrandar (1)
         * Achicar (2)
         * Salir (0)
         * Operación no permitida
         ***
         ***
         * Agrandar (1)
         * Achicar (2)
         * Salir (0)
         ****
         *  *
         ****
         * Agrandar (1)
         * Achicar (2)
         * Salir (0)
         *****
         *   *
         *   *
         *****
         */

        final int agrandar = 1;
        final int achicar = 2;
        final int salir = 0;
        int alto = 3;
        int ancho = 4;
        boolean final = true;

        while (final) {
            System.out.println("Para agrandar ponga 1; para achicar ponga 2 y para salir pulse 0");
            System.out.println("¿Qué quiere hacer?");
            int pulsacion = sc.nextInt;
            sc.nextLine();

            switch (pulsacion) {
                case agrandar:
                    ancho++;
                    alto++;
                    break;
                case achicar:
                    if (alto > 2) {
                        ancho--;
                        alto--;
                    } else {
                        System.out.println("Operación no permitida");
                    }
                    break;
                case salir:
                    final = false;
                    break;
                default:
                    System.out.println("Operación no permitida");
            }

            for (int i = 0; i < alto; i++) {
                for (int j = 0; j < ancho; j++) {
                    if (i == 0 || i == alto - 1 || j == 0 || j == ancho - 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }
}
