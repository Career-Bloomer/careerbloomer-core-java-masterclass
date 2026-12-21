public class DeliveryDemo {
    static class Delivery {
        void dispatch() {
            System.out.println("Dispatching package");
        }
    }

    static class ExpressDelivery extends Delivery {
        void track() {
            System.out.println("Express tracking");
        }
    }

    public static void main(String[] args) {
        ExpressDelivery order = new ExpressDelivery();
        order.dispatch();
        order.track();
    }
}
