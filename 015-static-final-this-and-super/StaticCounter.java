public class StaticCounter {
    private static int total;
    private final int id;

    StaticCounter() {
        total++;
        id = total;
    }

    static int count() { return total; }

    public static void main(String[] args) {
        StaticCounter first = new StaticCounter();
        StaticCounter second = new StaticCounter();
        System.out.println(first.id);
        System.out.println(second.id);
        System.out.println(StaticCounter.count());
    }
}
