import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear objeto Scanner para entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Solicitar nombre del archivo
        System.out.print("Introduce el nombre del archivo: ");
        String nombreArchivo = scanner.nextLine();

        // Comprobar prefijo y extensión
        boolean empiezaPorDoc = nombreArchivo.startsWith("doc");
        boolean terminaEnTxt = nombreArchivo.endsWith(".txt");

        // Localizar puntos
        int primerPunto = nombreArchivo.indexOf('.');
        int ultimoPunto = nombreArchivo.lastIndexOf('.');

        // Obtener nombre sin extensión (si existe punto). Por defecto el nombre tal y como llega
        String nombreSinExtension = nombreArchivo;
        if (ultimoPunto != -1) {
            nombreSinExtension = nombreArchivo.substring(0, ultimoPunto);
        }

        // Mostrar resultados
        System.out.println("Empieza por \"doc\": " + (empiezaPorDoc ? "Sí" : "No"));
        System.out.println("Termina en .txt: " + (terminaEnTxt ? "Sí" : "No"));
        System.out.println("Posición del primer punto: " + (primerPunto != -1 ? primerPunto : "No encontrado"));
        System.out.println("Posición del último punto: " + (ultimoPunto != -1 ? ultimoPunto : "No encontrado"));
        System.out.println("Nombre sin extensión: " + nombreSinExtension);

        // Cerrar el scanner
        scanner.close();
    }
}
