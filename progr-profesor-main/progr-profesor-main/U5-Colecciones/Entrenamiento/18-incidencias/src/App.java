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
public class App {
    public static void main(String[] args) throws Exception {
        // Empezamos a utilizar constantes
        final int TAMAÑO_REGISTRO = 8;

        // Creamos los arrays para almacenar la información indicada
        // Los nombres los inicializamos para evitar los valores null
        int[] codigos = new int[TAMAÑO_REGISTRO];
        String[] dnis = inicializa(TAMAÑO_REGISTRO);
        String[] descripciones = inicializa(TAMAÑO_REGISTRO);
        boolean[] finalizadas = new boolean[TAMAÑO_REGISTRO];
        String[] observaciones = inicializa(TAMAÑO_REGISTRO);

        // Creamos el scanner (mejor aquí, dentro de main)
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        int opcion;
        do {
            opcion = menu(scanner);
            switch (opcion) {
                case 1:
                    // Registro de incidencia
                    registraIncidencia(scanner, codigos, dnis, descripciones, finalizadas, observaciones);
                    break;
                case 2:
                    // Modificación de incidencia
                    modificaIncidencia(scanner, codigos, dnis, descripciones, finalizadas, observaciones);
                    break;
                case 3:
                    // Búsqueda de incidencia por código
                    busquedaIncidenciaPorCodigo(scanner, codigos, dnis, descripciones, finalizadas, observaciones);
                    break;
                case 4:
                    // Búsqueda de incidencias por DNI
                    busquedaIncidenciasPorDNI(scanner, codigos, dnis, descripciones, finalizadas, observaciones);
                    break;
                case 5:
                    // Resolución de incidencia
                    resuelveIncidencia(scanner, codigos, dnis, descripciones, finalizadas, observaciones);
                    break;
                case 6:
                    // Estado actual del registro
                    muestraEstadoActual(codigos, dnis, descripciones, finalizadas, observaciones);
                    break;
                default:
                    // Mensaje de error
                    break;
            }
        } while (opcion > 0);
    }

    /**
     * Crea un array para las cadenas con "" por defecto.
     * 
     * @param tamañoCatalog Tamaño del array.
     * @return Array inicializado a "".
     */
    private static String[] inicializa(int tamañoCatalog) {
        String[] nombres = new String[tamañoCatalog];
        for (int i = 0; i < tamañoCatalog; i++) {
            nombres[i] = "";
        }
        return nombres;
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
    private static int generaNuevoCodigo(int[] codigos) {
        int nuevoCodigo = generaAleatorio(1, 1000);
        while (buscaIncidenciaPorCodigo(nuevoCodigo, codigos) < codigos.length) {
            nuevoCodigo = generaAleatorio(1, 1000);
        }
        return nuevoCodigo;
    }

    /**
     * Gestiona la opción para registrar una nueva incidencia.
     * 
     * @param scanner       Escáner para lectura desde teclado.
     * @param codigos       Códigos de incidencias.
     * @param dnis          DNIs de las personas que han registrado incidencias.
     * @param descripciones Descripciones de las incidencias.
     * @param finalizadas   Estados de las incidencias.
     * @param observaciones Observaciones sobre la resolución de las incidencias.
     */
    private static void registraIncidencia(java.util.Scanner scanner, int[] codigos, String[] dnis,
            String[] descripciones,
            boolean[] finalizadas, String[] observaciones) {
        // Solicitamos la información necesaria para comprobar si es posible la
        // operación
        System.out.print("Introduzca su DNI... ");
        String dni = scanner.nextLine();

        if (existeIncidenciaAbiertaPorDNI(dni, dnis, finalizadas)) {
            // Ya existe una incidencia abierta para el DNI
            System.out.println("ERROR: ya existe una incidencia abierta para el DNI indicado.");
        } else {
            int posicionLibre = buscaPosicionLibre(codigos);
            if (posicionLibre == dnis.length) {
                // No hay posiciones libres
                System.out.println("ERROR: no hay posiciones libres en el registro.");
            } else {
                // Solicitamos la información restante al usuario
                System.out.print("Introduzca la descripción de la incidencia... ");
                String descripcion = scanner.nextLine();

                // Rellenamos las posiciones e informamos
                codigos[posicionLibre] = generaNuevoCodigo(codigos);
                dnis[posicionLibre] = dni;
                descripciones[posicionLibre] = descripcion;
                finalizadas[posicionLibre] = false;
                observaciones[posicionLibre] = "";
                System.out.println("OK: incidencia registrada satisfactoriamente.");
            }
        }
    }

    /**
     * Gestiona la opción modificar una incidencia.
     * 
     * @param scanner       Escáner para lectura desde teclado.
     * @param codigos       Códigos de incidencias.
     * @param dnis          DNIs de las personas que han registrado incidencias.
     * @param descripciones Descripciones de las incidencias.
     * @param finalizadas   Estados de las incidencias.
     * @param observaciones Observaciones sobre la resolución de las incidencias.
     */
    private static void modificaIncidencia(java.util.Scanner scanner, int[] codigos, String[] dnis,
            String[] descripciones,
            boolean[] finalizadas, String[] observaciones) {
        // Solicitamos la información necesaria para comprobar si es posible la
        // operación
        System.out.print("Introduzca el código de la incidencia... ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        // Buscamos la incidencia intentando obtener su posición
        int posicion = buscaIncidenciaPorCodigo(codigo, codigos);

        if (posicion < codigos.length && !finalizadas[posicion]) {
            // Incidencia encontrada y no finalizada
            System.out.println("DESCRIPCIÓN ACTUAL");
            System.out.println(descripciones[posicion]);
            // Solicitamos la información restante al usuario
            System.out.print("Introduzca la nueva descripción de la incidencia... ");
            String descripcion = scanner.nextLine();
            // Rellenamos las posiciones e informamos
            descripciones[posicion] = descripcion;
            System.out.println("OK: incidencia modificada satisfactoriamente.");
        } else {
            // El código no existe
            System.out.println("ERROR: el código no existe.");
        }
    }

    /**
     * Gestiona la opción para buscar una incidencia por su código.
     * 
     * @param scanner       Escáner para lectura desde teclado.
     * @param codigos       Códigos de incidencias.
     * @param dnis          DNIs de las personas que han registrado incidencias.
     * @param descripciones Descripciones de las incidencias.
     * @param finalizadas   Estados de las incidencias.
     * @param observaciones Observaciones sobre la resolución de las incidencias.
     */
    private static void busquedaIncidenciaPorCodigo(java.util.Scanner scanner, int[] codigos, String[] dnis,
            String[] descripciones, boolean[] finalizadas, String[] observaciones) {
        // Solicitamos la información al usuario
        System.out.print("Introduzca el código de la incidencia... ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        // Buscamos la incidencia intentando obtener su posición
        int posicion = buscaIncidenciaPorCodigo(codigo, codigos);

        if (posicion < codigos.length) {
            // Incidencia encontrada
            System.out.println("INFORMACIÓN DE LA INCIDENCIA");
            imprimeIncidencia(codigos[posicion], dnis[posicion], descripciones[posicion], finalizadas[posicion],
                    observaciones[posicion]);
        } else {
            // El código no existe
            System.out.println("ERROR: el código no existe.");
        }
    }

    private static void busquedaIncidenciasPorDNI(java.util.Scanner scanner, int[] codigos, String[] dnis,
            String[] descripciones, boolean[] finalizadas, String[] observaciones) {
        // Solicitamos la información al usuario
        System.out.print("Introduzca el DNI... ");
        String dni = scanner.nextLine();

        // Para imprimir el mensaje si no hay incidencias para el DNI
        boolean incidenciasPorDNI = false;
        for (int i = 0; i < codigos.length; i++) {
            // Recorremos las incidencias
            if (dnis[i].equals(dni)) {
                // Si coincide el DNI con el introducido
                incidenciasPorDNI = true;
                System.out.println("INFORMACIÓN DE LA INCIDENCIA");
                imprimeIncidencia(codigos[i], dnis[i], descripciones[i], finalizadas[i], observaciones[i]);
            }
        }

        if (!incidenciasPorDNI) {
            System.out.println("No se han encontrado incidencias para el DNI.");
        }
    }

    /**
     * Gestiona la opción para resolver una incidencia.
     * 
     * @param scanner       Escáner para lectura desde teclado.
     * @param codigos       Códigos de incidencias.
     * @param dnis          DNIs de las personas que han registrado incidencias.
     * @param descripciones Descripciones de las incidencias.
     * @param finalizadas   Estados de las incidencias.
     * @param observaciones Observaciones sobre la resolución de las incidencias.
     */
    private static void resuelveIncidencia(java.util.Scanner scanner, int[] codigos, String[] dnis,
            String[] descripciones, boolean[] finalizadas, String[] observaciones) {

        // Solicitamos la información necesaria para comprobar si es posible la
        // operación
        System.out.print("Introduzca el código de la incidencia... ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        // Buscamos la incidencia intentando obtener su posición
        int posicion = buscaIncidenciaPorCodigo(codigo, codigos);

        if (posicion < codigos.length && !finalizadas[posicion]) {
            // Solicitamos la información restante al usuario
            System.out.print("Introduzca las observaciones relativas a su resolución... ");
            String descripcion = scanner.nextLine();
            // Rellenamos las posiciones e informamos
            finalizadas[posicion] = true;
            observaciones[posicion] = descripcion;
            System.out.println("OK: incidencia resuelta satisfactoriamente.");
            // El nombre de producto ya existe

        } else {
            // El código no existe
            System.out.println("ERROR: el código no existe.");
        }
    }

    /**
     * Muestra el estado actual del registro.
     * 
     * @param codigos       Códigos de incidencias.
     * @param dnis          DNIs de las personas que han registrado incidencias.
     * @param descripciones Descripciones de las incidencias.
     * @param finalizadas   Estados de las incidencias.
     * @param observaciones Observaciones sobre la resolución de las incidencias.
     */
    private static void muestraEstadoActual(int[] codigos, String[] dnis, String[] descripciones, boolean[] finalizadas,
            String[] observaciones) {
        System.out.println("REGISTRO COMPLETO DE INCIDENCIAS");
        // Recorremos y mostramos
        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] > 0) {
                System.out.println("INFORMACIÓN DE INCIDENCIA");
                imprimeIncidencia(codigos[i], dnis[i], descripciones[i], finalizadas[i], observaciones[i]);
            }
        }
    }

    /**
     * Imprime por pantalla una incidencia.
     * 
     * @param codigos       Códigos de incidencias.
     * @param dnis          DNIs de las personas que han registrado incidencias.
     * @param descripciones Descripciones de las incidencias.
     * @param finalizadas   Estados de las incidencias.
     * @param observaciones Observaciones sobre la resolución de las incidencias.
     */
    private static void imprimeIncidencia(int codigo, String dni, String descripcion, boolean finalizada,
            String observaciones) {
        System.out.println("CODIGO: " + codigo);
        System.out.println("DNI: " + dni);
        System.out.println("DESCRIPCIÓN: " + descripcion);
        if (finalizada) {
            System.out.println("ESTADO: Finalizada");
            System.out.println("OBSERVACIONES: " + observaciones);
        } else {
            System.out.println("ESTADO: En proceso");
        }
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
    private static boolean existeIncidenciaAbiertaPorDNI(String dni, String[] dnis, boolean[] finalizadas) {
        boolean encontrado = false;
        int i = 0;
        while (i < dnis.length && !encontrado) {
            if (dnis[i].equals(dni) && !finalizadas[i]) {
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
    private static int buscaIncidenciaPorCodigo(int codigo, int[] codigos) {
        boolean encontrado = false;
        int i = 0;
        while (i < codigos.length && !encontrado) {
            if (codigos[i] == codigo) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }

    /**
     * Busca la primera posición libre.
     * 
     * @param codigos Códigos de incidencias.
     * @return Primera posición libre.
     */
    private static int buscaPosicionLibre(int[] codigos) {
        boolean encontrado = false;
        int i = 0;
        while (i < codigos.length && !encontrado) {
            if (codigos[i] == 0) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return i;
    }
}
