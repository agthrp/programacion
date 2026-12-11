package tema_1;
public class Practica1_a {
    public static void main(String[] args) {
        // Las siguientes líneas muestran por pantalla unos mensajes
        System.out.println("Hola Agatha");
        System.out.println("Buenos Dias");
        System.out.println("Cómo estas?");
        System.out.println("67");
        System.out.println(67);
        // El siguientye hola es sin comillas para que veamos que no se puede
        System.out.println("Hola");

        System.out.println("Hola Agatha");
        int edad = 45; // a lo que se le pone a la variable es un "literal" -> variable = literal
        String pais = "España"; //tiene que ir entrecomillas porque sino no lo coje y da error
        System.out.println(pais);
        System.out.println(edad);

        // Crear un programa que declare 4 variables de tipo entero, quinto variable que es la suma, e imprimirlo por pantalla
        int num1 = 7;
        int num2 = 6;
        int num3 = 8;
        int num4 = 10;
        //  Calculo de la suma de los numeros anteriores
        int suma = num1 + num2 + num3 + num4;
        System.out.println(suma);
        
        // Variable tipo cadena
        String saludo = "hola";
        String separador = " ";
        String nombre = "Mauricio";
        String frase = saludo + separador + nombre; // Se pueden mezclar literales con variables siempre que sean del mismmo tipo (= saludo + "" + nombre)
        System.out.println(frase);
    }
}
