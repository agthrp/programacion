import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.Scanner;

public class AppTienda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. CREDENCIALES DE CONEXIÓN
        String url = "jdbc:mysql://localhost:3307/TiendaJuegos";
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
            


            String[] titulos = { "Super Mario 64", "Zelda Ocarina", "Tetris" };
            double[] precios = { 49.99, 25.50, 15.05 };
            int[] stocks = { 5, 2, 10 };
            Statement instruccionInsert = conexion.createStatement();
            // Recorremos los arrays para insertar juego a juego
            for (int i = 0; i < titulos.length; i++) {
                // Construimos la consulta concatenando las variables
                String sqlInsert = "INSERT INTO Juegos (titulo, precio, stock) VALUES ('"
                        + titulos[i] + "', " + precios[i] + ", " + stocks[i] + ")";
                instruccionInsert.executeUpdate(sqlInsert);
                System.out.println("Insertado: " + titulos[i]);
            }
            instruccionInsert.close();
            // =========================================================
            // BLOQUE B: ACTUALIZAR DATOS (Usando PreparedStatement)
            // =========================================================
            System.out.println("\n--- BLOQUE B: Aplicando rebajas ---");
            // Vamos a rebajar el precio del Tetris a 9.99 usando parámetros seguros (?)
            String sqlUpdate = "UPDATE Juegos SET precio = ? WHERE titulo = ?";
            PreparedStatement instruccionUpdate = conexion.prepareStatement(sqlUpdate);
            // Sustituimos las interrogaciones
            instruccionUpdate.setDouble(1, 9.99); // La primera '?' es el precio
            instruccionUpdate.setString(2, "Tetris"); // La segunda '?' es el título
            int filasModificadas = instruccionUpdate.executeUpdate();
            System.out.println("Se han rebajado " + filasModificadas + " juegos.");
            instruccionUpdate.close();
            // =========================================================
            // BLOQUE C: LEER Y ANALIZAR DATOS (Usando ResultSet y bucle WHILE)
            // =========================================================
            System.out.println("\n--- BLOQUE C: Análisis de Inventario ---");
            Statement instruccionSelect = conexion.createStatement();
            ResultSet resultados = instruccionSelect.executeQuery("SELECT * FROM Juegos");
            double valorTotalTienda = 0; // Acumulador
            // Leemos fila por fila mientras haya datos
            while (resultados.next()) {
                // Extraemos los datos de la fila actual a variables Java
                String nombreJuego = resultados.getString("titulo");
                double precioJuego = resultados.getDouble("precio");
                int stockJuego = resultados.getInt("stock");
                // Cálculo de valor
                valorTotalTienda = valorTotalTienda + (precioJuego * stockJuego);
                // Condicional IF: Comprobamos si hay poco stock
                if (stockJuego <= 2) {
                    System.out.println("[ALERTA] Quedan muy pocas unidades de: " +
                            nombreJuego);
                } else {
                    System.out.println("[OK] Stock saludable de: " + nombreJuego);
                }
            }
            System.out.println("\nResumen Financiero: El valor total de la mercancía es " +
                    valorTotalTienda + " €");
            // Cerramos recursos
            resultados.close();
            instruccionSelect.close();
            conexion.close();
            System.out.println("Conexión cerrada. Fin del programa.");
        } catch (SQLException e) {
            System.out.println("Error en la base de datos: " + e.getMessage());
        }
    }
}
