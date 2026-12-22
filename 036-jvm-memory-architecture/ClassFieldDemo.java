public class ClassFieldDemo {
    public static void main(String[] args) throws Exception {
        Item first = new Item();
        Item second = new Item();
        first.value = 7;
        second.value = 9;
        System.out.println(first.value + second.value);
        System.out.println(Item.created);
    }
    static class Item {
        static int created;
        int value;
        Item() { created++; }
    }
}
