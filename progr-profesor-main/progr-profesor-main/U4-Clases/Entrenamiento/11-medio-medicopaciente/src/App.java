/*
Diseña una clase Médico en la que se pueda guardar información sobre su nombre y su especialidad. A continuación 
crea una clase Paciente, cuyos atributos sean su nombre, edad y médico de cabecera, además de una operación que 
permita cambiar de médico. Prueba tus clases con una aplicación que muestre por pantalla la información generada.
Finalmente, añade una clase Enfermero con un atributo nombre y haz que cada paciente tenga asignado un enfermero.
Modifica la aplicación para que muestre también el nombre del enfermero asignado a cada paciente.
 */

public class App {
    public static void main(String[] args) throws Exception {
        Medico medico1 = new Medico("pepe", "familia");
        Medico medico2 = new Medico("juana", "traumatología");
        Medico medico3 = new Medico("esther", "familia");
        Medico medico4 = medico1;

        Enfermero enfermero = new Enfermero("Benigno");

        Paciente paciente1 = new Paciente("Antonio", 89, medico2, enfermero);
        System.out.println(paciente1.info());

        Paciente paciente2 = new Paciente("Manuela", 78, medico3, enfermero);
        System.out.println(paciente2.info());

        Paciente paciente3 = new Paciente("Félix", 54, medico2, enfermero);
        System.out.println(paciente3.info());

        paciente1.setMedicoCabecera(medico4);
        System.out.println(paciente1.info());
    }
}
