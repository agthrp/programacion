/*
Crea una clase llamada Autor, con los siguientes atributos y métodos:

String nombre. Representa el nombre del autor.
String nacionalidad. Representa la nacionalidad del autor.
String toString(). Información textual del autor.
	
A continuación crea una clase Libro, con los siguientes atributos y métodos:

String título. Representa el título del libro.
int añoPublicacion. Represente el año de publicación del libro.
Autor autor. Representa el autor del libro.
String toString(). Información textual del libro.

A continuación en el método main de la clase App crea tres autores y cinco libros, relacionándolos entre sí. 
Muestra por pantalla la información.
 */
public class App {
    public static void main(String[] args) throws Exception {
        Autor autor1 = new Autor("Gabriel García Márquez", "Colombiana");
        Autor autor2 = new Autor("Isabel Allende", "Chilena");
        Autor autor3 = new Autor("Mario Vargas Llosa", "Peruana");

        System.out.println(autor1.info());
        System.out.println(autor2.info());
        System.out.println(autor3.info());

        Libro libro1 = new Libro("Cien Años de Soledad", 1967, autor1);
        Libro libro2 = new Libro("El Amor en los Tiempos del Cólera", 1985, autor1);
        Libro libro3 = new Libro("La Casa de los Espíritus", 1982, autor2);
        Libro libro4 = new Libro("Eva Luna", 1987, autor2);
        Libro libro5 = new Libro("La Ciudad y los Perros", 1963, autor3);

        System.out.println(libro1.info());
        System.out.println(libro2.info());
        System.out.println(libro3.info()); 
        System.out.println(libro4.info());
        System.out.println(libro5.info());
    }
}
