
/* Proyecto 18-incidencias
Actualmente las incidencias relativas a las instalaciones en el IES Juan de la Cierva se
gestionan de forma manual, es decir, existe un registro físico donde se anota el código de la
incidencia, la persona que registra la incidencia (DNI), su descripción, si ya está resuelta y
las observaciones relativas a la resolución. Desde la dirección del centro se han puesto en
contacto con nosotros para implementar una pequeña aplicación que facilite su gestión. En
esta primera prueba piloto de la aplicación el registro de incidencias tendrá un tamaño de 8
posibles incidencias registradas, y se pretende que sea capaz de realizar las siguientes
funciones:
● Registro de incidencia. Se solicitará el DNI y la descripción de la incidencia,
generando un código que será un número aleatorio entre 1 y 1000 (si ya existe el
código se debe generar otro). Si esa persona tiene una incidencia abierta (no
pueden existir dos incidencias abiertas por la misma persona) o no hay espacio en el
registro el sistema no debe permitir la operación, informando con el mensaje
adecuado en cada caso. Si la incidencia se registra correctamente debe informar el
código generado.
● Modificación de incidencia. Se solicitará el código de la incidencia. Si no existe o ya
está cerrada no se debe permitir la operación, informando con el mensaje adecuado
en cada caso.
● Búsqueda de incidencias por código. Se solicitará el código y el sistema mostrará la
información completa de la incidencia. Si no existe informará con el mensaje
adecuado.
● Búsqueda de incidencias por DNI. Se solicitará el DNI y el sistema mostrará la
información completa de las incidencias asociadas. Si no hay ninguna informará con
el mensaje adecuado.
● Resolución de incidencia. Se solicitará el código y las observaciones relativas a la
resolución. El sistema debe indicar si el código no existe o si ya está resuelta.
● Estado actual del registro. El sistema mostrará toda la información del registro, esto
es, toda la información de todas las incidencias registradas.
● Salir de la aplicación. */
import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        final int totalIncidencias = 8;
        int[] codigoIncidencia = generarNumerosRandom(totalIncidencias, totalIncidencias, totalIncidencias);

        int opcion;
        boolean salir = false;
        while (salir) {
            menu();
            opcion = opcionElegir(sc);

            switch (opcion) {
                case 1:

                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                case 0:

                    break;

                default:
                    break;
            }
        }
    }

    private static void menu() {
        System.out.println("Menu incidencias");
        System.out.println("1.Registro");
        System.out.println("2.Modificacion");
        System.out.println("3.Busqueda por Codigo");
        System.out.println("4.Busqueda por DNI");
        System.out.println("5.Resolucion");
        System.out.println("6.Estado Actual");
        System.out.println("0.Salir");
    }

    private static int opcionElegir(Scanner sc) {
        System.out.println("Elija una opcion");
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    // registro de incidencia y descripcion
    private static void registroIncidencia(Scanner sc, int[] codigo) {
        System.out.println("Dime su DNI");
        int DNI = sc.nextInt();
        sc.nextLine();
        System.out.println("Dime la descripcion");
        String descripcion = sc.nextLine();
        // codigo incidencia

    }

    private static int[] generarNumerosRandom(int total, int desde, int hasta) {
        Random aleatorio = new Random();
        int[] codigo = new int[total];
        for (int i = 0; i < codigo.length; i++) {
            codigo[i] = aleatorio.nextInt(total, hasta - desde + 1) + desde;
        }
        return codigo;
    }

    private static void modificacionIncidencia() {

    }
}
