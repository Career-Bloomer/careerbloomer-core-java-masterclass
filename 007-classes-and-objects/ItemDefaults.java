public class ItemDefaults {
    int stock;
    boolean available;
    String name;

    public static void main(String[] args) {
        ItemDefaults item = new ItemDefaults();
        System.out.println(item.stock);
        System.out.println(item.available);
        System.out.println(item.name);
    }
}
