// Implementa un programa que muestre por pantalla todos los múltiplos de 5
// entre 0 y 100 (ambos inclusive). Utiliza un bucle while.
public class App {
    public static void main(String[] args) throws Exception {
        int i = 0;        
        while (i <= 100) {
            // Comprobar si i es múltiplo de 5
            if (i % 5 == 0) {
                System.out.println(i);
            }
            i++;
            // Equivalente a 
            // i = i + 1;
        }
    }
}
