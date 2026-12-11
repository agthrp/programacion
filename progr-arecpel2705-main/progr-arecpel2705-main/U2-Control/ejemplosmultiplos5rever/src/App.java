public class App {
    public static void main(String[] args) throws Exception {

        // hacer los multiplos de 5 de 100 a 0
        int i = 100;
        while (i >= 0 && i <= 100) {
            if (i % 5 == 0) {
                System.out.println(i + "es multiplo de 5 reversa");
            }
            i--;
        }
    }
}
