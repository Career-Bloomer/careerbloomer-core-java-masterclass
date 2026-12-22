public class SealedDemo {
    public static void main(String[] args) throws Exception {
        Payment first = new Cash(50);
        Payment second = new Card(70);
        System.out.println(amount(first));
        System.out.println(amount(second));
    }
    sealed interface Payment permits Cash, Card {}
    record Cash(int amount) implements Payment {}
    record Card(int amount) implements Payment {}
    static int amount(Payment payment) {
        return switch (payment) {
            case Cash c -> c.amount();
            case Card c -> c.amount();
        };
    }
}
