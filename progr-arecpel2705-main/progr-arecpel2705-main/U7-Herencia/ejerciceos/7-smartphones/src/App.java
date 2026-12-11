/* 7-smartphones
Define la siguiente jerarquía de clases para modelar diferentes tipos de smartphones:
● La clase Camara tiene los atributos megapixeles (int) y aperturaFocal (double).
Incluye un constructor con todos los atributos, sus getters y el método
hacerFoto() que imprime por pantalla el mensaje "Haciendo foto con
[megapixeles] MP y apertura f/[aperturaFocal].".
● La clase Smartphone tiene los atributos marca (String), modelo (String),
almacenamiento (int) y camara (Camara). Incluye dos constructores:
○ Un constructor completo con todos los atributos.
○ Un constructor reducido con marca, modelo y almacenamiento, que cree
internamente una Camara con valores por defecto (12 megapixeles y
apertura 1.8).
● Incluye sus getters y el método mostrarEspecificaciones() que imprime por
pantalla la marca, el modelo, el almacenamiento y la información de la cámara.
● La clase SmartphoneGamaAlta hereda de Smartphone y añade el atributo
frecuenciaRefresco (int), en Hz. Incluye dos constructores equivalentes a los
de Smartphone añadiendo frecuenciaRefresco. Incluye su getter y el método
activarModoJuego() que imprime por pantalla el mensaje "Modo juego
activado en [marca] [modelo] a [frecuenciaRefresco] Hz.".
● La clase SmartphoneGamaMedia hereda de Smartphone y añade el atributo
bateriaMAh (int). Incluye dos constructores equivalentes a los de Smartphone
añadiendo bateriaMAh. Incluye su getter y el método activarAhorroBateria()
que imprime por pantalla el mensaje "Ahorro de batería activado en
[marca] [modelo]. Batería: [bateriaMAh] mAh.".
En la clase App crea al menos cuatro objetos: uno de cada subclase usando el constructor
completo (pasando una Camara creada previamente) y uno de cada subclase usando el
constructor reducido. Muestra su información con mostrarEspecificaciones() y llama
al método propio de cada subclase. */

public class App {
    public static void main(String[] args) throws Exception {
        Camara camara = new Camara(12, 84);
        // completo
        Smartphone smartphone2 = new Smartphone("Siu", "CR/", 4, camara);
        SmartphoneGamaAlta gamaalta2 = new SmartphoneGamaAlta("SFSE", "rgr", 4, camara, 5);
        SmartphoneGamaMedia gamamedia2 = new SmartphoneGamaMedia("GVEDRG", "dfsr", 6, camara, 4);

        System.out.println(smartphone2.mostrarEspecificaciones());
        System.out.println(gamaalta2.mostrarEspecificaciones());
        System.out.println(gamamedia2.mostrarEspecificaciones());

        System.out.println(" ");
        // reducido
        Smartphone smartphone = new Smartphone("Queso", "Hueso", 5);
        SmartphoneGamaAlta gamaalta = new SmartphoneGamaAlta("SFSE", "rgr", 4, 5);
        SmartphoneGamaMedia gamamedia = new SmartphoneGamaMedia("GVEDRG", "dfsr", 6, 4);

        System.out.println(smartphone.mostrarEspecificaciones());
        System.out.println(gamaalta.mostrarEspecificaciones());
        System.out.println(gamamedia.mostrarEspecificaciones());
    }
}
