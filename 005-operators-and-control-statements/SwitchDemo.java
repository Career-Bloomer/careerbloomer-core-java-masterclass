public class SwitchDemo {
    public static void main(String[] args) {
        String shippingMode = "STANDARD";
        switch (shippingMode) {
            case "STANDARD" -> System.out.println("Standard delivery");
            case "EXPRESS" -> System.out.println("Express delivery");
            default -> System.out.println("Unknown delivery mode");
        }
        // Arrow rules do not fall through.
    }
}
