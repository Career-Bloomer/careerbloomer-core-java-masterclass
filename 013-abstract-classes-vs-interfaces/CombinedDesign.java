public class CombinedDesign {
    interface Trackable {
        String trackingId();
    }

    static abstract class Shipment {
        private final String id;

        Shipment(String id) { this.id = id; }

        String id() { return id; }

        abstract int deliveryDays();
    }

    static class Express extends Shipment implements Trackable {
        Express(String id) { super(id); }

        int deliveryDays() { return 1; }

        public String trackingId() { return "EXP-" + id(); }
    }

    public static void main(String[] args) {
        Express shipment = new Express("101");
        Shipment s = shipment;
        Trackable t = shipment;
        System.out.println(s.deliveryDays());
        System.out.println(t.trackingId());
    }
}
