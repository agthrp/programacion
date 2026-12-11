package tema_2;

import java.util.Scanner;

public class prac5 {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            // Que el usu introduzca su rol

            System.out.println("Dime tu rol");
            String rol = scanner.nextLine();

            
            if (rol.equals("admin")) {
                System.out.println("Tienes acceso total");
            }
            else if (rol.equals("editor")) {
                System.out.println("Tienes acceso ilimitado a la edición");
            }
            else if (rol.equals("invitado")) {
                System.out.println("Tienes acceso de solo lectura");
            }
            else if (!rol.equals("admin") || !rol.equals("editor") || !rol.equals("invitado")) {
                System.out.println("Rol no reconocido");
            }
    }
}
