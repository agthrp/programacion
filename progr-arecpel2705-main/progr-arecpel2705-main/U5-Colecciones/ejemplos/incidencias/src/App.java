/*
 * Actualmente las incidencias relativas a las instalaciones en el IES
Juan de la Cierva se gestionan de forma manual, es decir, existe un registro físico
donde se anota el código de la incidencia, la persona que registra la incidencia
(DNI), su descripción, si ya está resuelta y las observaciones relativas a la
resolución. Desde la dirección del centro se han puesto en contacto con nosotros
para implementar una pequeña aplicación que facilite su gestión.
En esta primera prueba piloto de la aplicación el registro de incidencias tendrá un
tamaño de 8 posibles incidencias registradas, y se pretende que sea capaz de
realizar las siguientes funciones:
● Registro de incidencia. Se solicitará el DNI y la descripción de la incidencia,
generando un código que será un número aleatorio entre 1 y 1000 (si ya
existe el código se debe generar otro). Si esa persona tiene una incidencia
abierta (no pueden existir dos incidencias abiertas por la misma persona) o
no hay espacio en el registro el sistema no debe permitir la operación,
informando con el mensaje adecuado en cada caso. Si la incidencia se
registra correctamente debe informar el código generado.
● Modificación de incidencia. Se solicitará el código de la incidencia. Si no
existe o ya está cerrada no se debe permitir la operación, informando con el
mensaje adecuado en cada caso.
● Búsqueda de incidencias por código. Se solicitará el código y el sistema
mostrará la información completa de la incidencia. Si no existe informará con
el mensaje adecuado.
● Búsqueda de incidencias por DNI. Se solicitará el DNI y el sistema mostrará
la información completa de las incidencias asociadas. Si no hay ninguna
informará con el mensaje adecuado.
● Resolución de incidencia. Se solicitará el código y las observaciones relativas
a la resolución. El sistema debe indicar si el código no existe o si ya está
resuelta.
● Estado actual del registro. El sistema mostrará toda la información del
registro, esto es, toda la información de todas las incidencias registradas.
● Salir de la aplicación.
 */

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        // Empezamos a utilizar constantes
        final int TAMAÑO_REGISTRO = 8;

        // Creamos la lista para almacenar la información
        ArrayList<Incidencia> incidencias = new ArrayList<>();

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    // Registro de incidencia
                    registraIncidencia(scanner, incidencias, TAMAÑO_REGISTRO);
                    break;
                case 2:
                    // Modificación de incidencia
                    modificaIncidencia(scanner, incidencias);
                    break;
                case 3:
                    // Búsqueda de incidencia por código
                    busquedaIncidenciaPorCodigo(scanner, incidencias);
                    break;
                case 4:
                    // Búsqueda de incidencias por DNI
                    //busquedaIncidenciasPorDNI(scanner, incidencias);
                    break;
                case 5:
                    // Resolución de incidencia
                    //resuelveIncidencia(scanner, incidencias);
                    break;
                case 6:
                    // Estado actual del registro
                    //muestraEstadoActual(incidencias);
                    break;
                default:
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    /**
     * Muestra el menú y recoge la opción seleccionada por el usuario.
     * 
     * @param scanner Escáner para lectura desde teclado.
     * @return Opción seleccionada.
     */
    private static int menu(java.util.Scanner scanner) {
        System.out.println("INCIDENCIAS");
        System.out.println("1. Registro de incidencia");
        System.out.println("2. Modificación de incidencia");
        System.out.println("3. Búsqueda de incidencia por código");
        System.out.println("4. Búsqueda de incidencia por DNI");
        System.out.println("5. Resolución de incidencia");
        System.out.println("6. Estado actual del registro");
        System.out.println("0. Salir");
        System.out.print("Introduzca una opción... ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    /**
     * Devuelve un valor entero aleatorio dado un intervalo.
     * 
     * @param desde Límite inferior del intervalo.
     * @param hasta Límite superior del intervalo.
     * @return Número entero aleatorio.
     */
    private static int generaAleatorio(int desde, int hasta) {
        int valoresPosibles = hasta - desde + 1;
        int primerValor = desde;
        int aleatorio = ((int) Math.floor(Math.random() * valoresPosibles)) + primerValor;
        return aleatorio;
    }

    /**
     * Genera un nuevo código de incidencia.
     * 
     * @param codigos Códigos existentes.
     * @return Nuevo código con valor entre 1 y 1000.
     */
    private static int generaNuevoCodigo(ArrayList<Incidencia> incidencias) {
        int nuevoCodigo = generaAleatorio(1, 1000);
        while (buscaIncidenciaPorCodigo(nuevoCodigo, incidencias) < incidencias.size()) {
            nuevoCodigo = generaAleatorio(1, 1000);
        }
        return nuevoCodigo;
    }

    /**
     * Gestiona la opción para registrar una nueva incidencia.
     * 
     * @param scanner       Escáner para lectura desde teclado.
     * @param incidencias   Lista de incidencias.
     */
    private static void registraIncidencia(Scanner scanner, ArrayList<Incidencia> incidencias, int maxIncidencias) {
        // Solicitamos la información necesaria para comprobar si es posible la operación
        System.out.print("Introduzca su DNI... ");
        String dni = scanner.nextLine();

        if (existeIncidenciaAbiertaPorDNI(dni, incidencias)) {
            // Ya existe una incidencia abierta para el DNI
            System.out.println("ERROR: ya existe una incidencia abierta para el DNI indicado.");
        } else if (incidencias.size() == maxIncidencias) {
            // El sistema ha llegado a su límite
            System.out.println("ERROR: el sistema ha llegado a su límite de incidencias registradas.");
        }
        else {
            // Obtenemos la información restante
            System.out.print("Introduzca la descripción de la incidencia... ");
            String descripcion = scanner.nextLine();
            int codigo = generaNuevoCodigo(incidencias);
            
            // Crea el objeto incidencia y lo añade a la lista
            Incidencia incidencia = new Incidencia(codigo, dni, descripcion);
            incidencias.add(incidencia);
            
            System.out.println("OK: incidencia registrada satisfactoriamente.");
        }
    }

    private static void modificaIncidencia(Scanner scanner, ArrayList<Incidencia> incidencias) {
        System.out.println("Introduzca el codigo de su incidencia");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        if (codigo == buscaIncidenciaPorCodigo(codigo, incidencias)) {
            System.out.println("Se ha encontrado su incidencia");
        } else {
            System.out.println("El codigo introducido no es válido");
        }
    }

    private static int busquedaIncidenciaPorCodigo(Scanner scanner, ArrayList<Incidencia> incidencias) {
        System.out.println("Introduzca su codigo");
        int codigo = scanner.nextInt();
        scanner.nextLine();
        boolean encontrado = false;
        int i = 0;
        while (i < incidencias.size() && !encontrado) {
            Incidencia incidencia = incidencias.get(i);
            if (incidencia.getCodigo() == codigo) {
                System.out.println("Se ha encontrado su codigo " +  codigo);
                encontrado = true;
            } else {
                i++;
                System.out.println("No seha encontrado su codigo, intentelo de nuevo");
            }
        }
        return i;
    }

    /**
     * Comprueba si existen incidencias abiertas para un DNI.
     * 
     * @param dni         DNI.
     * @param dnis        DNIs de todas las incidencias.
     * @param finalizadas Estado de todas las incidencias.
     * @return Verdadero si existe alguna incidencia abierta para un DNI. Falso en
     *         caso contrario.
     */
    private static boolean existeIncidenciaAbiertaPorDNI(String dni, ArrayList<Incidencia> incidencias) {
        boolean encontrado = false;
        int i = 0;
        while (i < incidencias.size() && !encontrado) {
            Incidencia incidencia = incidencias.get(i); 
            if (incidencia.getDni().equals(dni) && !incidencia.getFinalizada()) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    /**
     * Comprueba si una incidencia existe.
     * 
     * @param codigo  Código de la incidencia.
     * @param codigos Códigos de todas las incidencias.
     * @return La posición de la incidencia si ya existe. El tamaño del array en
     *         caso
     *         contrario.
     */
    private static int buscaIncidenciaPorCodigo(int codigo, ArrayList<Incidencia> incidencias) {
        boolean encontrado = false;
        int i = 0;
        while (i < incidencias.size() && !encontrado) {
            Incidencia incidencia = incidencias.get(i);
            if (incidencia.getCodigo() == codigo) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }
}