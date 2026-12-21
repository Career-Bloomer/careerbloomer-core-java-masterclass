public class OrderWorkflow {
    static abstract class Order {
        final void process() {
            System.out.println("Validate order");
            deliver();
            System.out.println("Order complete");
        }

        abstract void deliver();
    }

    static class Pickup extends Order {
        @Override
        void deliver() {
            System.out.println("Prepare pickup");
        }
    }

    public static void main(String[] args) {
        Order order = new Pickup();
        order.process();
    }
}
