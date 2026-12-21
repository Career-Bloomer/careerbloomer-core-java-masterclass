public class OverrideDelivery {
    static class Delivery {
        int days() {
            return 5;
        }
    }

    static class Express extends Delivery {
        @Override
        int days() {
            return 1;
        }
    }

    public static void main(String[] args) {
        Delivery standard = new Delivery();
        Delivery express = new Express();
        System.out.println(standard.days());
        System.out.println(express.days());
    }
}
