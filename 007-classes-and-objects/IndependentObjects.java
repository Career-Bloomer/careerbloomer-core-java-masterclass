public class IndependentObjects {
    int quantity;

    public static void main(String[] args) {
        IndependentObjects first = new IndependentObjects();
        IndependentObjects second = new IndependentObjects();
        first.quantity = 12;
        second.quantity = 8;
        first.quantity += 5;

        System.out.println("First: " + first.quantity);
        System.out.println("Second: " + second.quantity);
    }
}
