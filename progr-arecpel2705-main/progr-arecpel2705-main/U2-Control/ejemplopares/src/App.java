public class App {
    public static void main(String[] args) throws Exception {

        // del 1 al 100 y decir si es par
        int i = 1;
        do {
            int par = i % 2;
            if (par == 0) {
                System.out.println(i + " es par");
            }
            i++;
        } while (i <= 100);
    }
}
