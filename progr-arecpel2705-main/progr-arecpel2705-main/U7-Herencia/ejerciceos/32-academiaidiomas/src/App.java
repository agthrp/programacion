/* Proyecto 32-academiaidiomas
Se desea desarrollar un prototipo para gestionar una academia de idiomas. El sistema debe
permitir administrar los diferentes tipos de cursos disponibles y los alumnos matriculados en
cada uno de ellos.
Un alumno se identifica por su número de expediente (texto), nombre, apellidos y nivel de
idioma (texto: A1, A2, B1, B2, C1, C2). Además, cada alumno puede tener o no contratado
un servicio de tutoría personalizada, lo que influirá en el cálculo del precio de su matrícula.
Todos los cursos comparten una serie de características comunes: código (texto), idioma,
número máximo de alumnos y duración en semanas. Además, todos los cursos mantienen
una lista de alumnos matriculados y tienen una descripción general. Sin embargo el cálculo
del precio de la matrícula varía en función del tipo de curso, por lo que no tiene sentido
definirlo de forma genérica para todos.
Todos los cursos tienen una descripción general que incluye el código, el idioma, la duración
y el número de alumnos matriculados. Sin embargo, cada tipo de curso amplía esta
descripción con información específica propia.
La academia dispone de tres tipos de cursos:
● Curso presencial: se imparte en las instalaciones de la academia. El precio base de
la matrícula es de 200€. Si el alumno tiene contratada la tutoría personalizada se
añaden 50€. La descripción del curso presencial añade a la descripción general el
aula asignada (atributo específico) y el horario (atributo específico).
● Curso online: se imparte a través de una plataforma digital. El precio base de la
matrícula es de 120€. Si el alumno tiene contratada la tutoría personalizada se
añaden 30€. Además, si el número de alumnos matriculados supera los dos tercios
del máximo se aplica un recargo del 10% sobre el precio base por alta demanda. La
descripción del curso online añade a la descripción general la plataforma utilizada
(atributo específico).
● Curso intensivo: se imparte de forma intensiva en un período corto de tiempo. El
precio base de la matrícula es de 350€. Si el alumno tiene contratada la tutoría
personalizada se añaden 80€. Además se aplica un descuento del 5% por cada
semana de duración del curso. La descripción del curso intensivo añade a la
descripción general el número de horas diarias (atributo específico).
Todas las clases deben tener una representación textual completa.
A la hora de diseñar el modelo reflexiona sobre qué elementos son comunes a todos los
cursos y cuáles son específicos de cada tipo, qué operaciones tienen sentido definir de
forma genérica y cuáles deben particularizarse, qué métodos conviene sobrescribir
completamente y cuáles conviene ampliar reutilizando el comportamiento de la superclase,
y qué relaciones existen entre las clases.
Aplicativo
El aplicativo debe gestionar una academia de idiomas. Para ello se dispondrá de un menú
principal con las siguientes opciones:
=== GESTIÓN DE ACADEMIA DE IDIOMAS ===
1. Crear curso presencial
2. Crear curso online
3. Crear curso intensivo
4. Listar todos los cursos
5. Buscar curso por código
6. Matricular alumno en un curso
7. Listar alumnos de un curso
8. Consultar precio de matrícula de un alumno
9. Consultar recaudación total de un curso
0. Salir
Algunas consideraciones sobre el aplicativo:
● No se puede matricular un alumno en un curso si el número máximo de alumnos ya
ha sido alcanzado.
● No se puede matricular un alumno que ya esté matriculado en ese curso (mismo
número de expediente).
● La recaudación total de un curso es la suma de los precios de matrícula de todos
sus alumnos. */

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // Scanner y academia se crean en main y se pasan como parámetros
        Scanner scanner = new Scanner(System.in);
        Academia academia = new Academia("LinguaSchool");

        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1 -> crearCursoPresencial(scanner, academia);
                case 2 -> crearCursoOnline(scanner, academia);
                case 3 -> crearCursoIntensivo(scanner, academia);
                case 4 -> listarCursos(academia);
                case 5 -> buscarCurso(scanner, academia);
                case 6 -> matricularAlumno(scanner, academia);
                case 7 -> listarAlumnos(scanner, academia);
                case 8 -> consultarPrecioMatricula(scanner, academia);
                case 9 -> consultarRecaudacion(scanner, academia);
                case 0 -> System.out.println("Hasta pronto.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    // Muestra el menú principal
    private static void mostrarMenu() {
        System.out.println("\n=== GESTIÓN DE ACADEMIA DE IDIOMAS ===");
        System.out.println("1. Crear curso presencial");
        System.out.println("2. Crear curso online");
        System.out.println("3. Crear curso intensivo");
        System.out.println("4. Listar todos los cursos");
        System.out.println("5. Buscar curso por código");
        System.out.println("6. Matricular alumno en un curso");
        System.out.println("7. Listar alumnos de un curso");
        System.out.println("8. Consultar precio de matrícula de un alumno");
        System.out.println("9. Consultar recaudación total de un curso");
        System.out.println("0. Salir");
    }

    // Crea un curso presencial
    private static void crearCursoPresencial(Scanner scanner, Academia academia) {
        System.out.println("\n-- Crear curso presencial --");
        String codigo = leerTexto(scanner, "Código: ");
        String idioma = leerTexto(scanner, "Idioma: ");
        System.out.print("Número máximo de alumnos: ");
        int maxAlumnos = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Duración (semanas): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        String aula = leerTexto(scanner, "Aula: ");
        String horario = leerTexto(scanner, "Horario: ");
        academia.agregarCursoPresencial(codigo, idioma, maxAlumnos,
                duracion, aula, horario);
        System.out.println("Curso presencial creado correctamente.");
    }

    // Crea un curso online
    private static void crearCursoOnline(Scanner scanner, Academia academia) {
        System.out.println("\n-- Crear curso online --");
        String codigo = leerTexto(scanner, "Código: ");
        String idioma = leerTexto(scanner, "Idioma: ");
        System.out.print("Número máximo de alumnos: ");
        int maxAlumnos = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Duración (semanas): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        String plataforma = leerTexto(scanner, "Plataforma: ");
        academia.agregarCursoOnline(codigo, idioma, maxAlumnos,
                duracion, plataforma);
        System.out.println("Curso online creado correctamente.");
    }

    // Crea un curso intensivo
    private static void crearCursoIntensivo(Scanner scanner, Academia academia) {
        System.out.println("\n-- Crear curso intensivo --");
        String codigo = leerTexto(scanner, "Código: ");
        String idioma = leerTexto(scanner, "Idioma: ");
        System.out.print("Número máximo de alumnos: ");
        int maxAlumnos = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Duración (semanas): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Horas diarias: ");
        int horasDiarias = scanner.nextInt();
        scanner.nextLine();
        academia.agregarCursoIntensivo(codigo, idioma, maxAlumnos,
                duracion, horasDiarias);
        System.out.println("Curso intensivo creado correctamente.");
    }

    // Lista todos los cursos de la academia
    private static void listarCursos(Academia academia) {
        System.out.println("\n-- Listar cursos --");
        System.out.println(academia.mostrarCursos());
    }

    // Busca un curso por código y muestra su descripción
    private static void buscarCurso(Scanner scanner, Academia academia) {
        System.out.println("\n-- Buscar curso --");
        String codigo = leerTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (!academia.existeCurso(codigoCurso)) {
            System.out.println("El curso con código " + codigo +
                    " no existe en la academia.");
        } else {
            System.out.println(academia.obtenerDescripcionDeCurso(codigo));
        }
    }

    // Matricula un alumno en un curso
    private static void matricularAlumno(Scanner scanner, Academia academia) {
        System.out.println("\n-- Matricular alumno --");
        String codigoCurso = leerTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (!academia.existeCurso(codigoCurso)) {
            System.out.println("El curso con código " + codigoCurso +
                    " no existe en la academia.");
        } else if (!c.tienePlazasDisponibles()) {
            System.out.println("El curso con código " + codigoCurso +
                    " no tiene plazas disponibles.");
        } else {
            String numeroExpediente = leerTexto(scanner, "Número de expediente: ");
            if (academia.existeAlumno(codigoCurso, numeroExpediente)) {
                System.out.println("El alumno con expediente " + numeroExpediente +
                        " ya está matriculado en este curso.");
            } else {
                String nombre = leerTexto(scanner, "Nombre: ");
                String apellidos = leerTexto(scanner, "Apellidos: ");
                String nivelIdioma = leerTexto(scanner, "Nivel de idioma: ");
                boolean tieneTutoria = leerBooleano(scanner,
                        "¿Tiene tutoría personalizada? (s/n): ");
                academia.matricularAlumno(codigoCurso, numeroExpediente,
                        nombre, apellidos, nivelIdioma, tieneTutoria);
                System.out.println("Alumno matriculado correctamente.");
            }
        }
    }

    // Lista los alumnos de un curso
    private static void listarAlumnos(Scanner scanner, Academia academia) {
        System.out.println("\n-- Listar alumnos --");
        String codigoCurso = leerTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (!academia.existeCurso(codigoCurso)) {
            System.out.println("El curso con código " + codigoCurso +
                    " no existe en la academia.");
        } else {
            System.out.println(academia.mostrarAlumnosDeCurso(codigoCurso));
        }
    }

    // Consulta el precio de matrícula de un alumno en un curso
    private static void consultarPrecioMatricula(Scanner scanner,
            Academia academia) {
        System.out.println("\n-- Consultar precio de matrícula --");
        String codigoCurso = leerTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (!academia.existeCurso(codigoCurso)) {
            System.out.println("El curso con código " + codigoCurso +
                    " no existe en la academia.");
        } else {
            String numeroExpediente = leerTexto(scanner, "Número de expediente: ");
            if (!academia.existeAlumno(codigoCurso, numeroExpediente)) {
                System.out.println("El alumno con expediente " + numeroExpediente +
                        " no está matriculado en este curso.");
            } else {
                System.out.println(academia.consultarPrecioMatricula(
                        codigoCurso, numeroExpediente));
            }
        }
    }

    // Consulta la recaudación total de un curso
    private static void consultarRecaudacion(Scanner scanner, Academia academia) {
        System.out.println("\n-- Consultar recaudación --");
        String codigoCurso = leerTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (academia.existeCurso(codigoCurso)) {
            System.out.println(academia.consultarRecaudacionDeCurso(codigoCurso));
        } else {
            System.out.println("El curso con código " + codigoCurso +
                    " no existe en la academia.");
        }
    }

    // Lee una cadena de texto por consola
    private static String leerTexto(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    // Lee un valor booleano por consola (s/n)
    private static boolean leerBooleano(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().equalsIgnoreCase("s");
    }
}
