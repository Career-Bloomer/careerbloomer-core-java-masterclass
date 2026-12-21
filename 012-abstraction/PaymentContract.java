public class PaymentContract {
    interface Payment {
        void pay(int amount);
    }

    static class Card implements Payment {
        public void pay(int amount) {
            System.out.println("Card: " + amount);
        }
    }

    static class Bank implements Payment {
        public void pay(int amount) {
            System.out.println("Bank: " + amount);
        }
    }

    static void checkout(Payment payment) {
        payment.pay(100);
    }

    public static void main(String[] args) {
        checkout(new Card());
        checkout(new Bank());
    }
}
