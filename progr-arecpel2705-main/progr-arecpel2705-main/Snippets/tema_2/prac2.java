package tema_2;

import java.util.Scanner;

public class prac2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // simulacion de sist q pida usu y contra

        System.out.println("Dime tu nombre de usuario");
        String usu = scanner.nextLine();

        System.out.println("Dime tu contraseña");
        int contra = scanner.nextInt();
        scanner.nextLine();

        // recordatorio de que el .equals es lo mismo que == pero para letras
        if (usu.equals("admin") && contra == 1234) {
            System.out.println("Acceso permitido");
        }
        
        // la exclamacion se pondra al principio con las expresiones letrinas
        else if (!usu.equals("admin") && contra == 1234) {
            System.out.println("Usuario incorrecto");
        }

        else if (usu.equals("admin") && contra != 1234) {
            System.out.println("Contraseña incorrecta");
        }

        else if (!usu.equals("admin") && contra != 1234) {
            System.out.println("Acceso denegado");
        }
    }
    
}
