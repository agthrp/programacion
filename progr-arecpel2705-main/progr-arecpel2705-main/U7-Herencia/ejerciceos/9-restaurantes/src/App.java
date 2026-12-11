/*Proyecto 9-restaurantes
Define la siguiente jerarquía de clases para modelar diferentes tipos de restaurantes:
● La clase Plato tiene los atributos nombre (String), precio (double) y
esVegetariano (boolean). Incluye un constructor con todos los atributos, sus
getters y el método mostrarPlato() que genera el mensaje "[nombre] -
[precio]€ [vegetariano/no vegetariano]".
● La clase Restaurante tiene los atributos nombre (String), direccion (String) y
carta (List<Plato>). Incluye dos constructores:
○ Un constructor completo con nombre y direccion, que inicialice la carta
vacía.
○ Un constructor reducido solo con nombre, que inicialice direccion como
"Sin dirección" y la carta vacía.
● Incluye sus getters, el método añadirPlato(Plato p) que añade un plato a la
carta, el método mostrarCarta() que genera un texto con el nombre del
restaurante y la información de cada plato llamando a mostrarPlato(), y el
método obtenerNumeroPLatos() que devuelve el número de platos de la carta.
● La clase RestauranteItaliano hereda de Restaurante y añade el atributo
regionItalia (String). Incluye dos constructores equivalentes a los de
Restaurante añadiendo regionItalia. Incluye su getter y el método
mostrarEspecialidad() que genera el mensaje "[nombre] es un
restaurante italiano especializado en la cocina de
[regionItalia].".
● La clase RestauranteJaponés hereda de Restaurante y añade el atributo
tieneBarra (boolean), indicando si tiene barra de sushi. Incluye dos
constructores equivalentes a los de Restaurante añadiendo tieneBarra.
Incluye su getter y el método mostrarBarra() que genera el mensaje "El
restaurante [nombre] [tiene/no tiene] barra de sushi.".
En la clase App crea un objeto de cada subclase, añade al menos tres platos a cada uno,
muestra la carta con mostrarCarta() y llama al método propio de cada subclase.
 */

public class App {
    public static void main(String[] args) throws Exception {
        ResturanteItaliano i = new ResturanteItaliano("VRG", "efr", "EFSRf");
        i.añadirPlato(new Plato("FEFS", 10, false));
        i.añadirPlato(new Plato("vgsr", 120, true));
        i.añadirPlato(new Plato("FefeseEFS", 17, false));
        System.out.println(i.mostrarCarta());
        System.out.println(i.mostrarEspecialidad());

        RestauranteJapones j = new RestauranteJapones("FGRGE", "fesferf", true);
        j.añadirPlato(new Plato("EFWEF", 40, false));
        j.añadirPlato(new Plato("EFefsfWEF", 10, true));
        j.añadirPlato(new Plato("EFgdfgdrWEF", 1510, true));
        System.out.println(j.mostrarBarra());
        System.out.println(j.mostrarBarra());
    }
}
