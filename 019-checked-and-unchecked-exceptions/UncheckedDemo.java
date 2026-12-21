public class UncheckedDemo {
    public static void main(String[] args) {
        String token = "oops";
        try {
            System.out.println(Integer.parseInt(token));
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric text");
        }
    }
}
