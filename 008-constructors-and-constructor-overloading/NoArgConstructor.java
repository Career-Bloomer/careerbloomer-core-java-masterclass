public class NoArgConstructor {
    String name;
    int stock;

    NoArgConstructor() {
        name = "Unknown";
        stock = 5;
    }

    public static void main(String[] args) {
        NoArgConstructor item = new NoArgConstructor();
        System.out.println(item.name + ": " + item.stock);
    }
}
