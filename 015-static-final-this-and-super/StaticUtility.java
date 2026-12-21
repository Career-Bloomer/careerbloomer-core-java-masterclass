public class StaticUtility {
    static int subtotal(int quantity, int price) {
        return quantity * price;
    }

    public static void main(String[] args) {
        System.out.println(StaticUtility.subtotal(3, 40));
        System.out.println(StaticUtility.subtotal(2, 25));
    }
}
