import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final double MAXIMO_PARA_TRANSFERENCIA = 10;

        String usuario = "";
        double saldoActual = 0;
        String historial = "";

        int opcion;

        do {
            mostrarMenu();
            opcion = solicitaOpcion(scanner);

            switch (opcion) {
                case 1:
                    // Inicio de sesión
                    if (hayInicioSesion(usuario)) {
                        muestraMensajeError("Ya hay un inicio de sesión válido.");
                    } else {
                        usuario = inicioSesion(scanner);
                        historial += registroInicioSesion(usuario);
                        muestraMensajeOperacionCorrecta("Inicio de sesión realizado con éxito.");
                    }
                    break;
                case 2:
                    // Consulta
                    if (hayInicioSesion(usuario)) {
                        consulta(usuario, saldoActual);
                        historial += registroConsulta(usuario, saldoActual);
                    } else {
                        muestraMensajeError("No se ha detectado un inicio de sesión válido.");
                    }
                    break;
                case 3:
                    // Ingreso
                    if (hayInicioSesion(usuario)) {
                        int cantidadParaIngreso = solicitaCantidad(scanner);
                        if (esCantidadValidaParaIngreso(cantidadParaIngreso, saldoActual)) {
                            saldoActual = ingresa(saldoActual, cantidadParaIngreso);
                            historial += registroIngreso(usuario, cantidadParaIngreso, saldoActual);
                            muestraMensajeOperacionCorrecta("Ingreso realizado con éxito.");
                        } else {
                            muestraMensajeError("Cantidad no válida para ingreso.");
                        }
                    } else {
                        muestraMensajeError("No se ha detectado un inicio de sesión válido.");
                    }
                    break;
                case 4:
                    // Retirada
                    if (hayInicioSesion(usuario)) {
                        int cantidadParaRetirada = solicitaCantidad(scanner);
                        if (esCantidadValidaParaRetirada(cantidadParaRetirada, saldoActual)) {
                            saldoActual = retirada(saldoActual, cantidadParaRetirada);
                            historial += registroRetirada(usuario, cantidadParaRetirada, saldoActual);
                            muestraMensajeOperacionCorrecta("Retirada realizada con éxito.");
                        } else {
                            muestraMensajeError("Cantidad no válida para retirada.");
                        }
                    } else {
                        muestraMensajeError("No se ha detectado un inicio de sesión válido.");
                    }
                    break;
                case 5:
                    // Transferencia
                    if (hayInicioSesion(usuario)) {
                        int cantidadParaTransferencia = solicitaCantidad(scanner);
                        if (esCantidadValidaParaTransferencia(cantidadParaTransferencia, saldoActual,
                                MAXIMO_PARA_TRANSFERENCIA)) {
                            saldoActual = transferencia(saldoActual, cantidadParaTransferencia);
                            historial += registroTransferencia(usuario, cantidadParaTransferencia, saldoActual);
                            muestraMensajeOperacionCorrecta("Transferencia realizada con éxito.");
                        } else {
                            muestraMensajeError("Cantidad no válida para transferencia.");
                        }
                    } else {
                        muestraMensajeError("No se ha detectado un inicio de sesión válido.");
                    }
                    break;
                case 6:
                    // Historial
                    if (hayInicioSesion(usuario)) {
                        muestraHistorial(historial);
                    } else {
                        muestraMensajeError("No se ha detectado un inicio de sesión válido.");
                    }
                    break;
                case 7:
                    // Cierre de sesión
                    if (hayInicioSesion(usuario)) {
                        usuario = "";
                        saldoActual = 0;
                        historial = "";
                        muestraMensajeOperacionCorrecta("Cierre de sesión realizado con éxito.");
                    } else {
                        muestraMensajeError("No se ha detectado un inicio de sesión válido.");
                    }
                    break;
                case 0:
                    // Salir
                    break;
                default:
                    muestraMensajeError("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    // ------- CABECERAS A IMPLEMENTAR -------

    private static void mostrarMenu() {
        System.out.println("CAJERO AUTOMÁTICO");
        System.out.println("1. Inicio de sesión");
        System.out.println("2. Consulta de saldo");
        System.out.println("3. Ingreso de dinero");
        System.out.println("4. Retirada de dinero");
        System.out.println("5. Transferencia de dinero");
        System.out.println("6. Historial de operaciones");
        System.out.println("7. Cierre de sesión");
        System.out.println("0. Salir");
    }

    private static int solicitaOpcion(Scanner sc) {
        System.out.print("Seleccione una opción... ");
        return solicitaEntero(sc);
    }

    private static boolean hayInicioSesion(String usuario) {
        return !usuario.equals("");
    }

    private static int solicitaCantidad(Scanner sc) {
        System.out.print("Introduzca la cantidad... ");
        return solicitaEntero(sc);
    }

    private static String inicioSesion(Scanner scanner) {
        System.out.print("Introduzca su nombre de usuario... ");
        String usuario = scanner.nextLine();
        while (usuario.equals("") || usuario.length() > 10) {
            System.out.println("El nombre de usuario no puede estar vacío ni tener más de 10 caracteres");
            System.out.print("Introduzca su nombre de usuario... ");
            usuario = scanner.nextLine();
        }
        return usuario;
    }

    private static void consulta(String usuario, double saldo) {
        System.out.println("Usuario: " + usuario + ", Saldo actual: " + saldo);
    }

    private static boolean esCantidadValidaParaIngreso(double cantidadParaIngreso, double saldoActual) {
        boolean esValida = false;
        if (saldoActual == 0) {
            // Si el saldo es 0 vale cualquier cantidad positiva
            esValida = cantidadParaIngreso > 0;
        } else {
            // Si el saldo es mayor que 0, la cantidad no puede superar la mitad del saldo
            esValida = cantidadParaIngreso > 0 && cantidadParaIngreso <= saldoActual / 2;
        }
        return esValida;
    }

    private static boolean esCantidadValidaParaRetirada(double cantidadParaRetirada, double saldoActual) {
        // La cantidad debe ser positiva y no superar el saldo actual
        return cantidadParaRetirada > 0 && cantidadParaRetirada <= saldoActual;
    }

    private static boolean esCantidadValidaParaTransferencia(double cantidadParaTransferencia, double saldoActual,
            double maximoParaTransferencia) {
        // La cantidad debe ser positiva, no superar el saldo actual y no superar el máximo permitido
        return cantidadParaTransferencia > 0 && cantidadParaTransferencia <= saldoActual
                && cantidadParaTransferencia <= maximoParaTransferencia;
    }

    private static double ingresa(double saldoActual, double cantidad) {
        return saldoActual + cantidad;
    }

    private static double retirada(double saldoActual, double cantidad) {
        return saldoActual - cantidad;
    }

    private static double transferencia(double saldoActual, double cantidad) {
        return saldoActual - cantidad;
    }

    private static String registroInicioSesion(String usuario) {
        return "REGISTRO DE INICIO DE SESIÓN: Usuario: " + usuario + "\n";
    }

    private static String registroConsulta(String usuario, double saldoActual) {
        return "REGISTRO DE CONSULTA: Usuario: " + usuario + ", Saldo actual: " + saldoActual + "\n";
    }

    private static String registroIngreso(String usuario, double cantidad, double saldoActual) {
        return "REGISTRO DE INGRESO: Usuario: " + usuario + ", Cantidad ingresada: " + cantidad + ", Saldo actual: "
                + saldoActual + "\n";
    }

    private static String registroRetirada(String usuario, double cantidad, double saldoActual) {
        return "REGISTRO DE RETIRADA: Usuario: " + usuario + ", Cantidad retirada: " + cantidad + ", Saldo actual: "
                + saldoActual + "\n";
    }

    private static String registroTransferencia(String usuario, double cantidad, double saldoActual) {
        return "REGISTRO DE TRANSFERENCIA: Usuario: " + usuario + ", Cantidad transferida: " + cantidad
                + ", Saldo actual: " + saldoActual + "\n";
    }

    private static void muestraHistorial(String historial) {
        if (historial.equals("")) {
            System.out.println("No hay operaciones registradas.");
        } else {
            System.out.println("HISTORIAL DE OPERACIONES:");
            System.out.print(historial);
        }
    }

    private static void muestraMensajeError(String mensaje) {
        System.out.println("ERROR: " + mensaje);
    }

    private static void muestraMensajeOperacionCorrecta(String mensaje) {
        System.out.println("OK: " + mensaje);
    }

    // ------- CABECERAS AUXILIARES -------
    
    private static int solicitaEntero(Scanner scanner) {
        int entero = scanner.nextInt();
        scanner.nextLine();
        return entero;
    }
}
