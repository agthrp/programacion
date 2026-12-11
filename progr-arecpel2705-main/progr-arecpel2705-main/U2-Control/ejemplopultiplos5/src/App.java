public class App {
    public static void main(String[] args) throws Exception {

        // con un bucle while +  condicional dentro
        // multiplos del 5 al 100
        int i = 1;
        while (i <= 100) {
            int num = i % 5;
            if (num == 0) {
                System.out.println(i + " es multiplo de 5");
            }
            i++;
        } 
    }
}
