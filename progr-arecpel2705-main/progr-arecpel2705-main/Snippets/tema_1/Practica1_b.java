package tema_1;
import java.util.Scanner;

public class Practica1_b {
    public static void main(String[] args) {
        // tienes que poner en la terminal lo que quieres sacar y lo imprime
        Scanner scanner = new Scanner(System.in);
        // para que funcione tiene que estar el texto antes que el valor numérico

        // ejerciceo de que ponmga "introduzca tal"
        // int es para numeros enteros y string carácteres
        System.out.println("Dime tu nombre");
        String nombre = scanner.nextLine();
        // System.out.println(nombre); ----- ariba mejorado
        System.out.println("Dime tu edad");
        int edad = scanner.nextInt();
        // System.out.println(edad);      ----- arriba mejorado  

        // otra forma que con lo anterior ya pone directamente los datos
        System.out.println("Tu nombre es " + nombre);
        // System.out.println(nombre); ----lo de arriba es mejorado

        System.out.println("Tu edad es " + edad);
        // System.out.println(edad); ----lo de arriba es mejorado
    }
}
