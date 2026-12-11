import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Constantes para precios
        final double PRECIO_TRAMO_PUNTA = 0.25;
        final double PRECIO_TRAMO_LLANO = 0.18;
        final double PRECIO_TRAMO_VALLE = 0.12;

        // Constantes para umbral y penalización
        final int UMBRAL_PARA_PENALIZACION = 16;
        final int PRECIO_PENALIZACION = 6;

        // Solicita el número de dias a calcular
        System.out.print("Días a calcular...");
        int numeroDias = scanner.nextInt();
        scanner.nextLine();

        // Acumulador de días de alto consumo
        int numeroDiasAltoConsumo = 0;
        double costeBasico = 0;
        double costePenalizacion = 0;

        // double costefinal = 0;

        for (int dia = 1; dia <= numeroDias; dia++) {
            // Cálculo de los kW consumidos en cada tramo horario
            int kwTramoPunta = ((int) Math.floor(Math.random() * 7)) + 3;
            double precioDiaPunta = PRECIO_TRAMO_PUNTA * kwTramoPunta;
            int kwTramoLlano = ((int) Math.floor(Math.random() * 7)) + 3;
            double precioDiaLlano = PRECIO_TRAMO_LLANO * kwTramoLlano;
            int kwTramoValle = ((int) Math.floor(Math.random() * 7)) + 3;
            double precioDiaValle = PRECIO_TRAMO_VALLE * kwTramoValle;

            // Acumula el coste básico
            double precioDia = precioDiaLlano + precioDiaValle + precioDiaPunta;
            costeBasico += precioDia;

            // Posible penalización por superar el umbral
            int kwDia = kwTramoLlano + kwTramoPunta + kwTramoValle;
            if (kwDia > UMBRAL_PARA_PENALIZACION) {
                costePenalizacion += PRECIO_PENALIZACION;
                numeroDiasAltoConsumo++;
            }
        }
        
        double costefinal = costeBasico + costePenalizacion;
        
        // Resumen final
        System.out.println("INFORME FINAL DE CONSUMO");
        System.out.println("Nº de días: " + numeroDias);
        System.out.println("Coste básico: " + costeBasico);
        System.out.println("Coste penalizacion: " + costePenalizacion);
        System.out.println("Coste final: " + costefinal);
        System.out.println("Nº de días de alto consumo: " + numeroDiasAltoConsumo);

        scanner.close();
    }
}
