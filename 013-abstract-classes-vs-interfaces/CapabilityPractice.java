public class CapabilityPractice {
    interface Refundable {
        void refund(int amount);
    }

    static abstract class Payment {
        private final String id;

        Payment(String id) { this.id = id; }

        String id() { return id; }
    }

    static class Card extends Payment implements Refundable {
        Card(String id) { super(id); }

        public void refund(int amount) {
            System.out.println(id() + ": " + amount);
        }
    }

    public static void main(String[] args) {
        Refundable refund = new Card("C101");
        refund.refund(25);
    }
}
