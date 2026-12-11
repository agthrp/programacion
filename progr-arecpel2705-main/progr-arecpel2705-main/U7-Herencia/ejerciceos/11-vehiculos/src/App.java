/* 11-vehiculos
Define la siguiente jerarquía de clases para modelar diferentes tipos de vehículos de una
flota de transporte:
● La clase Vehiculo tiene los atributos matricula (String), marca (String) y
kilometraje (int). Incluye un constructor con todos los atributos, sus getters y
sobrescribe el método toString() que devuelve "[matricula] - [marca] -
[kilometraje] km".
● La clase Furgoneta hereda de Vehiculo y añade el atributo cargaMaxima
(double), en toneladas. Incluye un constructor con todos los atributos, su getter y
sobrescribe toString() devolviendo la información de Vehiculo más " -
Carga máx: [cargaMaxima]t".
● La clase Autobus hereda de Vehiculo y añade el atributo numeroPasajeros
(int). Incluye un constructor con todos los atributos, su getter y sobrescribe
toString() devolviendo la información de Vehiculo más " - Pasajeros:
[numeroPasajeros]".
● La clase Camion hereda de Vehiculo y añade los atributos numeroEjes (int) y
tieneRemolque (boolean). Incluye un constructor con todos los atributos, sus
getters y sobrescribe toString() devolviendo la información de Vehiculo más "
- Ejes: [numeroEjes] - Remolque: [sí/no]".
En la clase App:
● Crea una List<Vehiculo> y añade a ella al menos dos objetos de cada subclase.
● Recorre la lista con un bucle for-each e imprime cada vehículo usando
System.out.println(). Observa cómo Java llama automáticamente al
toString() correcto de cada objeto.
● Añade un segundo recorrido que imprima solo los vehículos cuyo kilometraje supere
los 100.000 km. */

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        List<Vehiculo> vehiculos = new ArrayList<>();
        vehiculos.add(new Furgoneta("1234 ABC", "Ford Transit", 120000, 1.5));
        vehiculos.add(new Furgoneta("5678 DEF", "Mercedes Sprinter", 80000, 2.0));
        vehiculos.add(new Autobus("9012 GHI", "Volvo B9R", 150000, 50));
        vehiculos.add(new Autobus("3456 JKL", "Scania K360",    90000, 40));
        vehiculos.add(new Camion("7890 MNO", "MAN TGX", 200000, 4, true));
        vehiculos.add(new Camion("2345 PQR", "DAF XF", 95000, 3, false));

        for (Vehiculo v : vehiculos) {
            System.out.println(v);
        }

        System.out.println("Vehículos con más de 100.000 km:");
        for (Vehiculo v : vehiculos) {
            if (v.getKilometraje() > 100000) {
                System.out.println(v);
            }
        }

    }
}
