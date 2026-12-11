import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.CallableStatement;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        // TODO 1: Configura las credenciales y la URL de conexión a la BD 'FitLife'
        String url = "jdbc:mysql://localhost:3307/FitLife";
        String usuario = "alumno";
        String contraseña = "alumno1234";

        System.out.println("=== SISTEMA DE GESTIÓN FITLIFE ===");

        String sqlPremiar = "{call premiar_fidelidad(?, ?)}";

        // TODO 2: Inicia el bloque try-with-resources para establecer la conexión
        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña)) {
            System.out.println("Conexión establecida con éxito.\n");

            do {
                System.out.println("\n--- MENÚ PRINCIPAL ---");
                System.out.println("1. Mostrar todos los socios");
                System.out.println("2. Registrar nuevo socio");
                System.out.println("3. Buscar socio por ID");
                System.out.println("4. Actualizar cuota de un socio");
                System.out.println("5. Dar de baja un socio (por ID)");
                System.out.println("6. Ejecutar campaña de fidelidad (Procedimiento)");
                System.out.println("7. Salir");
                System.out.print("Elige una opción: ");
                opcion = teclado.nextInt();
                teclado.nextLine(); // Limpiar buffer

                // creamos aqui las variables
                int id = 0;
                String nombre = null;
                double cuota = 0;
                int meses_alta = 0;

                switch (opcion) {
                    case 1:
                        // TODO 3: Ejecuta una consulta para mostrar todos los socios.
                        System.out.println("\n--- LISTA DE SOCIOS ---");
                        String sqlSelect = "SELECT + FROM Socios";

                        try (PreparedStatement pstmtSelect = conexion.prepareStatement(sqlSelect);
                                ResultSet resultados = pstmtSelect.executeQuery()) {

                            while (resultados.next()) {
                                // ponemos los datos
                                id = resultados.getInt("id");
                                nombre = resultados.getString("nombre");
                                cuota = resultados.getDouble("cuota");
                                meses_alta = resultados.getInt("meses_alta");

                                System.out.println(String.format("Nombre: %s - Cuota: %2.f - Meses Alta: %s",
                                        nombre, cuota, meses_alta));
                            }
                        }
                        break;

                    case 2:
                        // TODO 4: Pide nombre, cuota y meses. Usa PreparedStatement para hacer un
                        // INSERT.
                        System.out.println("\n--- NUEVO SOCIO ---");

                        // pedimos los datos
                        System.out.println("Introduzca su nombre:");
                        nombre = teclado.nextLine();

                        System.out.println("Introduzca su cuota:");
                        cuota = teclado.nextDouble();
                        teclado.nextLine();

                        System.out.println("Introduzca sus meses:");
                        meses_alta = teclado.nextInt();
                        teclado.nextLine();

                        String sqlInsert = "INSERT INTO Socios (nombre, cuota, meses_alta) VALUES (?, ?, ?)";

                        // los vamos insertando
                        try (PreparedStatement pstmtInsert = conexion.prepareStatement(sqlInsert)) {
                            pstmtInsert.setString(1, nombre);
                            pstmtInsert.setDouble(2, cuota);
                            pstmtInsert.setInt(3, meses_alta);

                            pstmtInsert.executeUpdate();
                            System.out.println("Se han añadido correctamente");
                        }

                        break;

                    case 3:
                        // TODO 5: Pide la ID al usuario. Usa un PreparedStatement para buscarlo.
                        System.out.println("\n--- BUSCADOR DE SOCIOS ---");

                        // pedimos dato
                        System.out.println("Introduzca su ID:");
                        id = teclado.nextInt();
                        teclado.nextLine();

                        // preparamos la busqueda a través del id
                        String sqlBusqueda = "SELECT * FROM Socios WHERE id = ?";
                        try (PreparedStatement pstmtBusqueda = conexion.prepareStatement(sqlBusqueda)) {
                            pstmtBusqueda.setInt(1, id);
                            try (ResultSet rsBusqueda = pstmtBusqueda.executeQuery()) {

                                if (rsBusqueda.next()) {
                                    String nombreBuscado = rsBusqueda.getString("nombre");
                                    double cuotaBuscado = rsBusqueda.getDouble("cuota");
                                    int meses_altaBuscado = rsBusqueda.getInt("meses_alta");

                                    System.out.println("Nombre: " + nombreBuscado + " - Cuota: " + cuotaBuscado
                                            + "€ - Meses Alta: " +
                                            meses_altaBuscado);
                                } else {
                                    System.out.println(" Lo sentimos, el socio no existe o no se encuentra");
                                }
                            }
                        }

                        break;

                    case 4:
                        // TODO 6: Pide la ID del socio y la nueva cuota. Usa PreparedStatement.
                        System.out.println("\n--- ACTUALIZAR CUOTA ---");

                        // pedimos datos
                        System.out.println("Introduzca el id del socio al que quieres cambiarle la cuota:"); // pedimos id
                        id = teclado.nextInt();
                        teclado.nextLine();

                        System.out.println("Introduzca la nueva cuota:"); // pedimos la nueva cuota
                        cuota = teclado.nextDouble();
                        teclado.nextLine();

                        // actualizamos la cuota según el id
                        String sqlUpdate = "UPDATE Socios SET cuota = ? WHERE id = ?"; // ponemos los parámetros
                        try (PreparedStatement pstmtUpdate = conexion.prepareStatement(sqlUpdate)) {
                            pstmtUpdate.setDouble(1, cuota);
                            pstmtUpdate.setInt(2, id);

                            // los actualizamos e indicamos con mensajes si ha sido posible o no
                            int actualizados = pstmtUpdate.executeUpdate();
                            if (actualizados > 0) {
                                System.out.println("Se ha actualizado la cuota a " + cuota + "del id " + id);
                            } else {
                                System.out.println("No se ha podido actualizar la cuota");
                            }
                        } // <- Aquí se cierra pstmtUpdate

                        break;

                    case 5:
                        // TODO 7: Pide la ID al usuario y bórralo usando un PreparedStatement.
                        System.out.println("\n--- BAJA DE SOCIO ---");

                        System.out.println("Introduzca el id:"); // pedimos id
                        id = teclado.nextInt();
                        teclado.nextLine();

                        // ponemos los parámetros
                        String sqlDelete = "DELETE FROM Socios WHERE id = ?";
                        try (PreparedStatement pstmtDelete = conexion.prepareStatement(sqlDelete)) {
                            pstmtDelete.setInt(1, id);
                            int borrados = pstmtDelete.executeUpdate();
                            
                            if (borrados > 0) {
                                System.out.println("Se ha borrado el socio con el id " + id);
                            } else {
                                System.out.println("No se ha podido borrar el id");
                            }
                            
                        } // <- Aquí se cierra pstmtDelete

                        break;

                    case 6:
                        // TODO 8: Llama al procedimiento almacenado 'premiar_fidelidad(meses, rebaja)'.
                        // Rebaja 5.00€ a los socios que lleven 12 meses o más.
                        System.out.println("\n--- CAMPAÑA DE FIDELIDAD ---");

                        String sqlRebaja = "{call premiar_fidelidad(?, ?)}";

                        try (CallableStatement cstmtReb = conexion.prepareCall(sqlRebaja)) {
                            cstmtReb.setInt(1, 12);
                            cstmtReb.setInt(2, 5);

                            int afectadas = cstmtReb.executeUpdate();

                            if (afectadas > 0) {
                                System.out.println("Descuento hecho con éxito.");
                            } else {
                                System.out.println("No se ha podido realizar el descuento.");
                            }

                        }

                        break;

                    case 7:
                        System.out.println("Cerrando sistema...");
                        break;
                    default:
                        System.out.println("Opción incorrecta.");
                }

            } while (opcion != 7);

        } catch (SQLException e) {
            System.out.println("Error de Base de Datos: " + e.getMessage());
        }
    }
}
