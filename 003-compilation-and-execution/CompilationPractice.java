public class CompilationPractice {
    public static void main(String[] args) {
        int price = 60;
        int quantity = 5;
        int total = calculateTotal(price, quantity);
        System.out.println("Total: " + total);
    }

    private static int calculateTotal(int price, int quantity) {
        return price * quantity;
    }
}
