import java.io.File; // para la clase file necesario
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        // File ficheroJsonEmpleados = new File("json/employeeArray.json");

        List<Employee> empleados = new ArrayList<>();
        boolean cargaFichero = false;

        try {
            Path ruta = Paths.get("json/employeeArray.json");
            String contenido = new String(Files.readAllBytes(ruta)); // para que este bien hay que transformar la ruta
                                                                     // en path (arriba)

            JSONArray jsonArray = new JSONArray(contenido);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);

                try {
                    String nombre = jsonObject.getString("name"); // le damos el valor del name del employeeArray.json
                    int id = jsonObject.getInt("id");
                    boolean permanent = jsonObject.getBoolean("permanent");

                    Employee empleado = new Employee();
                    empleado.setId(id);
                    empleado.setName(nombre);
                    empleado.setPermanent(permanent);
                    empleados.add(empleado);

                    // hay que ponerlos dentro del mismo bloque todos para que se vean
                } catch (Exception e) {
                    System.out.println("Error en la lectura de empleado");
                }

                System.out.println("-------------------------------------------");

                // crear 2 empleados y meterlos en una lista

                /*
                System.out.println(nombre);
                System.out.println(id);
                System.out.println(permanent);
                */
                // Employee empleado =

            }
            cargaFichero = true;

        } catch (Exception e) {
            System.out.println("No se ha podido cargar el fichero");
        }

        if (cargaFichero) {
            for (Employee empleado : empleados) {
                System.out.println(empleado.info());
            }

        }

        /*
         * Scanner sc = new Scanner(System.in);
         * 
         * // JSONArray jsonArray = new JSONArray();
         * boolean salir = false;
         * 
         * do {
         * System.out.println("Dime la carpeta que desea usar");
         * String ruta = sc.nextLine();
         * 
         * // File file = new File(String.format(ruta + "test.json")); // forma sencilla
         * File file = new File(String.format("%s/test.json", ruta)); // con
         * string.format mejor
         * System.out.println(file.getName());
         * System.out.println(file.getAbsolutePath()); // obtener la ruta absoluta
         * 
         * // bloque = lo que va entre llaves
         * try {
         * // intentar x
         * // lo que puede ser posible problema
         * file.createNewFile();
         * System.out.println("Se ha creado el fichero satisfactoriamente");
         * salir = true;
         * } catch (Exception e) {
         * // sino coger y
         * // osea si hay problema se va aqui
         * System.out.println("No se ha podido crear el fichero");
         * throw e; // sentencia lanzar (es solo de curio, no cae)
         * }
         * // otro bloque, casi siempre en este orden
         * finally {
         * // se produce siempre, cuando hay excepción y cuando no
         * System.out.println("FIN");
         * }
         * } while (!salir);
         * 
         * 
         */

        /*
         * // aqui no aparece el fichero en la carpeta json
         * File file1 = new File("xxx/employeeArray.json"); // añadimos una carpeta
         * (explota)
         * System.out.println(file1.getName());
         * System.out.println(file1.getAbsolutePath());
         * System.out.println("---------------------------------");
         * file1.createNewFile(); // con esto se crea el archivo que hemos indicado
         * // porque antes aunque indicaba la ruta no existia
         * // si le damos otra vez simplemente se queda como esta, se sobreescribe
         * 
         * // aqui si aparece
         * File file2 = new File(
         * "/home/daw/owl-prog/progr-arecpel2705/U6-Ficheros/ejemplos/1-libreria/json/employeeArray.json"
         * );
         * System.out.println(file2.getName());
         * System.out.println(file2.getAbsolutePath());
         * System.out.println("---------------------------------");
         * 
         * // aqui se ve que muestra un fichero que no existe
         * File file3 = new File("employeeArray2.json");
         * System.out.println(file3.getName());
         * System.out.println(file3.getAbsolutePath());
         * System.out.println("---------------------------------");
         * 
         * // aqui igual
         * File file4 = new File(
         * "/home/daw/owl-prog/progr-arecpel2705/U6-Ficheros/ejemplos/1-libreria/json/employeeArray2.json"
         * );
         * System.out.println(file4.getName());
         * System.out.println(file4.getAbsolutePath());
         * System.out.println("---------------------------------");
         */

        // sc.close();

    }
}
