import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // validar si las credenciales son minimamente seguras
        // solicitar usu y contraseña
        // nombre long en 8-12 caracteres
        // contraseña long en 8-16 caract. y debe de tene uno de: *-_&
        // si se cumple el mensaje mostrar q es seguro sino mostrar exactamente que
        // falla

        System.out.println("Introduzca su nombre de usuario:");
        String usu = scanner.nextLine();

        System.out.println("Introduzca su contraseña:");
        String contra = scanner.nextLine();

        boolean usugood = usu.length() >= 8 && usu.length() <= 12;
        boolean contragood = contra.length() >= 8 && contra.length() <= 16;
        boolean contracaract = contra.contains("*") || contra.contains("&") || contra.contains("-")
                || contra.contains("_");

        if (!usugood) {
            if (!usugood && !contragood) {
                System.out.println(
                        "El usuario debe de tener entre 8 y 12 carácteres y la contraseña debe de tener entre 8 y 16 carácteres");
            } else if (!usugood && !contracaract) {
                System.out.println(
                        "El usuario debe de tener entre 8 y 12 carácteres y y la contraseña debe de tener alguno de estos carácteres: &, *, -, _.");
            } else {
                System.out.println("El usuario debe de tener entre 8 y 12 carácteres.");
            }
        } else if (!contragood) {
            if (!contragood && !contracaract) {
                System.out.println(
                        "La contraseña debe de tener entre 8 y 16 carácteres y debe de tener alguno de estos carácteres: &, *, -, _.");
            } else {
                System.out.println("La contraseña debe de tener entre 8 y 16 carácteres");
            }
        } else if (!contracaract) {
            System.out.println("La contraseña debe de tener alguno de estos carácteres: &, *, -, _.");
        } else {
            System.out.println("Las credenciales son seguras.");
        }
    }
}
