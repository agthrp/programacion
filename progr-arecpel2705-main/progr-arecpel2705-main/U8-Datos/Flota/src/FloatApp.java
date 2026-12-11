import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.Scanner;

public class FloatApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. CREDENCIALES DE CONEXIÓN
        String url = "jdbc:mysql://localhost:3307/RentACar";
        String usuario = "alumno";
        String contraseña = "alumno1234"; // Pon tu contraseña si la tienes
        System.out.println("Iniciando el sistema de RetroGaming...");
        try {
            // Establecemos la conexión
            Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println("¡Conectado a la base de datos con éxito!\n");

            // =========================================================
            // BLOQUE A: INSERTAR DATOS (Usando Arrays y un Bucle FOR)
            // =========================================================

            System.out.println("--- BLOQUE A: Insertando catálogo ---");
            // Creamos los datos en Java
            String[] marcas = { "EFWSE", "edfwefd" };
            String[] modelos = { "Corsa", "Ferari" };
            double[] preciosDias = { 14.62, 888.58 };

            int respuesta;
            do {
                System.out.println("Dime 0 o 1");
                respuesta = sc.nextInt();
                sc.nextLine();
                if (respuesta == 1) {
                    System.out.println("Dime la marca");
                    String marca = sc.nextLine();

                    System.out.println("Dime el modelo");
                    String modelo = sc.nextLine();

                    System.out.println("Dime el precio por dia");
                    double precioDia = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Dime el kilometraje inicial");
                    int kmInicial = sc.nextInt();
                    sc.nextLine();
                }

                // APRENDER ESTO SI O SI
                // !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
                Statement instruccionInsert = conexion.createStatement();

                for (int i = 0; i < marcas.length; i++) {
                    String sqlInsert = "INSERT INTO Vehiculos (marca, modelo, precio_dia, kilometraje) VALUES ('"
                            + marcas[i] + "' , '" + modelos[i] + "' , '" + preciosDias[i]
                            + "')";
                    instruccionInsert.executeUpdate(sqlInsert);
                    System.out.println("Insertado: " + marcas[i]);
                }
                instruccionInsert.close();

            } while (respuesta != 0);

            conexion.close();
            System.out.println("Conexión cerrada. Fin del programa.");
        } catch (SQLException e) {
            System.out.println("Error en la base de datos: " + e.getMessage());
        }
    }
}
