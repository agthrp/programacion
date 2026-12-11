import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class FlotaApp2 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3307/RentACar";
        String usuario = "alumno";
        String contraseña = "alumno1234"; // Pon tu contraseña si la tienes
        System.out.println("Iniciando el sistema de RetroGaming...");
        try {
            // Establecemos la conexión
            Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
            System.out.println("¡Conectado a la base de datos con éxito!\n");

            // mision j
            System.out.println("\nIntroduce el Id del vehiculo");
            int iDevolucion = scanner.nextInt();
            scanner.nextLine();

            System.out.println("\nCuantos km ha recorrido");
            int kmRuta = scanner.nextInt();
            scanner.nextLine();

            String sqlDevolucion = "{call registrar_devolucion(?,?)}";

            try(CallableStatement cstmtDev = conexion.prepareCall(sqlDevolucion)) {
                cstmtDev.setInt(1, iDevolucion);
                cstmtDev.setInt(2, kmRuta);

                int fafectadas = cstmtDev.executeUpdate();

                if(fafectadas > 0) {
                    System.out.println("\nDevolucion registrada");
                } else {
                    System.out.println("\nNo se ha podido encontrar el vehiculo");
                }
            }

            scanner.close();

        } catch (SQLException e) {
            System.out.println("Error en la base de datos: " + e.getMessage());
        }
    }
}