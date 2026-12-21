public class ShippingQuote {
    static class Shipping {
        int fee() { return 50; }
    }

    static class Express extends Shipping {
        @Override
        int fee() { return 100; }
    }

    static void printQuote(Shipping shipping) {
        System.out.println("Fee: " + shipping.fee());
    }

    public static void main(String[] args) {
        printQuote(new Shipping());
        printQuote(new Express());
    }
}
