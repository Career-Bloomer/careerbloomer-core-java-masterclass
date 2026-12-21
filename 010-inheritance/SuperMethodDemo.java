public class SuperMethodDemo {
    static class Delivery {
        void dispatch() {
            System.out.println("Package ready");
        }
    }

    static class Express extends Delivery {
        @Override
        void dispatch() {
            super.dispatch();
            System.out.println("Priority assigned");
        }
    }

    public static void main(String[] args) {
        new Express().dispatch();
    }
}
