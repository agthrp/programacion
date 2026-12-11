/* Crea una clase que represente un evento que tiene lugar en una fecha y hora concretas. El
evento debe almacenar información básica como su nombre, el lugar donde se celebra, el
momento en el que comienza y el precio de la entrada.
La clase debe permitir:
● Crear un evento indicando todos sus datos, incluido el precio. También debe ser
posible crear un evento indicando únicamente el nombre y la fecha y hora de inicio,
asignando un lugar y un precio inicial por defecto (“Indeterminado” y 0).
● Cambiar el lugar del evento una vez creado.
● Modificar el precio del evento de distintas formas:
○ Asignando directamente un nuevo precio.
○ Aplicando un descuento a partir de un porcentaje indicado.
● Comprobar si el evento ya ha comenzado comparando su fecha y hora con el
momento actual del sistema.
● Calcular cuántas horas faltan para que comience el evento. Este cálculo debe poder
realizarse:
○ Usando la fecha y hora actual del sistema.
○ Usando una fecha y hora proporcionada como parámetro.
● Obtener una descripción textual del evento con toda la información relevante.
La clase no debe realizar entrada ni salida por consola.
Utiliza la clase App para:
● Solicitar por teclado los datos necesarios para crear uno o varios eventos.
● Crear los objetos utilizando los distintos constructores.
● Probar las distintas formas de modificar el precio.
● Probar los métodos sobrecargados de cálculo de tiempo.
● Mostrar todos los resultados por consola.
 */

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
    }
}
