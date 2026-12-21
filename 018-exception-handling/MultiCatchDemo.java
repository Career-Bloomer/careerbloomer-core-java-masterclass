public class MultiCatchDemo {
    static void inspect(String token, int index) {
        int[] values = {10, 20};
        try {
            int amount = Integer.parseInt(token);
            System.out.println(amount + values[index]);
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Invalid input");
        }
    }

    public static void main(String[] args) {
        inspect("x", 0);
        inspect("5", 3);
        inspect("5", 1);
    }
}
