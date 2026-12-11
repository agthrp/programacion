// Implementa un programa que imprima los números pares existentes entre 1 y 100
public class App {
    public static void main(String[] args) throws Exception {
        int i = 1;
        while (i<=100) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        }
    }
}
