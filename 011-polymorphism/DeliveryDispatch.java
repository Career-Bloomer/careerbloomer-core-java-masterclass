public class DeliveryDispatch {
    static class Delivery {
        int days() { return 5; }
    }

    static class Express extends Delivery {
        @Override
        int days() { return 1; }
    }

    static class Pickup extends Delivery {
        @Override
        int days() { return 2; }
    }

    public static void main(String[] args) {
        Delivery[] choices = {
            new Delivery(), new Express(), new Pickup()
        };
        for (Delivery choice : choices) {
            System.out.println(choice.days());
        }
    }
}
