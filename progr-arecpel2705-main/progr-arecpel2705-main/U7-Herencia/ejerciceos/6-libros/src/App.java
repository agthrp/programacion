/* 6-libros
Define la siguiente jerarquía de clases para modelar diferentes tipos de libros:
● La clase Libro tiene los atributos titulo (String), autor (String),
anioPublicacion (int) y numeroPaginas (int). Incluye dos constructores:
○ Un constructor completo con todos los atributos.
○ Un constructor reducido con solo titulo y autor, que inicialice
anioPublicacion a 0 y numeroPaginas a 0.
● Incluye sus getters y el método mostrarFicha() que imprime por pantalla el título,
autor, año de publicación y número de páginas.
● La clase LibroDigital hereda de Libro y añade el atributo formatoArchivo
(String), por ejemplo "PDF", "EPUB"… Incluye dos constructores equivalentes a los
de Libro añadiendo formatoArchivo. Incluye su getter y el método
descargar() que imprime por pantalla el mensaje "Descargando [titulo] en
formato [formatoArchivo]...".
● La clase LibroAudio hereda de Libro y añade el atributo duracionMinutos
(int). Incluye dos constructores equivalentes a los de Libro añadiendo
duracionMinutos. Incluye su getter y el método reproducir() que imprime por
pantalla el mensaje "Reproduciendo [titulo] - Duración:
[duracionMinutos] minutos.".
En la clase App crea al menos cuatro objetos: uno de cada subclase usando el constructor
completo y uno de cada subclase usando el constructor reducido. Muestra su información
con mostrarFicha() y llama al método propio de cada subclase */

public class App {
    public static void main(String[] args) throws Exception {
        LibroDigital librodigi = new LibroDigital("Dario Payo", "Xaimi", 1999, 67, "Pdf");
        LibroDigital librodigi2 = new LibroDigital("Deivi y la fragoneta", "Dario Rumano", "PDf");
        LibroAudio libroaudi = new LibroAudio("Vio la Velera", "Cuchilla", 1800, 33, 90);
        LibroAudio libroaudi2 = new LibroAudio("Xiaomi y el Delegado", "Sergio Nabos", 85);

        System.out.println(librodigi.mostrarFicha());
        System.out.println(librodigi.descargar());

        System.out.println(librodigi2.mostrarFicha());
        System.out.println(librodigi2.descargar());

        System.out.println(libroaudi.mostrarFicha());
        System.out.println(libroaudi.reproducir());

        System.out.println(libroaudi2.mostrarFicha());
        System.out.println(libroaudi2.reproducir());
    }
}
