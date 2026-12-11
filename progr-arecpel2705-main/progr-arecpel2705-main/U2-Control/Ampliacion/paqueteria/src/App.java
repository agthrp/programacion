import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        /*Una empresa de paquetería tiene 3 tipos de paquetes y una flota de furgonetas. Esta
        empresa nos ha solicitado un aplicativo para distribuir los paquetes en furgonetas.
        Inicialmente se solicita al usuario el número de cajas disponibles para cada tipo:
        ● Caja A: Peso 10 kg
        ● Caja B: Peso 5 kg
        ● Caja C: Peso 2 kg
        Cada una de las furgonetas tiene una capacidad máxima de 100 kg. Las furgonetas siempre
        deben llenarse siguiendo el siguiente orden de prioridad, para optimizar el espacio:
        1. Cajas A (las más pesadas).
        2. Cajas B.
        3. Cajas C (las más ligeras).
        Una vez que una furgoneta está llena (o no queda inventario), se pasa a la siguiente
        furgoneta. Para cada furgoneta utilizada, se debe mostrar un resumen claro:
        --- FURGONETA N ---
        Peso Total Cargado: XX kg
        Cajas A: X unidades
        Cajas B: Y unidades
        Cajas C: Z unidades
        --------------------
        INVENTARIO RESTANTE:
        Cajas A: X unidades
        Cajas B: Y unidades
        Cajas C: Z unidades
        La aplicación finaliza cuando se hayan distribuido en furgonetas todos los paquetes */

        System.out.print("Ingrese el número de cajas A (10 kg): ");
        int cajasA = sc.nextInt(); 
        sc.nextLine();
        System.out.print("Ingrese el número de cajas B (5 kg): ");
        int cajasB = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese el número de cajas C (2 kg): ");
        int cajasC = sc.nextInt();
        sc.nextLine();

        final int CAPACIDAD_FURGONETA = 100;
        int numeroFurgoneta = 1;

        while (cajasA > 0 || cajasB > 0 || cajasC > 0) {
            int pesoCargado = 0;
            int cargadasA = 0;
            int cargadasB = 0;
            int cargadasC = 0;

            // Cargar cajas A
            while (cajasA > 0 && pesoCargado + 10 <= CAPACIDAD_FURGONETA) {
                pesoCargado += 10;
                cajasA--;
                cargadasA++;
            }

            // Cargar cajas B
            while (cajasB > 0 && pesoCargado + 5 <= CAPACIDAD_FURGONETA) {
                pesoCargado += 5;
                cajasB--;
                cargadasB++;
            }

            // Cargar cajas C
            while (cajasC > 0 && pesoCargado + 2 <= CAPACIDAD_FURGONETA) {
                pesoCargado += 2;
                cajasC--;
                cargadasC++;
            }

            // Mostrar resumen de la furgoneta
            System.out.println("--- FURGONETA " + numeroFurgoneta + " ---");
            System.out.println("Peso Total Cargado: " + pesoCargado + " kg");
            System.out.println("Cajas A: " + cargadasA + " unidades");
            System.out.println("Cajas B: " + cargadasB + " unidades");
            System.out.println("Cajas C: " + cargadasC + " unidades");
            System.out.println("--------------------");

            // Mostrar inventario restante
            System.out.println("INVENTARIO RESTANTE:");
            System.out.println("Cajas A: " + cajasA + " unidades");
            System.out.println("Cajas B: " + cajasB + " unidades");
            System.out.println("Cajas C: " + cajasC + " unidades");
            System.out.println();

            numeroFurgoneta++;
        }
        sc.close();
    }
}
