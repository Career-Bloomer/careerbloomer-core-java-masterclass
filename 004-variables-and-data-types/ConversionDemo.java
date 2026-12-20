public class ConversionDemo {
    public static void main(String[] args) {
        double price = 12.5;
        int narrowed = (int) price;
        int quantity = 3;
        double widened = quantity;
        System.out.println("Narrowed: " + narrowed);
        System.out.println("Widened: " + widened);
    }
}
