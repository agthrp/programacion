import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        List<Employee> empleados = new ArrayList<>();
        boolean cargaFichero = false;

        try {
            Path ruta = Paths.get("json/employeeArray.json");
            String contenido = new String(Files.readAllBytes(ruta));

            JSONArray jsonArray = new JSONArray(contenido);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);

                try {
                    Employee empleado = new Employee();
                    String nombre = jsonObject.getString("name"); // le damos el valor del name del employeeArray.json
                    int id = jsonObject.getInt("id");
                    boolean permanent = jsonObject.getBoolean("permanent");
                    JSONArray jsonArrayTelefonos = jsonObject.getJSONArray("phoneNumbers");

                    for (int j = 0; j < jsonArrayTelefonos.length(); j++) {
                        int phoneNumber = jsonArrayTelefonos.getInt(j);
                        empleado.addTelephoneNumber(phoneNumber);
                    }

                    empleado.setId(id);
                    empleado.setName(nombre);
                    empleado.setPermanent(permanent);
                    empleados.add(empleado);

                } catch (Exception e) {
                    System.out.println("Error en la lectura de empleado");
                }

            }
            cargaFichero = true;

        } catch (Exception e) {
            System.out.println("No se ha podido cargar el fichero");
        }

        // esto será resultado de que todo estábien
        if (cargaFichero) {
            for (Employee empleado : empleados) {
                System.out.println(empleado.info());
            }

        }
    }
}
