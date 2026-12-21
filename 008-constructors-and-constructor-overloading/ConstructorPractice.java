public class ConstructorPractice {
    String name;
    int stock;

    ConstructorPractice(String name) {
        this(name, 0);
    }

    ConstructorPractice(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public static void main(String[] args) {
        ConstructorPractice bag = new ConstructorPractice("Bag");
        ConstructorPractice box = new ConstructorPractice("Box", 6);
        System.out.println(bag.name + ": " + bag.stock);
        System.out.println(box.name + ": " + box.stock);
    }
}
