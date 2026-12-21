public class ConstructorChain {
    static class Delivery {
        private final String id;

        Delivery(String id) {
            this.id = id;
            System.out.println("Base: " + id);
        }

        String getId() {
            return id;
        }
    }

    static class Express extends Delivery {
        Express(String id) {
            super(id);
            System.out.println("Express: " + getId());
        }
    }

    public static void main(String[] args) {
        Express delivery = new Express("D101");
    }
}
