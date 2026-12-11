package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp23_8{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // factura de la luz: potencia (0 y 5) consumo (0-200) DECIMALES
        // 1 potencia = 2.5 // cada kwh = 0.75

        System.out.println("Dime tu potencia contratada (0-5)");
        double poten = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Dime tu consumo (0-200)");
        double consu = scanner.nextDouble();
        scanner.nextLine();

        // ponemos variables booleanes para separar cada concepto
        boolean condi1 = consu > 90 && poten > 3;
        boolean condi2 = consu > 150 || poten > 4;

        if (!condi1 || !condi2) {
            System.out.println("Introduzca valores válidos");
        } else if (condi1) {
            System.out.println("Se le aplicara un sobrecoste de 7€");
        } else if (condi2) {
            System.out.println("Se le aplicará un sobrecoste de 9€");
        }
    }
}