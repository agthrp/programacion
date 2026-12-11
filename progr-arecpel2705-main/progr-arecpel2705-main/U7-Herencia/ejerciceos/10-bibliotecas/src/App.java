/* Proyecto 10-bibliotecas
Define la siguiente jerarquía de clases para modelar diferentes tipos de bibliotecas:
● La clase Socio tiene los atributos nombre (String), apellidos (String) y
numeroSocio (int). Incluye un constructor con todos los atributos, sus getters y el
método mostrarSocio() que genera el mensaje "Socio nº[numeroSocio]:
[nombre] [apellidos].".
● La clase Biblioteca tiene los atributos nombre (String), localidad (String),
socios (List<Socio>) y libros (List<String>). Incluye dos constructores:
○ Un constructor completo con nombre y localidad, que inicialice ambas
listas vacías.
○ Un constructor reducido solo con nombre, que inicialice localidad como
"Sin localidad" y ambas listas vacías.
● Incluye sus getters, el método darDeAltaSocio(Socio s) que añade un socio a
la lista, el método añadirLibro(String titulo) que añade un libro a la lista, el
método mostrarSocios() que genera un texto con el nombre de la biblioteca y la
información de cada socio llamando a mostrarSocio(), y el método
mostrarLibros() que genera un texto con el nombre de la biblioteca y el título de
cada libro.
● La clase BibliotecaMunicipal hereda de Biblioteca y añade el atributo
horario (String). Incluye dos constructores equivalentes a los de Biblioteca
añadiendo horario. Incluye su getter y el método mostrarHorario() que genera
el mensaje "La biblioteca [nombre] abre en el siguiente horario:
[horario].".
● La clase BibliotecaUniversitaria hereda de Biblioteca y añade el atributo
universidad (String). Incluye dos constructores equivalentes a los de
Biblioteca añadiendo universidad. Incluye su getter y el método
mostrarUniversidad() que genera el mensaje "La biblioteca [nombre]
pertenece a la universidad [universidad].".
En la clase App crea un objeto de cada subclase, añade al menos tres socios y tres libros a
cada uno, muestra los socios con mostrarSocios(), muestra los libros con
mostrarLibros() y llama al método propio de cada subclase. */

public class App {
    public static void main(String[] args) throws Exception {
    }
}
