import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int x = 10;
        int y = 2;
        double costeBasico = 0;
        int costePenalizacion = 0;
        double costeFinal = 0;
        int diasPenalizacion = 0;
        int umbral = 0;

        // pedimos los diaspara realizar el calculo
        System.out.print("Dime el número de días que quiere calcular: ");
        int dias = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= dias; i++) {
            System.out.println("Día " + i);
            // valor aleatorio entre 2 y 10 para los tramos..
            int tramo1 = ((int) Math.floor(Math.random() * x)) + y;
            System.out.println("Consumo diario del tramo 1 (punta): " + tramo1);
            System.out.println("PULSE PARA CONTINUAR...");
            sc.nextLine();

            int tramo2 = ((int) Math.floor(Math.random() * x)) + y;
            System.out.println("Consumo diario del tramo 2 (llano): " + tramo2);
            System.out.println("PULSE PARA CONTINUAR...");
            sc.nextLine();

            int tramo3 = ((int) Math.floor(Math.random() * x)) + y;
            System.out.println("Consumo diario del tramo 3 (valle): " + tramo3);
            System.out.println("PULSE PARA CONTINUAR...");
            sc.nextLine();

            // calculamos el umbral
            umbral = tramo1 + tramo2 + tramo3;

            // si supera el umbral = penalizacion de dia de alto consumo y 5€
            if (tramo1 < 15) { // coste basico
                costeBasico = costeBasico + 0.2;
            } else if (tramo2 < 15) {
                costeBasico = costeBasico + 0.15;
            } else if (tramo2 < 15) {
                costeBasico = costeBasico + 0.1;
            } else if (umbral >= 15) {
                System.out.println("Dia de alto consumo");
                diasPenalizacion++;
                costePenalizacion += 5;
            }
        }
        // calculamos el coste final
        costeFinal = costeBasico + costePenalizacion;
        System.out.println("INFORME FINAL DE CONSUMO");
        System.out.println("Nº de dias: " + dias);
        System.out.println("Coste básico " + costeBasico);
        System.out.println("Coste de penalización: " + costePenalizacion);
        System.out.println("Coste final: " + costeFinal);
        System.out.println("Número de días de alto consumo: " + diasPenalizacion);

        sc.close();
    }
}
