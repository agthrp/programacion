import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // solicitamos los datos al usuario
        System.out.print("Dime el numero de lotes a inspeccionar: ");
        int num_lotesInspeccionar = sc.nextInt();
        sc.nextLine();

        System.out.print("Dime la cantidad de piezas por lote: ");
        int num_piezasLote = sc.nextInt();
        sc.nextLine();

        System.out.print("Dime el número de piezas defectuosas: ");
        int num_piezasDefectuosas = sc.nextInt();
        sc.nextLine();

        // variables
        int i = 301;
        int lotesInspeccionandose = i + num_lotesInspeccionar;
        int num_pieza = 1;
        int probabilidadDefectuosa = 30;
        int x = 100;
        int y = 1;
        int j = 1; // numero de pieza
        int defectuosa = 0;
        int no_apto = 0;
        boolean salir = true;

        // empezamos bucle general
        while (salir) {
            for (i = 301; i < lotesInspeccionandose; i++) {
                defectuosa = 0;
                System.out.println("---LOTE Nº" + i + "(" + num_piezasLote + " Piezas)");

                // segundo bucle para generar como es cada pieza
                for (int z = 1; z <= num_piezasLote; z++) {
                    int aleatorio = ((int) Math.floor(Math.random() * x)) + y;
                    if (aleatorio >= 1 && aleatorio <= 30) {
                        System.out.println("Pieza nº" + z + " Defectuosa");
                        defectuosa++;
                    } else {
                        System.out.println("Pieza nº" + z + " Correcta");
                    }

                }
                System.out.println("Total defectuosas: " + defectuosa);
                if (defectuosa > num_piezasDefectuosas) { // vemos cuales son defectuosas y cuales no
                    System.out.println("ESTADO: NO APTO");
                    no_apto++;
                    if (no_apto == 3) {
                        salir = false;
                    }
                } else {
                    System.out.println("ESTADO: APTO");
                }
                System.out.println("");
                System.out.println("Pulse para continuar con el siguiente lote...");
                sc.nextLine();
            }
            salir = false;
        }

        sc.close();
    }
}
