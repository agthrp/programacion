/* Proyecto 16-restaurante
Un restaurante nos ha encargado una aplicación para colocar a los clientes en sus mesas.
Los requerimientos son los siguientes:
● En una mesa se pueden sentar de 0 (mesa vacía) a 4 comensales (mesa llena).
● Cuando llega un cliente se le pregunta cuántos son. De momento el programa no
está preparado para colocar a grupos mayores a 4, por tanto, si un cliente dice por
ejemplo que son un grupo de 6, el programa dará el mensaje “Lo siento, no
admitimos grupos de 6, haga grupos de 4 personas como máximo e intente de
nuevo”.
● Para el grupo que llega, se busca siempre la primera mesa libre (con 0 personas). Si
no quedan mesas libres, se busca donde haya un hueco para todo el grupo, por
ejemplo si el grupo es de dos personas, se podrá colocar donde haya una o dos
personas.
● Inicialmente, las mesas se cargan con valores aleatorios entre 0 y 4.
● Cada vez que se sientan nuevos clientes se debe mostrar el estado de las mesas.
● Los grupos no se pueden romper aunque haya huecos sueltos suficientes.ejemplo si el grupo es de dos personas, se podrá colocar donde haya una o dos
personas.
● Inicialmente, las mesas se cargan con valores aleatorios entre 0 y 4.
● Cada vez que se sientan nuevos clientes se debe mostrar el estado de las mesas.
● Los grupos no se pueden romper aunque haya huecos sueltos suficientes.
No será necesario imprimir las líneas, para que la información quede clara
utilizaremos tabulaciones (carácter \t) */
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        // preguntar cuantos son
        // 
        final int numeroMesas = 10;
        final int maximoClientesMesa = 4;

        System.out.println(solicitarNumeroClientes(sc));

        int comensales;

        while(comensales > 0) {
            if (comensales > 0) {
                if (comensales > 4) {
                    System.out.println("Lo siento, solo admitimos grupos de 4 personas");
                } else {
                    // buscar mesas vacias
                }
            }
        }

        sc.close();
    }
    // decir cuantos son
    private static int solicitarNumeroClientes(Scanner sc) {
        System.out.println("Cuantos sois?");
        return sc.nextInt();
    }
    
    // aleatorio de mesas
    private static int generarClientesMesa(int desde, int hasta) {
        int valoresPosibles = hasta - desde + 1;
        int primerValor = desde;
        int aleatorio = ((int) Math.floor(Math.random() * valoresPosibles)) + primerValor;
        return aleatorio;
    }

    // buscar mesas vacias
    private static int buscarMesaVacia(int[] mesas) {
        boolean busca = false;
        int i = 0;
        while (i < mesas.length && !busca) {
            
        }
    }

    //
}
