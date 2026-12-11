// implementa un programa que dado un número del1 al 7 nos indique qué dia de la semana se trata
// para ello implementa y usa una funcion que reciba un num entero y devuelva una cadeda de carácteres con
// el nombre del día.

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime un numero del 1 al 7...");
        int num = sc.nextInt();
        sc.nextLine();

        String texto =  traduceDia(num);
        System.out.println(texto);

        sc.close();
    }

    private static String traduceDia(int numDia) {
        String textoDia = "";
        switch (numDia) {
            case 1:
            textoDia = "Lunes";
                break;
            case 2:
            textoDia = "Martes";
                break;
            case 3:
            textoDia = "Miércoles";
                break;
            case 4:
            textoDia = "Jueves";
                break;
            case 5:
            textoDia = "Viernes";
                break;
            case 6:
            textoDia = "Sábado";
                break;
            case 7:
            textoDia = "Domingo";
                break;
            default:
                break;
        }
        return textoDia;
    }
}
