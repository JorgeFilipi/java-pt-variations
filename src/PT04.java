public class PT04 {
    public static void main(String[] args) {
        String prefixo = "20";
        String[] meio = {"0", "2"};
        String[] fim = {"2", "6"};

        for (String m : meio) {
            for (String f : fim) {
                System.out.println(prefixo + m + f);
            }
        }
    }
}