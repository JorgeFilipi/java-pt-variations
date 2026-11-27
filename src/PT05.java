public class PT05 {
    public static void main(String[] args) {
        String a = "2", b = "0", c = "6";
        String[] resultados = {
                a + b + b + a,
                a + b + b + c,
                a + b + a + a,
                a + b + a + c };
        for (String r : resultados) {
            System.out.println(r);
        }
    }
}