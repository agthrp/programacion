import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Escáner para entrada de datos
        Scanner scanner = new Scanner(System.in);

        // Solicita la hora
        System.out.print("Introduzca la hora... ");
        int hora = scanner.nextInt();
        scanner.nextLine();

        // Solicita el día
        System.out.print("Introduzca el día... ");
        String dia = scanner.nextLine();

        // Convierte el día a mayúsculas para facilitar la comparación
        String diaMayusculas = dia.toUpperCase();

        // Variables para validar los días según los tramos indicados
        boolean diaValidoLunes = diaMayusculas.equals("LUNES");
        boolean diaValidoEntreMartesJueves = diaMayusculas.equals("MARTES") || diaMayusculas.equals("MIERCOLES")
                || diaMayusculas.equals("JUEVES");
        boolean diaValidoFinDeSemana = diaMayusculas.equals("VIERNES") || diaMayusculas.equals("SABADO")
                || diaMayusculas.equals("DOMINGO");

        // Variables para validar la apertura según los horarios indicados
        boolean horarioAbiertoLunes = false;
        boolean horarioAbiertoEntreMartesJueves = hora >= 13 && hora < 16;
        boolean horarioAbiertoFinDeSemana = hora >= 13 && hora < 16 || hora >= 20 && hora < 23;

        // Indica si la hora es válida en general
        boolean horaValida = hora >= 0 && hora <= 23;

        // Indica si el día es válido en general
        boolean diaValido = diaValidoLunes || diaValidoEntreMartesJueves || diaValidoFinDeSemana;

        if (!horaValida) {
            // La hora introducida no es válida
            System.out.println("La hora introducida no es válida.");
        } else if (!diaValido) {
            // El día introducido no es válido
            System.out.println("El día introducido no es válido.");
        } else {
            // Verifica si el establecimiento está abierto o cerrado
            boolean estaAbierto = (diaValidoLunes && horarioAbiertoLunes)
                    || (diaValidoEntreMartesJueves && horarioAbiertoEntreMartesJueves)
                    || (diaValidoFinDeSemana && horarioAbiertoFinDeSemana);

            if (estaAbierto) {
                System.out.println("El " + dia + " a las " + hora + " el restaurante está abierto.");
            } else {
                System.out.println("El " + dia + " a las " + hora + " el restaurante está cerrado.");
            }
        }

        // Cierre del escáner
        scanner.close();
    }
}
