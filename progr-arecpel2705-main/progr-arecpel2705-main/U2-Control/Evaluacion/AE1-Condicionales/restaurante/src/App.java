import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // app para verificar el horario de apertura
        // solicitar al usu hora y dia de la semana y respondera segun el estado q se encuentra
        // si no es un dia u hora valido se manda un mensaje
        // debe ser aplicable para mayusculas y minusculas

        System.out.println("Introduzca el día de la semana:");
        String dia = scanner.nextLine();

        System.out.println("introduzca la hora a la que quieres asistir:");
        int hora = scanner.nextInt();
        scanner.nextLine();

        String diamin = dia.toLowerCase();

        boolean diaValid =  diamin.equals("martes") || diamin.equals("miercoles") || diamin.equals("jueves");
        boolean diaValidFin = diamin.equals("viernes") || diamin.equals("sabado") || diamin.equals("domingo");
        boolean diaNoValid = diamin.equals("lunes");
        boolean horaValid = hora >= 0 && hora <= 23;

        if (diaNoValid) {
            System.out.println("Los lunes estamos cerrados todo el día");
        } else if (!diaNoValid && !diaValid && !diaValidFin && !horaValid) {
            System.out.println("Introduzca un valor válido");
        } else if (!horaValid) {
            System.out.println("Introduzca una hora válida (0-23)");
        } else if (diaValid) {
            if (hora >= 13 && hora <= 16) {
                System.out.println("El " + diamin + " a las " + hora + " horas el restaurante está abierto");
            } else {
                System.out.println("El " + diamin + " a las " + hora + " horas el restaurante está cerrado");
            }
        } else if (diaValidFin) {
            if (hora >= 13 && hora <= 16 || hora >= 20 && hora <= 23) {
                System.out.println("El " + diamin + " a las " + hora + " horas el restaurante está abierto");
            } else {
                System.out.println("El " + diamin + " a las " + hora + " horas el restaurante está cerrado");
            }
        }
    }
}