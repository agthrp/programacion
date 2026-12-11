package rp23;

import java.time.format.SignStyle;

import java.util.Scanner;
import java.util.zip.ZipEntry;

public class rp23_5{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // hacer que usu ponga contra
        // solicitar que ponga una nueva y se confirme 
        // 8 caracteres minimo y 16 max sino informar al usu

        System.out.println("Dime tu usuario");
        String usu = scanner.nextLine();

        System.out.println("Establece tu contraseña");
        String contra = scanner.nextLine();

        System.out.println("Repite tu contraseña");
        String contrarep = scanner.nextLine();
        
        // comprobamos que las contras sean iguales
        boolean contraiwa = contra.equals(contrarep);
        // ponemos las directrices de que sean tan largas como queremos
        boolean contraval = contra.length() >= 8 && contra.length() <= 16;
        
        if (!contraiwa) {
            System.out.println("Las contraseñas no son las mismas");
        } else if (!contraval) {
            System.out.println("La contraseña debe ser entre 8 y 16 caracteres");
        } else {
            System.out.println("Contraseña establecida");
        }
    }
}