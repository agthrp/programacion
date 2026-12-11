import java.io.File;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Crear el objeto Scanner para leer la entrada del usuario
        Scanner sc = new Scanner(System.in);

        // Solicitar la ruta al usuario
        System.out.print("Introduce una ruta del sistema de archivos: ");
        String rutaTexto = sc.nextLine();

        File ruta = new File(rutaTexto);

        // Comprobar si existe
        if (!ruta.exists()) {
            System.out.println("La ruta indicada no existe.");
        } else {
            System.out.println("La ruta existe.");

            // Indicar si es archivo o directorio
            if (ruta.isFile()) {
                System.out.println("Se trata de un archivo.");
            } else if (ruta.isDirectory()) {
                System.out.println("Se trata de un directorio.");
            } else {
                // Nada
            }

            // Mostrar información de la ruta
            System.out.println("Nombre: " + ruta.getName());
            System.out.println("Ruta introducida: " + ruta.getPath());
            System.out.println("Ruta absoluta: " + ruta.getAbsolutePath());
            System.out.println("Ruta canónica: " + ruta.getAbsoluteFile());

            // Si es archivo
            if (ruta.isFile()) {
                // Mostrar tamaño en bytes
                System.out.println("Tamaño del archivo (bytes): " + ruta.length());
            }

            // Si es directorio
            if (ruta.isDirectory()) {
                // Creamos un nuevo objeto File para la subcarpeta "test"
                // Todavía no existe en el sistema de archivos, sólo es un objeto en memoria
                File subcarpeta = new File(ruta, "test");

                if (!subcarpeta.exists()) {
                    // si no existe una subcarpeta "test"

                    // Ahora sí, creamos la subcarpeta en el sistema de archivos
                    boolean creada = subcarpeta.mkdir();

                    if (creada) {
                        System.out.println("Se ha creado la subcarpeta 'test' correctamente.");
                    } else {
                        System.out.println("No se ha podido crear la subcarpeta 'test'.");
                    }
                } else {
                    System.out.println("La subcarpeta 'test' ya existe.");
                }
            }
        }

        sc.close();
    }
}
