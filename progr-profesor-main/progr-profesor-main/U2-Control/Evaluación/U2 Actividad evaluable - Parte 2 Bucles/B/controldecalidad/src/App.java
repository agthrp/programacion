import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Constantes
        final int PROBABILIDAD_PIEZA_DEFECTUOSA = 20;
        final int LOTES_CONSECUTIVOS_NO_APTOS_PARA_DETENER_INSPECCION = 2;
        final int PREFIJO_CODIGO_LOTE = 200;

        // Entrada de datos
        System.out.print("Número de lotes a inspeccionar... ");
        final int numeroLotes = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Número de piezas por lote... ");
        final int numeroPiezasPorLote = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Número de piezas defectuosas como máximo para cada lote... ");
        final int numeroPiezasDefectuosasMaximasPorLote = scanner.nextInt();
        scanner.nextLine();

        // Acumuladores y contadores
        int loteActual = 0;
        int lotesConsecutivosNoAptos = 0;

        do {
            loteActual++;

            // Cabecera del lote
            int codigoLoteActual = PREFIJO_CODIGO_LOTE + loteActual;
            System.out.println("--- LOTE Nº" + codigoLoteActual + " (" + numeroPiezasPorLote + " piezas)" + " ---");

            // Proceso de inspección del lote
            int piezasDefectuosasPorLote = 0;
            for (int pieza = 1; pieza <= numeroPiezasPorLote; pieza++) {
                int aleatorio = ((int) Math.floor(Math.random() * 100)) + 1;
                String estadoPieza = "Correcta";
                if (aleatorio <= PROBABILIDAD_PIEZA_DEFECTUOSA) {
                    estadoPieza = "Defectuosa";
                    piezasDefectuosasPorLote++;
                }
                System.out.println("Pieza nº" + pieza + " " + estadoPieza);
            }

            // Resultados del lote
            System.out.println("Total defectuosas: " + piezasDefectuosasPorLote);
            if (piezasDefectuosasPorLote < numeroPiezasDefectuosasMaximasPorLote) {
                System.out.println("ESTADO: APTO");
                lotesConsecutivosNoAptos = 0;
            } else {
                System.out.println("ESTADO: NO APTO");
                lotesConsecutivosNoAptos++;
            }

            // Comprobación de fin de inspección del lote
            if (lotesConsecutivosNoAptos == LOTES_CONSECUTIVOS_NO_APTOS_PARA_DETENER_INSPECCION) {
                // Error en la cadena de producción
                System.out.println("ALARMA");
                System.out.println("Se han detectado " + LOTES_CONSECUTIVOS_NO_APTOS_PARA_DETENER_INSPECCION
                        + " lotes consecutivos defectuosos. Es necesario revisar el proceso de producción.");
            } else {
                // Siguiente lote
                System.out.print("Pulse para continuar con el siguiente lote...");
                scanner.nextLine();
            }

        } while (loteActual < numeroLotes
                && lotesConsecutivosNoAptos < LOTES_CONSECUTIVOS_NO_APTOS_PARA_DETENER_INSPECCION);

        scanner.close();
    }
}
