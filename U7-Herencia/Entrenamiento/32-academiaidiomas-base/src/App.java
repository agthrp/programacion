import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {

        // Scanner y academia se crean en main y se pasan como parámetros
        Scanner scanner = new Scanner(System.in);
        Academia academia = new Academia("LinguaSchool");

        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion) {
                case 1 -> creaCursoPresencial(scanner, academia);
                case 2 -> creaCursoOnline(scanner, academia);
                case 3 -> creaCursoIntensivo(scanner, academia);
                case 4 -> listaCursos(academia);
                case 5 -> buscaCurso(scanner, academia);
                case 6 -> matriculaAlumno(scanner, academia);
                case 7 -> listaAlumnos(scanner, academia);
                case 8 -> consultaPrecioMatricula(scanner, academia);
                case 9 -> consultaRecaudacion(scanner, academia);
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
    private static void creaCursoPresencial(Scanner scanner, Academia academia) {
        System.out.println("\n-- Crear curso presencial --");
        String codigo = leeTexto(scanner, "Código: ");
        String idioma = leeTexto(scanner, "Idioma: ");
        System.out.print("Número máximo de alumnos: ");
        int maxAlumnos = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Duración (semanas): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        String aula = leeTexto(scanner, "Aula: ");
        String horario = leeTexto(scanner, "Horario: ");
        academia.agregaCursoPresencial(codigo, idioma, maxAlumnos, duracion, aula, horario);
        System.out.println("Curso presencial creado correctamente.");
    }

    // Crea un curso online
    private static void creaCursoOnline(Scanner scanner, Academia academia) {
        System.out.println("\n-- Crear curso online --");
        String codigo = leeTexto(scanner, "Código: ");
        String idioma = leeTexto(scanner, "Idioma: ");
        System.out.print("Número máximo de alumnos: ");
        int maxAlumnos = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Duración (semanas): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        String plataforma = leeTexto(scanner, "Plataforma: ");
        academia.agregaCursoOnline(codigo, idioma, maxAlumnos, duracion, plataforma);
        System.out.println("Curso online creado correctamente.");
    }

    // Crea un curso intensivo
    private static void creaCursoIntensivo(Scanner scanner, Academia academia) {
        System.out.println("\n-- Crear curso intensivo --");
        String codigo = leeTexto(scanner, "Código: ");
        String idioma = leeTexto(scanner, "Idioma: ");
        System.out.print("Número máximo de alumnos: ");
        int maxAlumnos = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Duración (semanas): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Horas diarias: ");
        int horasDiarias = scanner.nextInt();
        scanner.nextLine();
        academia.agregaCursoIntensivo(codigo, idioma, maxAlumnos, duracion, horasDiarias);
        System.out.println("Curso intensivo creado correctamente.");
    }

    // Lista todos los cursos de la academia
    private static void listaCursos(Academia academia) {
        System.out.println("\n-- Listar cursos --");
        System.out.println(academia.muestraCursos());
    }

    // Busca un curso por código y muestra su descripción
    private static void buscaCurso(Scanner scanner, Academia academia) throws Exception {
        System.out.println("\n-- Buscar curso --");
        String codigo = leeTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (academia.existeCurso(codigo)) {
            System.out.println(academia.descripcionCurso(codigo));
        } else {
            System.out.println("El curso con código " + codigo + " no existe en la academia.");
        }
    }

    // Matricula un alumno en un curso
    private static void matriculaAlumno(Scanner scanner, Academia academia) throws Exception {
        System.out.println("\n-- Matricular alumno --");
        String codigoCurso = leeTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (!academia.existeCurso(codigoCurso)) {
            System.out.println("El curso con código " + codigoCurso + " no existe en la academia.");
        } else if (!academia.cursoConPlazasDisponibles(codigoCurso)) {
            System.out.println("El curso con código " + codigoCurso + " no tiene plazas disponibles.");
        } else {
            String numeroExpediente = leeTexto(scanner, "Número de expediente: ");
            if (academia.existeAlumnoEnCurso(codigoCurso, numeroExpediente)) {
                System.out.println(
                        "El alumno con expediente " + numeroExpediente + " ya está matriculado en este curso.");
            } else {
                String nombre = leeTexto(scanner, "Nombre: ");
                String apellidos = leeTexto(scanner, "Apellidos: ");
                String nivelIdioma = leeTexto(scanner, "Nivel de idioma: ");
                boolean tieneTutoria = leeBooleano(scanner, "¿Tiene tutoría personalizada? (s/n): ");
                academia.matriculaAlumno(codigoCurso, numeroExpediente, nombre, apellidos, nivelIdioma, tieneTutoria);
                System.out.println("Alumno matriculado correctamente.");
            }
        }
    }

    // Lista los alumnos de un curso
    private static void listaAlumnos(Scanner scanner, Academia academia) throws Exception{
        System.out.println("\n-- Listar alumnos --");
        String codigoCurso = leeTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (academia.existeCurso(codigoCurso)) {
            System.out.println(academia.muestraAlumnosDeCurso(codigoCurso));
        } else {
            System.out.println("El curso con código " + codigoCurso + " no existe en la academia.");
        }
    }

    // Consulta el precio de matrícula de un alumno en un curso
    private static void consultaPrecioMatricula(Scanner scanner,
            Academia academia) throws Exception {
        System.out.println("\n-- Consultar precio de matrícula --");
        String codigoCurso = leeTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (!academia.existeCurso(codigoCurso)) {
            System.out.println("El curso con código " + codigoCurso + " no existe en la academia.");
        } else {
            String numeroExpediente = leeTexto(scanner, "Número de expediente: ");
            if (!academia.existeAlumnoEnCurso(codigoCurso, numeroExpediente)) {
                System.out.println(
                        "El alumno con expediente " + numeroExpediente + " no está matriculado en este curso.");
            } else {
                System.out.println(academia.consultaPrecioMatricula(codigoCurso, numeroExpediente));
            }
        }
    }

    // Consulta la recaudación total de un curso
    private static void consultaRecaudacion(Scanner scanner, Academia academia) throws Exception {
        System.out.println("\n-- Consultar recaudación --");
        String codigoCurso = leeTexto(scanner, "Código del curso: ");

        // Comprobación previa en App antes de llamar al método
        if (academia.existeCurso(codigoCurso)) {
            System.out.println(academia.consultaRecaudacionDeCurso(codigoCurso));
        } else {
            System.out.println("El curso con código " + codigoCurso + " no existe en la academia.");
        }
    }

    // Lee una cadena de texto por consola
    private static String leeTexto(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    // Lee un valor booleano por consola (s/n)
    private static boolean leeBooleano(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().equalsIgnoreCase("s");
    }
}