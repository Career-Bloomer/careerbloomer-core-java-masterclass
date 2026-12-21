public class DeliveryPractice {
    static class Delivery {
        int days() {
            return 5;
        }
    }

    static class Pickup extends Delivery {
        @Override
        int days() {
            return 2;
        }
    }

    public static void main(String[] args) {
        Delivery[] deliveries = {new Delivery(), new Pickup()};
        for (Delivery delivery : deliveries) {
            System.out.println(delivery.days());
        }
    }
}
