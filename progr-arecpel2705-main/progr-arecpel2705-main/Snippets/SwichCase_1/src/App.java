public class App {
    public static void main(String[] args) throws Exception {
        //variables del programa
        int error = 200;

        //condicional switch
        switch (error) {
            case 200:
                System.out.println("Todo ok");
                break;
            case 500:
            System.out.println("Error interno del servidor");
                break;
            case 503:
            default:
            System.out.println("Código de error no disponible");
        }
    }
}
