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
        System.out.println("---MENÚ---");
        System.out.println("1. Inicio de Sesión");
        System.out.println("2. Consulta");
        System.out.println("3. Ingreso");
        System.out.println("4. Retirada");
        System.out.println("5. Transferencia");
        System.out.println("6. Historial");
        System.out.println("7. Cierre de sesión");
        System.out.println("0. Salir");
        System.out.println("------");
    }

    private static int solicitaOpcion(Scanner sc) {
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    private static boolean hayInicioSesion(String usuario) {
        return usuario.length() <= 12 && usuario.length() > 0;
    }

    private static int solicitaCantidad(Scanner sc) {
        int cantidad = sc.nextInt();
        sc.nextLine();
        return cantidad;
    }

    private static String inicioSesion(Scanner scanner) {
        String nombreInicio = scanner.nextLine();
        return nombreInicio;
    }

    private static void consulta(String usuario, double saldo) {
        return;
    }

    private static boolean esCantidadValidaParaIngreso(double cantidadParaIngreso, double saldoActual) {
        if (saldoActual == 0) {
            return false;
        } else if (cantidadParaIngreso < saldoActual * 0.25) {
            return true;
    } else {
        return false;
    }
}

    private static boolean esCantidadValidaParaRetirada(double cantidadParaRetirada, double saldoActual) {
        if (cantidadParaRetirada > 0 && cantidadParaRetirada < saldoActual) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean esCantidadValidaParaTransferencia(double cantidadParaTransferencia, double saldoActual,
            double maximoParaTransferencia) {
            if (cantidadParaTransferencia > 0 && cantidadParaTransferencia < saldoActual && cantidadParaTransferencia <= 10) {
                return true;
            } else {
                return false;
            }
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
        return usuario;
    }

    private static String registroConsulta(String usuario, double saldoActual) {
        return "El usuario " + usuario + " tiene de saldo " + saldoActual;
    }

    private static String registroIngreso(String usuario, double cantidad, double saldoActual) {
        return "El usuario " + usuario + " ha ingresado " + cantidad + " y su saldo es de " + saldoActual;
    }

    private static String registroRetirada(String usuario, double cantidad, double saldoActual) {
        return "El usuario " + usuario + " ha retirado " + cantidad + " y su saldo es de " + saldoActual;
    }

    private static String registroTransferencia(String usuario, double cantidad, double saldoActual) {
        return "El usuario " + usuario + " ha transferido " + cantidad + " y su saldo es de " + saldoActual;
    }

    private static void muestraHistorial(String historial) {
        System.out.println("Historial:");
        System.out.println(historial);
    }

    private static void muestraMensajeError(String mensaje) {
    }

    private static void muestraMensajeOperacionCorrecta(String mensaje) {
    }
}