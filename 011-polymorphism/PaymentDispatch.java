public class PaymentDispatch {
    static class Payment {
        void pay() {
            System.out.println("General payment");
        }
    }

    static class CardPayment extends Payment {
        @Override
        void pay() {
            System.out.println("Card payment");
        }
    }

    public static void main(String[] args) {
        Payment first = new Payment();
        Payment second = new CardPayment();
        first.pay();
        second.pay();
    }
}
