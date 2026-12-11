import java.io.File;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        boolean carpetaCorrecta = false;

        do {        
            System.out.print("Introduzca la carpeta... ");
            String carpeta = scanner.nextLine();

            File file1 = new File(String.format("%s/test.json", carpeta));       
            System.out.println(file1.getName());
            System.out.println(file1.getAbsolutePath());

            try {
                file1.createNewFile();            
                System.out.println("Se ha creado el fichero satisfactoriamente.");
                carpetaCorrecta = true;
            }
            catch (Exception ex) {
                System.out.println("No se ha podido crear el fichero.");
            }
        } while (!carpetaCorrecta);

        System.out.println("FIN");
        



        
        




        scanner.close();


        /*
        File file2 = new File("/home/amunmar942/Documentos/progr/progr-profesor/U6-Ficheros/Ejemplos/1-libreria/json/employeeArray.json");       
        System.out.println(file2.getName());
        System.out.println(file2.getAbsolutePath());

        File file3 = new File("employeeArray2.json");       
        System.out.println(file3.getName());
        System.out.println(file3.getAbsolutePath());

        File file4 = new File("/home/amunmar942/Documentos/progr/progr-profesor/U6-Ficheros/Ejemplos/1-libreria/json/employeeArray2.json");       
        System.out.println(file4.getName());
        System.out.println(file4.getAbsolutePath());
        */
    }
}

