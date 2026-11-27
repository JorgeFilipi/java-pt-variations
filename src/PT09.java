import java.time.Year;

public class PT09 {
    public static void main(String[] args) {
        Year inicio = Year.of(2002);

        System.out.println(inicio);
        System.out.println(inicio.plusYears(4));
        System.out.println(inicio.plusYears(20));
        System.out.println(inicio.plusYears(24));
    }
}
