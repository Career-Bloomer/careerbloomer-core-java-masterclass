public class ReferenceCasting {
    static class Delivery {
        void dispatch() { System.out.println("Dispatch"); }
    }

    static class Express extends Delivery {
        void priority() { System.out.println("Priority"); }
    }

    public static void main(String[] args) {
        Delivery delivery = new Express();
        delivery.dispatch();

        if (delivery instanceof Express express) {
            express.priority();
        }
    }
}
