public class TernaryDemo {
    public static void main(String[] args) {
        int subtotal = 120;
        // condition ? valueIfTrue : valueIfFalse
        int discount = subtotal >= 100 ? 10 : 0;
        int total = subtotal - discount;
        System.out.println(discount);
        System.out.println(total);
    }
}
