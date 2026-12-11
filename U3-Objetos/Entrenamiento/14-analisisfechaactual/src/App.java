import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        // Obtener la fecha actual del sistema
        // Recuerda que LocalDate no tiene constructor público, se usa el método estático now()
        // Pero el efecto es el mismo que usar new para otros objetos de otras clases
        LocalDate fechaActual = LocalDate.now();

        // Mostrar año, mes y día
        System.out.println("Fecha actual:");
        System.out.println("Año: " + fechaActual.getYear());
        System.out.println(String.format("Mes: %d (%s)", fechaActual.getMonthValue(), fechaActual.getMonth()));
        System.out.println("Día del mes: " + fechaActual.getDayOfMonth());

        // Calcular fechas posteriores y anteriores
        LocalDate fechaMas7 = fechaActual.plusDays(7);
        LocalDate fechaMenos7 = fechaActual.minusDays(7);

        // Mostrar resultados
        // Podemos utilizar println directamente con el objeto LocalDate
        System.out.println();
        System.out.println("Fecha 7 días después: " + fechaMas7);
        System.out.println("Fecha 7 días antes: " + fechaMenos7);
    }
}
