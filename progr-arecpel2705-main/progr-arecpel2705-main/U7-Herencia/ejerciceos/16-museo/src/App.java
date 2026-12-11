/* Proyecto 16-museo
Define la siguiente jerarquía de clases para modelar diferentes tipos de obras de arte de un
museo:
● La clase abstracta ObraDeArte tiene los atributos private titulo (String),
autor (String), anio (int) y valorEstimado (double). Incluye dos constructores:
○ Un constructor completo con todos los atributos.
○ Un constructor reducido con titulo, autor y anio, que inicialice
valorEstimado a 0.0.
● Incluye sus getters, sobrescribe toString() devolviendo "[titulo] - [autor]
([anio])" y declara el método abstracto calcularSeguro() que devuelve un
double con el coste anual del seguro de la obra. Nota: los atributos son private
porque las subclases usarán super.toString() y no necesitarán acceder a ellos
directamente.
● La clase Pintura hereda de ObraDeArte y añade los atributos private tecnica
(String) y dimensiones (String). Incluye dos constructores equivalentes a los de
ObraDeArte añadiendo tecnica y dimensiones. Incluye sus getters, implementa
calcularSeguro() devolviendo el 2% del valor estimado, sobrescribe
toString() usando super.toString() más " - [tecnica] -
[dimensiones]" y añade el método restaurar() que devuelve un String con
el mensaje "Restaurando la pintura [titulo] con técnica
[tecnica].".
● La clase Escultura hereda de ObraDeArte y añade los atributos private
material (String) y peso (double) en kg. Incluye dos constructores equivalentes
a los de ObraDeArte añadiendo material y peso. Incluye sus getters,
implementa calcularSeguro() devolviendo el 3% del valor estimado más 500€
adicionales por cada 100 kg de peso, sobrescribe toString() usando
super.toString() más " - [material] - [peso] kg" y añade el método
calcularCosteTransporte() que devuelve un double con el coste de
transporte calculado como 50€ por cada 10 kg de peso.
● La clase Fotografia hereda de ObraDeArte y añade el atributo private
edicion (int). Incluye dos constructores equivalentes a los de ObraDeArte
añadiendo edicion. Incluye su getter, implementa calcularSeguro()
devolviendo el 1% del valor estimado dividido entre el número de copias de la
edición, no sobrescribe toString() y añade el método imprimirCopia() que
devuelve un String con el mensaje "Imprimiendo copia de [titulo] -
Edición de [edicion] copias.".
● La clase Museo tiene los atributos private nombre (String), ciudad (String) y
coleccion (List<ObraDeArte>). Incluye dos constructores:
○ Un constructor completo con nombre y ciudad, que inicialice la colección
vacía.
○ Un constructor reducido solo con nombre, que inicialice ciudad como "Sin
ciudad" y la colección vacía.
● Incluye getters solo para nombre y ciudad, el método
agregarObra(ObraDeArte o) que añade una obra a la colección, el método
mostrarColeccion() que devuelve un String con el nombre del museo y la
nformación de cada obra, el método calcularSeguroTotal() que devuelve el
coste total del seguro de todas las obras, y el método mostrarSeguroPorObra()
que devuelve un String con el título y el coste del seguro de cada obra.
En la clase App:
● Crea un objeto Museo con al menos dos obras de cada subclase, usando
constructores completos y reducidos.
● Muestra la colección completa con mostrarColeccion().
● Imprime el coste total del seguro con calcularSeguroTotal().
● Muestra el seguro por obra con mostrarSeguroPorObra().
● Crea objetos individuales de cada subclase y llama a sus métodos propios. */

public class App {
    public static void main(String[] args) throws Exception {

    }
}
