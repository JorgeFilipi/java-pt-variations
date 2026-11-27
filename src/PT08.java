import java.util.stream.IntStream;

public class PT08 {
    public static void main(String[] args) {

        IntStream.of(2, 6, 22, 26)
                .map(n -> 2000 + n)
                .forEach(System.out::println);
    }
}
