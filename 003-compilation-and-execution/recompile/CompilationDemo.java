public class CompilationDemo {
    public static void main(String[] args) {
        int price = 50;
        int quantity = 4;
        int total = calculateTotal(price, quantity);
        System.out.println("Total: " + total);
    }

    private static int calculateTotal(int price, int quantity) {
        return price * quantity;
    }
}
