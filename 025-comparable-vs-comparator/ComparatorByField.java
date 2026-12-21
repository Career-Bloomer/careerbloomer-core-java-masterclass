import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparatorByField {
    private final String name;
    private final int price;
    ComparatorByField(String name, int price) { this.name = name; this.price = price; }
    public String toString() { return name + ":" + price; }
    public static void main(String[] args) {
        List<ComparatorByField> products = new ArrayList<>();
        products.add(new ComparatorByField("Pen", 20));
        products.add(new ComparatorByField("Bag", 10));
        products.sort(Comparator.comparingInt(p -> p.price));
        System.out.println(products);
    }
}
