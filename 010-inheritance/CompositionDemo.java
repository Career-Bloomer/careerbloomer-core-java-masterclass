public class CompositionDemo {
    static class Tracker {
        void track() {
            System.out.println("Tracking package");
        }
    }

    static class Delivery {
        private final Tracker tracker = new Tracker();

        void dispatch() {
            System.out.println("Dispatch package");
            tracker.track();
        }
    }

    public static void main(String[] args) {
        new Delivery().dispatch();
    }
}
