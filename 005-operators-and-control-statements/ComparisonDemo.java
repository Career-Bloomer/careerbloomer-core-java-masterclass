public class ComparisonDemo {
    public static void main(String[] args) {
        int quantity = 3;
        int stock = 5;
        boolean positive = quantity > 0;
        boolean enough = quantity <= stock;
        boolean equal = quantity == stock;
        boolean different = quantity != stock;
        System.out.println(enough); // true
        quantity = 6;
        System.out.println(quantity <= stock); // false
    }
}
